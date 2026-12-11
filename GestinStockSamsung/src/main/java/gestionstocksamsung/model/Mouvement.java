
package gestionstocksamsung.model;

import java.sql.Timestamp;

public class Mouvement {

    private int idMouvement;
    private String type;
    private int quantite;
    private Timestamp dateMouvement;
    private int idProduit;
    private int idUtilisateur;

    // Informations supplémentaires pour l'affichage
    private String nomProduit;
    private String nomUtilisateur;

    public Mouvement() {
    }

    public Mouvement(String type, int quantite,
                     int idProduit, int idUtilisateur) {
        this.type = type;
        this.quantite = quantite;
        this.idProduit = idProduit;
        this.idUtilisateur = idUtilisateur;
    }

    public int getIdMouvement() {
        return idMouvement;
    }

    public void setIdMouvement(int idMouvement) {
        this.idMouvement = idMouvement;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public Timestamp getDateMouvement() {
        return dateMouvement;
    }

    public void setDateMouvement(Timestamp dateMouvement) {
        this.dateMouvement = dateMouvement;
    }

    public int getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(int idProduit) {
        this.idProduit = idProduit;
    }

    public int getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public String getNomProduit() {
        return nomProduit;
    }

    public void setNomProduit(String nomProduit) {
        this.nomProduit = nomProduit;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }
}
