package ma.app.model;

import java.util.List;

public interface  ProduitDao {
    public List<Produit> trouverTous();
    public List<Produit> rechercher(String motCle,String tri);
    public Produit trouverParId(Long id);
    public Produit creer(Produit produit);
    public void modifier(Produit produit);
    public void supprimer(long id);
    
}

