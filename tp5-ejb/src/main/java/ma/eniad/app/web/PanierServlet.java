package ma.eniad.app.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import ma.eniad.app.service.PanierService;
import ma.eniad.app.service.RegleMetierException;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.io.IOException;

@WebServlet("/panier")
public class PanierServlet extends HttpServlet {

    private PanierService getOrCreatePanier(HttpSession session) throws ServletException {
        PanierService panier = (PanierService) session.getAttribute("panierService");
        if (panier == null) {
            try {
                InitialContext ctx = new InitialContext();
                panier = (PanierService) ctx.lookup("java:module/PanierService");
                session.setAttribute("panierService", panier);
            } catch (NamingException e) {
                throw new ServletException("Cannot lookup java:module/PanierService", e);
            }
        }
        return panier;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        PanierService panier = getOrCreatePanier(req.getSession(true));
        req.setAttribute("lignes", panier.getLignes());
        req.setAttribute("total", panier.getTotal());
        req.getRequestDispatcher("/WEB-INF/views/panier.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession(true);
        PanierService panier = getOrCreatePanier(session);
        String action = req.getParameter("action");

        try {
            if ("ajouter".equals(action)) {
                long produitId = Long.parseLong(req.getParameter("produitId"));
                int quantite = Integer.parseInt(req.getParameter("quantite"));
                panier.ajouter(produitId, quantite);
                session.setAttribute("flash", "Added to cart");
                resp.sendRedirect(req.getContextPath() + "/produits");
                return;
            } else if ("retirer".equals(action)) {
                long produitId = Long.parseLong(req.getParameter("produitId"));
                panier.retirer(produitId);
                session.setAttribute("flash", "Item removed");
            } else if ("commander".equals(action)) {
                panier.commander();
                session.removeAttribute("panierService");
                session.setAttribute("flash", "Order confirmed");
            }
        } catch (NumberFormatException | NullPointerException e) {
            session.setAttribute("flash", "Invalid cart input");
        } catch (RegleMetierException e) {
            session.setAttribute("flash", e.getMessage());
        }

        resp.sendRedirect(req.getContextPath() + "/panier");
    }
}
