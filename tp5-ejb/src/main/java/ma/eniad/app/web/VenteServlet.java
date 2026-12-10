package ma.eniad.app.web;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import ma.eniad.app.model.Vente;
import ma.eniad.app.service.RegleMetierException;
import ma.eniad.app.service.VenteService;
import java.io.IOException;
import java.util.List;

@WebServlet("/ventes")
public class VenteServlet extends HttpServlet {

    @EJB
    private VenteService venteService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Vente> ventes = venteService.listerVentes();
        req.setAttribute("ventes", ventes);
        req.getRequestDispatcher("/WEB-INF/views/ventes/historique.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();

        long produitId;
        int quantite;
        try {
            produitId = Long.parseLong(req.getParameter("produitId"));
            quantite = Integer.parseInt(req.getParameter("quantite"));
        } catch (NumberFormatException | NullPointerException e) {
            session.setAttribute("flash", "Invalid sale input");
            resp.sendRedirect(req.getContextPath() + "/produits");
            return;
        }

        if (quantite <= 0) {
            session.setAttribute("flash", "Quantity must be > 0");
            resp.sendRedirect(req.getContextPath() + "/produits");
            return;
        }

        try {
            venteService.vendre(produitId, quantite);
            session.setAttribute("flash", "Sale done (" + quantite + " sold)");
        } catch (RegleMetierException e) {
            session.setAttribute("flash", e.getMessage());
        }

        resp.sendRedirect(req.getContextPath() + "/produits");
    }
}
