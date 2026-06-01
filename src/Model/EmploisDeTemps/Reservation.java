package Model.EmploisDeTemps;



public class Reservation {
    private String id;
    private String ressourceId;
    private String utilisateurId;
    private Horraire horraire;
    private String statut;

    public Reservation(String id, String ressourceId, String utilisateurId, Horraire horraire) {
        this.id = id;
        this.ressourceId = ressourceId;
        this.utilisateurId = utilisateurId;
        this.horraire = horraire;
        this.statut = "en attente";
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getRessourceId() { return ressourceId; }
    public void setRessourceId(String ressourceId) { this.ressourceId = ressourceId; }
    
    public String getUtilisateurId() { return utilisateurId; }
    public void setUtilisateurId(String utilisateurId) { this.utilisateurId = utilisateurId; }
    
    public Horraire getHorraire() { return horraire; }
    public void setHorraire(Horraire horraire) { this.horraire = horraire; }
    
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public void confirmer() {
        this.statut = "confirmé";
    }

    public void annuler() {
        this.statut = "annulé";
    }

    @Override
    public String toString() {
        return "Réservation " + id + " - " + statut + " - " + horraire.toString();
    }
}