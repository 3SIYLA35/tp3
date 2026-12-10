package ma.eniad.app.web;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import ma.eniad.app.model.Produit;
import ma.eniad.app.service.CatalogueService;
import ma.eniad.app.service.RegleMetierException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

@WebServlet("/produits")
public class ProduitServlet extends HttpServlet {

    @EJB
    private CatalogueService catalogueService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null || action.isBlank()) {
            String q = req.getParameter("q");
            String tri = req.getParameter("tri");
            List<Produit> produits = catalogueService.lister(q, tri);
            req.setAttribute("produits", produits);
            req.setAttribute("q", q);
            req.setAttribute("tri", tri);
            req.getRequestDispatcher("/WEB-INF/views/produits/list.jsp").forward(req, resp);
            return;
        }

        switch (action) {
            case "new" -> {
                req.setAttribute("produit", new Produit());
                req.getRequestDispatcher("/WEB-INF/views/produits/form.jsp").forward(req, resp);
            }
            case "edit" -> {
                String idParam = req.getParameter("id");
                Long id = parseLongOrNull(idParam);
                if (id == null) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
                Optional<Produit> opt = catalogueService.trouver(id);
                if (opt.isEmpty()) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
                req.setAttribute("produit", opt.get());
                req.getRequestDispatcher("/WEB-INF/views/produits/form.jsp").forward(req, resp);
            }
            default -> resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            Long id = parseLongOrNull(req.getParameter("id"));
            HttpSession session = req.getSession();
            if (id != null) {
                try {
                    catalogueService.supprimer(id);
                    session.setAttribute("flash", "Product #" + id + " deleted");
                } catch (RegleMetierException e) {
                    session.setAttribute("flash", e.getMessage());
                }
            }
            resp.sendRedirect(req.getContextPath() + "/produits");
            return;
        }

        String idStr = req.getParameter("id");
        String nom = req.getParameter("nom");
        String description = req.getParameter("description");
        String prixStr = req.getParameter("prix");
        String stockStr = req.getParameter("stock");

        String nomClean = (nom == null) ? "" : nom.trim();
        String descClean = (description == null) ? "" : description.trim();

        Map<String, String> erreurs = new LinkedHashMap<>();
        Produit produit = new Produit();
        Long id = parseLongOrNull(idStr);
        produit.setId(id);
        produit.setNom(nomClean);
        produit.setDescription(descClean);

        if (nomClean.length() < 2 || nomClean.length() > 50) {
            erreurs.put("nom", "Name is required (2 to 50 chars)");
        }

        if (descClean.length() > 255) {
            erreurs.put("description", "Max 255 chars for description");
        }

        BigDecimal prix = null;
        if (prixStr == null || prixStr.trim().isEmpty()) {
            erreurs.put("prix", "Price is required");
        } else {
            try {
                prix = new BigDecimal(prixStr.trim().replace(',', '.'));
                if (prix.compareTo(BigDecimal.ZERO) <= 0) {
                    erreurs.put("prix", "Price must be > 0");
                }
                produit.setPrix(prix);
            } catch (NumberFormatException e) {
                erreurs.put("prix", "Enter a valid decimal price");
            }
        }

        int stock = 0;
        if (stockStr != null && !stockStr.trim().isEmpty()) {
            try {
                stock = Integer.parseInt(stockStr.trim());
                if (stock < 0) {
                    erreurs.put("stock", "Stock must be >= 0");
                }
                produit.setStock(stock);
            } catch (NumberFormatException e) {
                erreurs.put("stock", "Stock must be a valid int");
            }
        } else {
            produit.setStock(0);
        }

        if (!erreurs.isEmpty()) {
            req.setAttribute("erreurs", erreurs);
            req.setAttribute("produit", produit);
            req.getRequestDispatcher("/WEB-INF/views/produits/form.jsp").forward(req, resp);
            return;
        }

        HttpSession session = req.getSession();
        if (id == null) {
            Produit created = catalogueService.enregistrer(produit);
            session.setAttribute("flash", "Product " + created.getNom() + " saved (id=" + created.getId() + ")");
        } else {
            catalogueService.enregistrer(produit);
            session.setAttribute("flash", "Product " + produit.getNom() + " updated");
        }
        resp.sendRedirect(req.getContextPath() + "/produits");
    }

    private Long parseLongOrNull(String val) {
        if (val == null || val.isBlank()) {
            return null;
        }
        try {
            return Long.parseLong(val.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
