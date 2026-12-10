package ma.eniad.app.dao;

import ma.eniad.app.model.Vente;
import java.util.List;

public interface VenteDao {
    void enregistrer(long produitId, int quantite);

    long compterPourProduit(long produitId);

    List<Vente> trouverToutesAvecProduit();
}
