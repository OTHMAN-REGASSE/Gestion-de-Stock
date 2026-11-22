package gestionstocksamsung.model;

public class Produit {
    private int idProduit;
    private String nom;
    private String description;
    private double prix;
    private int quantite;
    private int idCategorie;

    // Constructeur vide
    public Produit() {
    }

    // Constructeur sans ID
    public Produit(String nom, String description, double prix,
                   int quantite, int idCategorie) {
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.quantite = quantite;
        this.idCategorie = idCategorie;
    }

    // Constructeur avec ID
    public Produit(int idProduit, String nom, String description,
                   double prix, int quantite, int idCategorie) {
        this.idProduit = idProduit;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.quantite = quantite;
        this.idCategorie = idCategorie;
    }

    // Getters et Setters
    public int getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(int idProduit) {
        this.idProduit = idProduit;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public int getIdCategorie() {
        return idCategorie;
    }

    public void setIdCategorie(int idCategorie) {
        this.idCategorie = idCategorie;
    }
}