
package gestionstocksamsung.dao;

import gestionstocksamsung.model.Categorie;
import gestionstocksamsung.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategorieDAO {

    // Afficher toutes les catégories
    public List<Categorie> findAll() throws SQLException {

        List<Categorie> liste = new ArrayList<>();

        String sql = "SELECT * FROM categorie ORDER BY nom";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Categorie c = new Categorie(
                    rs.getInt("id_categorie"),
                    rs.getString("nom"),
                    rs.getString("description")
                );

                liste.add(c);
            }
        }

        return liste;
    }

    // Ajouter une catégorie
    public void insert(Categorie c) throws SQLException {

        String sql = "INSERT INTO categorie (nom, description) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNom());
            ps.setString(2, c.getDescription());

            ps.executeUpdate();
        }
    }

    // Modifier une catégorie
    public void update(Categorie c) throws SQLException {

        String sql = "UPDATE categorie SET nom = ?, description = ? WHERE id_categorie = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNom());
            ps.setString(2, c.getDescription());
            ps.setInt(3, c.getIdCategorie());

            ps.executeUpdate();
        }
    }

    // Supprimer une catégorie
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM categorie WHERE id_categorie = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
