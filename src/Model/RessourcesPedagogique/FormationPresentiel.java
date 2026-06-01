package Model.RessourcesPedagogique;

public final class FormationPresentiel extends Formation {
    private String salle;
    private String adresse;
    private int capaciteMax;

    public FormationPresentiel(String id, String titre, String description, int duree,
                               String salle, String adresse, int capaciteMax) {
        super(id, titre, description, duree);
        this.salle = salle;
        this.adresse = adresse;
        this.capaciteMax = capaciteMax;
    }

    public String getSalle() { return salle; }
    public void setSalle(String salle) { this.salle = salle; }
    
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    
    public int getCapaciteMax() { return capaciteMax; }
    public void setCapaciteMax(int capaciteMax) { this.capaciteMax = capaciteMax; }

    @Override
    public String getType() {
        return "Présentiel";
    }

    @Override
    public String toString() {
        return super.toString() + " - Salle: " + salle;
    }
}