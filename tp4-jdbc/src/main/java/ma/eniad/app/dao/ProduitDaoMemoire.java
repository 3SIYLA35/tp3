package ma.eniad.app.dao;

import ma.eniad.app.model.Produit;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class ProduitDaoMemoire implements ProduitDao {
    private final Map<Long, Produit> produits = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public ProduitDaoMemoire() {
        creer(new Produit(null, "Laptop", "Dell XPS 13", new BigDecimal("9500.00"), 5));
        creer(new Produit(null, "Souris", "Logitech MX Master", new BigDecimal("650.00"), 20));
        creer(new Produit(null, "Clavier", "Mechanical keyboard", new BigDecimal("249.00"), 12));
        creer(new Produit(null, "Monitor", "24 inch screen", new BigDecimal("1490.00"), 0));
    }

    @Override
    public List<Produit> trouverTous() {
        return rechercher(null, null);
    }

    @Override
    public List<Produit> rechercher(String motCle, String tri) {
        String q = (motCle == null) ? "" : motCle.trim().toLowerCase();
        Comparator<Produit> comparator = switch (tri == null ? "nom" : tri) {
            case "prix" -> Comparator.comparing(Produit::getPrix).thenComparing(Produit::getId);
            case "prix_desc" -> Comparator.comparing(Produit::getPrix).reversed().thenComparing(Produit::getId);
            case "stock" -> Comparator.comparingInt(Produit::getStock).thenComparing(Produit::getId);
            default -> Comparator.comparing(p -> p.getNom() == null ? "" : p.getNom().toLowerCase());
        };

        return produits.values().stream()
                .filter(p -> q.isEmpty() || (p.getNom() != null && p.getNom().toLowerCase().contains(q)))
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Produit> trouverParId(long id) {
        return Optional.ofNullable(produits.get(id));
    }

    @Override
    public Produit creer(Produit produit) {
        long id = sequence.incrementAndGet();
        produit.setId(id);
        produits.put(id, produit);
        return produit;
    }

    @Override
    public void modifier(Produit produit) {
        if (produit.getId() == null || !produits.containsKey(produit.getId())) {
            throw new DonneesException("Product not found id=" + produit.getId());
        }
        produits.put(produit.getId(), produit);
    }

    @Override
    public void supprimer(long id) {
        produits.remove(id);
    }
}
