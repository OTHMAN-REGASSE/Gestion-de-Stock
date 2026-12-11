package gestionstocksamsung.dao;

import gestionstocksamsung.model.Utilisateur;
import gestionstocksamsung.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDAO {

    // Transformer une ligne SQL en objet Utilisateur
    private Utilisateur mapUtilisateur(ResultSet rs)
            throws SQLException {

        return new Utilisateur(
            rs.getInt("id_utilisateur"),
            rs.getString("nom"),
            rs.getString("email"),
            rs.getString("telephone"),
            rs.getString("mot_de_passe")
        );
    }

    // 1. Afficher tous les utilisateurs
    public List<Utilisateur> findAll() throws SQLException {

        List<Utilisateur> liste = new ArrayList<>();

        String sql = "SELECT * FROM utilisateur ORDER BY nom";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(mapUtilisateur(rs));
            }
        }

        return liste;
    }

    // 2. Chercher un utilisateur par ID
    public Utilisateur findById(int id) throws SQLException {

        String sql = "SELECT * FROM utilisateur "
                   + "WHERE id_utilisateur = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapUtilisateur(rs);
                }
            }
        }

        return null;
    }

    // 3. Ajouter un utilisateur
    public void insert(Utilisateur u) throws SQLException {

        String sql = "INSERT INTO utilisateur "
                   + "(nom, email, telephone, mot_de_passe) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNom());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getTelephone());
            ps.setString(4, u.getMotDePasse());

            ps.executeUpdate();
        }
    }

    // 4. Modifier les informations sans changer le mot de passe
    public void update(Utilisateur u) throws SQLException {

        String sql = "UPDATE utilisateur SET "
                   + "nom = ?, email = ?, telephone = ? "
                   + "WHERE id_utilisateur = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNom());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getTelephone());
            ps.setInt(4, u.getIdUtilisateur());

            ps.executeUpdate();
        }
    }

    // 5. Modifier le mot de passe
    public void updatePassword(int id, String motDePasse)
            throws SQLException {

        String sql = "UPDATE utilisateur SET mot_de_passe = ? "
                   + "WHERE id_utilisateur = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, motDePasse);
            ps.setInt(2, id);

            ps.executeUpdate();
        }
    }

    // 6. Supprimer un utilisateur
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM utilisateur "
                   + "WHERE id_utilisateur = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
