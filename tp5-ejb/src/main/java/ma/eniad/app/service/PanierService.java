package ma.eniad.app.service;

import jakarta.ejb.EJB;
import jakarta.ejb.Remove;
import jakarta.ejb.Stateful;
import jakarta.ejb.StatefulTimeout;
import jakarta.inject.Inject;
import ma.eniad.app.dao.ProduitDao;
import ma.eniad.app.dao.VenteDao;
import ma.eniad.app.model.LignePanier;
import ma.eniad.app.model.Produit;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Stateful
@StatefulTimeout(value = 20, unit = TimeUnit.MINUTES)
public class PanierService implements Serializable {

    @Inject
    private ProduitDao produitDao;

    @Inject
    private VenteDao venteDao;

    @EJB
    private AuditService auditService;

    private final Map<Long, LignePanier> lignes = new LinkedHashMap<>();

    public void ajouter(long produitId, int quantite) {
        if (quantite <= 0) {
            throw new RegleMetierException("Quantity must be > 0");
        }
        Produit p = produitDao.trouverParId(produitId)
                .orElseThrow(() -> new RegleMetierException("Product not found id=" + produitId));

        LignePanier existing = lignes.get(produitId);
        int newQty = (existing == null) ? quantite : existing.getQuantite() + quantite;
        if (newQty > p.getStock()) {
            throw new StockInsuffisantException("Not enough stock for " + p.getNom());
        }
        lignes.put(produitId, new LignePanier(p, newQty));
    }

    public void retirer(long produitId) {
        lignes.remove(produitId);
    }

    public List<LignePanier> getLignes() {
        return new ArrayList<>(lignes.values());
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (LignePanier lp : lignes.values()) {
            total = total.add(lp.getSousTotal());
        }
        return total;
    }

    @Remove(retainIfException = true)
    public void commander() {
        if (lignes.isEmpty()) {
            throw new RegleMetierException("Cart is empty");
        }
        for (LignePanier lp : lignes.values()) {
            long pid = lp.getProduit().getId();
            int qty = lp.getQuantite();
            boolean ok = produitDao.diminuerStock(pid, qty);
            if (!ok) {
                auditService.journaliser("Order failed stock for product id=" + pid + " qty=" + qty);
                throw new StockInsuffisantException("Not enough stock for " + lp.getProduit().getNom());
            }
            venteDao.enregistrer(pid, qty);
        }
        auditService.journaliser("Order completed items=" + lignes.size() + " total=" + getTotal());
        lignes.clear();
    }
}
