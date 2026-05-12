package application;

public class Etudiant {

    // ===== Attributs =====
    private int id;
    private String nom;
    private String prenom;
    private String sexe;
    private String filiere;

    // ===== Constructeur 1 : AVEC id (lecture depuis la BD) =====
    public Etudiant(int id, String nom, String prenom, String sexe, String filiere) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.filiere = filiere;
    }

    // ===== Constructeur 2 : SANS id (l'id sera auto-incrémenté par MySQL) =====
    public Etudiant(String nom, String prenom, String sexe, String filiere) {
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.filiere = filiere;
    }

    // ===== Getters =====
    public int getId()          { return id; }
    public String getNom()      { return nom; }
    public String getPrenom()   { return prenom; }
    public String getSexe()     { return sexe; }
    public String getFiliere()  { return filiere; }

    // ===== Setters =====
    public void setId(int id)           { this.id = id; }
    public void setNom(String nom)      { this.nom = nom; }
    public void setPrenom(String p)     { this.prenom = p; }
    public void setSexe(String s)       { this.sexe = s; }
    public void setFiliere(String f)    { this.filiere = f; }

    // ===== toString (utile pour déboguer) =====
    @Override
    public String toString() {
        return "Etudiant{id=" + id + ", nom=" + nom +
               ", prenom=" + prenom + ", sexe=" + sexe +
               ", filiere=" + filiere + "}";
    }
}