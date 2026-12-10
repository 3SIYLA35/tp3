package ma.eniad.app.dao;

import jakarta.annotation.Resource;
import jakarta.enterprise.context.ApplicationScoped;
import ma.eniad.app.model.Produit;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProduitDaoJdbc implements ProduitDao {

    @Resource(name = "jdbc/boutique")
    private DataSource dataSource;

    private Produit mapProduit(ResultSet rs) throws SQLException {
        Produit p = new Produit();
        p.setId(rs.getLong("id"));
        p.setNom(rs.getString("nom"));
        p.setDescription(rs.getString("description"));
        p.setPrix(rs.getBigDecimal("prix"));
        p.setStock(rs.getInt("stock"));
        return p;
    }

    private String resolveOrderBy(String tri) {
        if (tri == null) {
            return "nom ASC, id ASC";
        }
        return switch (tri) {
            case "prix" -> "prix ASC, id ASC";
            case "prix_desc" -> "prix DESC, id ASC";
            case "stock" -> "stock ASC, id ASC";
            case "nom" -> "nom ASC, id ASC";
            default -> "nom ASC, id ASC";
        };
    }

    @Override
    public List<Produit> trouverTous() {
        return rechercher(null, "nom");
    }

    @Override
    public List<Produit> rechercher(String motCle, String tri) {
        String orderBy = resolveOrderBy(tri);
        boolean hasFilter = motCle != null && !motCle.trim().isEmpty();
        String sql = hasFilter
                ? "SELECT id, nom, description, prix, stock FROM produit WHERE LOWER(nom) LIKE ? ORDER BY " + orderBy
                : "SELECT id, nom, description, prix, stock FROM produit ORDER BY " + orderBy;

        List<Produit> liste = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (hasFilter) {
                ps.setString(1, "%" + motCle.trim().toLowerCase() + "%");
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(mapProduit(rs));
                }
            }
            return liste;
        } catch (SQLException e) {
            throw new DonneesException("Error search products", e);
        }
    }

    @Override
    public Optional<Produit> trouverParId(long id) {
        String sql = "SELECT id, nom, description, prix, stock FROM produit WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapProduit(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DonneesException("Error find product id=" + id, e);
        }
    }

    @Override
    public Produit creer(Produit produit) {
        String sql = "INSERT INTO produit (nom, description, prix, stock) VALUES (?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, produit.getNom());
            ps.setString(2, produit.getDescription());
            ps.setBigDecimal(3, produit.getPrix());
            ps.setInt(4, produit.getStock());

            int affected = ps.executeUpdate();
            if (affected == 0) {
                throw new DonneesException("Create product failed");
            }
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    produit.setId(keys.getLong(1));
                }
            }
            return produit;
        } catch (SQLException e) {
            throw new DonneesException("Error insert product", e);
        }
    }

    @Override
    public void modifier(Produit produit) {
        String sql = "UPDATE produit SET nom = ?, description = ?, prix = ?, stock = ? WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, produit.getNom());
            ps.setString(2, produit.getDescription());
            ps.setBigDecimal(3, produit.getPrix());
            ps.setInt(4, produit.getStock());
            ps.setLong(5, produit.getId());

            int affected = ps.executeUpdate();
            if (affected == 0) {
                throw new DonneesException("No product found id=" + produit.getId());
            }
        } catch (SQLException e) {
            throw new DonneesException("Error update product id=" + produit.getId(), e);
        }
    }

    @Override
    public void supprimer(long id) {
        String sql = "DELETE FROM produit WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DonneesException("Error delete product id=" + id, e);
        }
    }

    @Override
    public boolean diminuerStock(long id, int quantite) {
        String sql = "UPDATE produit SET stock = stock - ? WHERE id = ? AND stock >= ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, quantite);
            ps.setLong(2, id);
            ps.setInt(3, quantite);
            int updated = ps.executeUpdate();
            return updated > 0;
        } catch (SQLException e) {
            throw new DonneesException("Error update stock id=" + id, e);
        }
    }
}
