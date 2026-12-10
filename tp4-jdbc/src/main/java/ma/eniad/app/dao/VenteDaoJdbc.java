package ma.eniad.app.dao;

import ma.eniad.app.model.Vente;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VenteDaoJdbc implements VenteDao {

    @Override
    public void vendre(long produitId, int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        String selectSql = "SELECT prix, stock FROM produit WHERE id = ? FOR UPDATE";
        String updateSql = "UPDATE produit SET stock = stock - ? WHERE id = ? AND stock >= ?";
        String insertSql = "INSERT INTO vente (produit_id, quantite, prix_unitaire) VALUES (?, ?, ?)";

        Connection conn = null;
        try {
            conn = FabriqueConnexion.obtenirConnexion();
            conn.setAutoCommit(false);

            BigDecimal prixUnitaire;
            int stockActuel;

            try (PreparedStatement psSelect = conn.prepareStatement(selectSql)) {
                psSelect.setLong(1, produitId);
                try (ResultSet rs = psSelect.executeQuery()) {
                    if (!rs.next()) {
                        throw new DonneesException("Product not found id=" + produitId);
                    }
                    prixUnitaire = rs.getBigDecimal("prix");
                    stockActuel = rs.getInt("stock");
                }
            }

            if (stockActuel < quantite) {
                throw new StockInsuffisantException(
                        "Not enough stock (available: " + stockActuel + ", asked: " + quantite + ")"
                );
            }

            try (PreparedStatement psUpdate = conn.prepareStatement(updateSql)) {
                psUpdate.setInt(1, quantite);
                psUpdate.setLong(2, produitId);
                psUpdate.setInt(3, quantite);
                int updated = psUpdate.executeUpdate();
                if (updated == 0) {
                    throw new StockInsuffisantException("Not enough stock for sale");
                }
            }

            try (PreparedStatement psInsert = conn.prepareStatement(insertSql)) {
                psInsert.setLong(1, produitId);
                psInsert.setInt(2, quantite);
                psInsert.setBigDecimal(3, prixUnitaire);
                psInsert.executeUpdate();
            }

            conn.commit();
        } catch (StockInsuffisantException e) {
            rollbackQuietly(conn);
            throw e;
        } catch (SQLException e) {
            rollbackQuietly(conn);
            throw new DonneesException("Transaction error while saving sale", e);
        } catch (RuntimeException e) {
            rollbackQuietly(conn);
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException ignored) {
                }
            }
        }
    }

    @Override
    public List<Vente> trouverToutesAvecProduit() {
        String sql = "SELECT v.id, v.produit_id, p.nom AS produit_nom, v.quantite, v.prix_unitaire, v.date_vente " +
                     "FROM vente v JOIN produit p ON v.produit_id = p.id ORDER BY v.date_vente DESC, v.id DESC";
        List<Vente> ventes = new ArrayList<>();
        try (Connection conn = FabriqueConnexion.obtenirConnexion();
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

    private void rollbackQuietly(Connection conn) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException ignored) {
            }
        }
    }
}
