
package gestionstocksamsung.model;

public class Utilisateur {

    private int idUtilisateur;
    private String nom;
    private String email;
    private String telephone;
    private String motDePasse;

    // Constructeur vide
    public Utilisateur() {
    }

    // Constructeur sans ID
    public Utilisateur(String nom, String email,
                       String telephone, String motDePasse) {
        this.nom = nom;
        this.email = email;
        this.telephone = telephone;
        this.motDePasse = motDePasse;
    }

    // Constructeur avec ID
    public Utilisateur(int idUtilisateur, String nom,
                       String email, String telephone,
                       String motDePasse) {
        this.idUtilisateur = idUtilisateur;
        this.nom = nom;
        this.email = email;
        this.telephone = telephone;
        this.motDePasse = motDePasse;
    }

    public int getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }
}
