package Model.RessourcesHumaines;

public sealed abstract class Personne implements Affichable
        permits Etudiant, Formateur, Admin {

    private String nom;
    private String prenom;
    private String email;
    private String dateNaiss;
    private String adresse;
    private int tel;
    private int cin;

    public Personne(String nom, String prenom, String email, String dateNaiss,
                    String adresse, int tel, int cin) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.dateNaiss = dateNaiss;
        this.adresse = adresse;
        this.tel = tel;
        this.cin = cin;
    }

    // --------- GETTERS ---------
    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    public String getDateNaiss() {
        return dateNaiss;
    }

    public String getAdresse() {
        return adresse;
    }

    public int getTel() {
        return tel;
    }

    public int getCin() {
        return cin;
    }

    // --------- SETTERS ---------
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDateNaiss(String dateNaiss) {
        this.dateNaiss = dateNaiss;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setTel(int tel) {
        this.tel = tel;
    }

    public void setCin(int cin) {
        this.cin = cin;
    }

    @Override
    public void afficher() {
        System.out.println("Nom: " + nom);
        System.out.println("Prenom: " + prenom);
        System.out.println("CIN: " + cin);
        System.out.println("Téléphone: " + tel);
    }
}
