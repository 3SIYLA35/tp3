package ma.eniad.app.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import ma.eniad.app.dao.ProduitDao;
import ma.eniad.app.dao.VenteDao;
import ma.eniad.app.model.Produit;
import java.util.List;
import java.util.Optional;

@Stateless
public class CatalogueService {

    @Inject
    private ProduitDao produitDao;

    @Inject
    private VenteDao venteDao;

    public List<Produit> lister(String motCle, String tri) {
        return produitDao.rechercher(motCle, tri);
    }

    public Optional<Produit> trouver(long id) {
        return produitDao.trouverParId(id);
    }

    public Produit enregistrer(Produit produit) {
        if (produit.getId() == null) {
            return produitDao.creer(produit);
        }
        produitDao.modifier(produit);
        return produit;
    }

    public void supprimer(long id) {
        long nbVentes = venteDao.compterPourProduit(id);
        if (nbVentes > 0) {
            throw new RegleMetierException("Cant delete product because already sold");
        }
        produitDao.supprimer(id);
    }
}
