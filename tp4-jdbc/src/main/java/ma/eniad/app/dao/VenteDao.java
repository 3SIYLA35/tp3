package ma.eniad.app.dao;

import ma.eniad.app.model.Vente;
import java.util.List;

public interface VenteDao {
    void vendre(long produitId, int quantite);

    List<Vente> trouverToutesAvecProduit();
}
