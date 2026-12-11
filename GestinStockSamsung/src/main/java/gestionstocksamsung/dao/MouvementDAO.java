
package gestionstocksamsung.dao;

import gestionstocksamsung.model.Mouvement;
import gestionstocksamsung.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class MouvementDAO {

    // Afficher tous les mouvements
    public List<Mouvement> findAll() throws SQLException {

        List<Mouvement> mouvements = new ArrayList<>();

        String sql =
            "SELECT m.id_mouvement, m.type, m.quantite, " +
            "m.date_mouvement, m.id_produit, m.id_utilisateur, " +
            "p.nom AS nom_produit, u.nom AS nom_utilisateur " +
            "FROM mouvement m " +
            "INNER JOIN produit p ON m.id_produit = p.id_produit " +
            "INNER JOIN utilisateur u ON m.id_utilisateur = u.id_utilisateur " +
            "ORDER BY m.date_mouvement DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Mouvement m = new Mouvement();

                m.setIdMouvement(rs.getInt("id_mouvement"));
                m.setType(rs.getString("type"));
                m.setQuantite(rs.getInt("quantite"));
                m.setDateMouvement(rs.getTimestamp("date_mouvement"));
                m.setIdProduit(rs.getInt("id_produit"));
                m.setIdUtilisateur(rs.getInt("id_utilisateur"));

                m.setNomProduit(rs.getString("nom_produit"));
                m.setNomUtilisateur(rs.getString("nom_utilisateur"));

                mouvements.add(m);
            }
        }

        return mouvements;
    }

    // Ajouter un mouvement et modifier le stock
    public void ajouter(Mouvement mouvement) throws SQLException {

        String type = mouvement.getType();

        if (!"ENTREE".equals(type) && !"SORTIE".equals(type)) {
            throw new SQLException("Type de mouvement invalide.");
        }

        if (mouvement.getQuantite() <= 0) {
            throw new SQLException("La quantité doit être supérieure à 0.");
        }

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            int stockActuel;

            // Verrouiller le produit pendant la transaction
            String sqlStock =
                "SELECT quantite FROM produit " +
                "WHERE id_produit = ? FOR UPDATE";

            try (PreparedStatement ps = con.prepareStatement(sqlStock)) {

                ps.setInt(1, mouvement.getIdProduit());

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException("Produit introuvable.");
                    }

                    stockActuel = rs.getInt("quantite");
                }
            }

            int nouveauStock;

            if ("ENTREE".equals(type)) {

                nouveauStock = Math.addExact(
                    stockActuel, mouvement.getQuantite()
                );

            } else {

                if (mouvement.getQuantite() > stockActuel) {
                    throw new SQLException(
                        "Stock insuffisant. Stock disponible : "
                        + stockActuel
                    );
                }

                nouveauStock = stockActuel - mouvement.getQuantite();
            }

            // Modifier la quantité du produit
            String sqlUpdate =
                "UPDATE produit SET quantite = ? WHERE id_produit = ?";

            try (PreparedStatement ps = con.prepareStatement(sqlUpdate)) {

                ps.setInt(1, nouveauStock);
                ps.setInt(2, mouvement.getIdProduit());

                ps.executeUpdate();
            }

            // Enregistrer le mouvement
            String sqlInsert =
                "INSERT INTO mouvement " +
                "(type, quantite, id_produit, id_utilisateur) " +
                "VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(sqlInsert)) {

                ps.setString(1, type);
                ps.setInt(2, mouvement.getQuantite());
                ps.setInt(3, mouvement.getIdProduit());
                ps.setInt(4, mouvement.getIdUtilisateur());

                ps.executeUpdate();
            }

            // Valider la transaction
            con.commit();

        } catch (SQLException | ArithmeticException e) {

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    e.addSuppressed(ex);
                }
            }

            if (e instanceof SQLException) {
                throw (SQLException) e;
            }

            throw new SQLException("Dépassement de capacité du stock.", e);

        } finally {

            if (con != null) {
                try {
                    con.setAutoCommit(true);
                } catch (SQLException e) {
                    // La connexion sera fermée ensuite.
                }

                con.close();
            }
        }
    }
}
