package Model.EmploisDeTemps;

public class Sceance {
    private String id;
    private String coursId;
    private String formationId;
    private Horraire horraire;
    private String salle;
    private String formateurId;

    public Sceance(String id, String coursId, String formationId, Horraire horraire, 
                   String salle, String formateurId) {
        this.id = id;
        this.coursId = coursId;
        this.formationId = formationId;
        this.horraire = horraire;
        this.salle = salle;
        this.formateurId = formateurId;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getCoursId() { return coursId; }
    public void setCoursId(String coursId) { this.coursId = coursId; }
    
    public String getFormationId() { return formationId; }
    public void setFormationId(String formationId) { this.formationId = formationId; }
    
    public Horraire getHorraire() { return horraire; }
    public void setHorraire(Horraire horraire) { this.horraire = horraire; }
    
    public String getSalle() { return salle; }
    public void setSalle(String salle) { this.salle = salle; }
    
    public String getFormateurId() { return formateurId; }
    public void setFormateurId(String formateurId) { this.formateurId = formateurId; }

    @Override
    public String toString() {
        return "Séance " + id + " - " + horraire.toString() + " - Salle: " + salle;
    }
}