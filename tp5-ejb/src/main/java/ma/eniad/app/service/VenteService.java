package ma.eniad.app.service;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import ma.eniad.app.dao.ProduitDao;
import ma.eniad.app.dao.VenteDao;
import ma.eniad.app.model.Produit;
import ma.eniad.app.model.Vente;
import java.util.List;

@Stateless
public class VenteService {

    @Inject
    private ProduitDao produitDao;

    @Inject
    private VenteDao venteDao;

    @EJB
    private AuditService auditService;

    public void vendre(long produitId, int quantite) {
        if (quantite <= 0) {
            throw new RegleMetierException("Quantity must be > 0");
        }
        Produit p = produitDao.trouverParId(produitId)
                .orElseThrow(() -> new RegleMetierException("Product not found id=" + produitId));

        boolean ok = produitDao.diminuerStock(produitId, quantite);
        if (!ok) {
            auditService.journaliser("Failed sale product=" + p.getNom() + " qty=" + quantite);
            throw new StockInsuffisantException("Not enough stock for " + p.getNom());
        }

        venteDao.enregistrer(produitId, quantite);
        auditService.journaliser("Sale ok product=" + p.getNom() + " qty=" + quantite);
    }

    public List<Vente> listerVentes() {
        return venteDao.trouverToutesAvecProduit();
    }
}
