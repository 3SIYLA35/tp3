package ma.eniad.app.dao;

import jakarta.annotation.Resource;
import jakarta.enterprise.context.ApplicationScoped;
import ma.eniad.app.model.Vente;
import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class VenteDaoJdbc implements VenteDao {

    @Resource(name = "jdbc/boutique")
    private DataSource dataSource;

    @Override
    public void enregistrer(long produitId, int quantite) {
        String priceSql = "SELECT prix FROM produit WHERE id = ?";
        String insertSql = "INSERT INTO vente (produit_id, quantite, prix_unitaire) VALUES (?, ?, ?)";

        try (Connection conn = dataSource.getConnection()) {
            BigDecimal prixUnitaire;
            try (PreparedStatement psPrice = conn.prepareStatement(priceSql)) {
                psPrice.setLong(1, produitId);
                try (ResultSet rs = psPrice.executeQuery()) {
                    if (!rs.next()) {
                        throw new DonneesException("Product not found id=" + produitId);
                    }
                    prixUnitaire = rs.getBigDecimal("prix");
                }
            }

            try (PreparedStatement psInsert = conn.prepareStatement(insertSql)) {
                psInsert.setLong(1, produitId);
                psInsert.setInt(2, quantite);
                psInsert.setBigDecimal(3, prixUnitaire);
                psInsert.executeUpdate();
            }
        } catch (SQLException e) {
            throw new DonneesException("Error saving sale", e);
        }
    }

    @Override
    public long compterPourProduit(long produitId) {
        String sql = "SELECT COUNT(*) FROM vente WHERE produit_id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, produitId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
                return 0L;
            }
        } catch (SQLException e) {
            throw new DonneesException("Error counting sales product id=" + produitId, e);
        }
    }

    @Override
    public List<Vente> trouverToutesAvecProduit() {
        String sql = "SELECT v.id, v.produit_id, p.nom AS produit_nom, v.quantite, v.prix_unitaire, v.date_vente " +
                     "FROM vente v JOIN produit p ON v.produit_id = p.id ORDER BY v.date_vente DESC, v.id DESC";
        List<Vente> ventes = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Vente v = new Vente();
                v.setId(rs.getLong("id"));
                v.setProduitId(rs.getLong("produit_id"));
                v.setProduitNom(rs.getString("produit_nom"));
                v.setQuantite(rs.getInt("quantite"));
                v.setPrixUnitaire(rs.getBigDecimal("prix_unitaire"));
                Timestamp ts = rs.getTimestamp("date_vente");
                if (ts != null) {
                    v.setDateVente(ts.toLocalDateTime());
                }
                ventes.add(v);
            }
            return ventes;
        } catch (SQLException e) {
            throw new DonneesException("Error loading sales list", e);
        }
    }
}
