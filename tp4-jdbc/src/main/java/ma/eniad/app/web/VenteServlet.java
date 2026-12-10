package ma.eniad.app.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import ma.eniad.app.dao.StockInsuffisantException;
import ma.eniad.app.dao.VenteDao;
import ma.eniad.app.model.Vente;
import java.io.IOException;
import java.util.List;

@WebServlet("/ventes")
public class VenteServlet extends HttpServlet {
    private VenteDao venteDao;

    @Override
    public void init() {
        this.venteDao = (VenteDao) getServletContext().getAttribute("venteDao");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Vente> ventes = venteDao.trouverToutesAvecProduit();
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
            venteDao.vendre(produitId, quantite);
            session.setAttribute("flash", "Sale done (" + quantite + " sold)");
        } catch (StockInsuffisantException e) {
            session.setAttribute("flash", "Not enough stock: " + e.getMessage());
        }

        resp.sendRedirect(req.getContextPath() + "/produits");
    }
}
