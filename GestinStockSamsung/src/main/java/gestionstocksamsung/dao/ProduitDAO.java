package gestionstocksamsung.dao;

import gestionstocksamsung.model.Produit;
import gestionstocksamsung.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProduitDAO {

    // Transforme la ligne courante du ResultSet en objet Produit
    private Produit mapProduit(ResultSet rs) throws SQLException {
        return new Produit(
            rs.getInt("id_produit"),
            rs.getString("nom"),
            rs.getString("description"),
            rs.getDouble("prix"),
            rs.getInt("quantite"),
            rs.getInt("id_categorie"));
    }

    // 1. Lister tous les produits
    public List<Produit> findAll() throws SQLException {
        List<Produit> liste = new ArrayList<>();
        String sql = "SELECT * FROM produit ORDER BY nom";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(mapProduit(rs));
            }
        }
        return liste;
    }

    // 2. Trouver un produit par son id (null si introuvable)
    public Produit findById(int idProduit) throws SQLException {
        String sql = "SELECT * FROM produit WHERE id_produit = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProduit);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapProduit(rs);
                }
            }
        }
        return null;
    }

    // 3. Lister les produits d'une catégorie
    public List<Produit> findByCategorie(int idCategorie) throws SQLException {
        List<Produit> liste = new ArrayList<>();
        String sql = "SELECT * FROM produit WHERE id_categorie = ? ORDER BY nom";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCategorie);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(mapProduit(rs));
                }
            }
        }
        return liste;
    }

    // 4. Produits dont le stock est faible (ex. seuil = 10)
    public List<Produit> findStockFaible(int seuil) throws SQLException {
        List<Produit> liste = new ArrayList<>();
        String sql = "SELECT * FROM produit WHERE quantite <= ? ORDER BY quantite";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, seuil);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(mapProduit(rs));
                }
            }
        }
        return liste;
    }

    // 5. Ajouter un produit
    public void insert(Produit p) throws SQLException {
        String sql = "INSERT INTO produit (nom, description, prix, quantite, id_categorie) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNom());
            ps.setString(2, p.getDescription());
            ps.setDouble(3, p.getPrix());
            ps.setInt(4, p.getQuantite());
            ps.setInt(5, p.getIdCategorie());
            ps.executeUpdate();
        }
    }

    // 6. Modifier un produit
    public void update(Produit p) throws SQLException {
        String sql = "UPDATE produit SET nom = ?, description = ?, prix = ?, "
                   + "quantite = ?, id_categorie = ? WHERE id_produit = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNom());
            ps.setString(2, p.getDescription());
            ps.setDouble(3, p.getPrix());
            ps.setInt(4, p.getQuantite());
            ps.setInt(5, p.getIdCategorie());
            ps.setInt(6, p.getIdProduit());
            ps.executeUpdate();
        }
    }

    // 7. Supprimer un produit
    public void delete(int idProduit) throws SQLException {
        String sql = "DELETE FROM produit WHERE id_produit = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProduit);
            ps.executeUpdate();
        }
    }
}