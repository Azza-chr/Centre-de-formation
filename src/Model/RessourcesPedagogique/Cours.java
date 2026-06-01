package Model.RessourcesPedagogique;

public class Cours {
    private String id;
    private String titre;
    private String contenu;
    private int duree;
    private String formateurId;

    public Cours(String id, String titre, String contenu, int duree, String formateurId) {
        this.id = id;
        this.titre = titre;
        this.contenu = contenu;
        this.duree = duree;
        this.formateurId = formateurId;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    
    public String getContenu() { return contenu; }
    public void setContenu(String contenu) { this.contenu = contenu; }
    
    public int getDuree() { return duree; }
    public void setDuree(int duree) { this.duree = duree; }
    
    public String getFormateurId() { return formateurId; }
    public void setFormateurId(String formateurId) { this.formateurId = formateurId; }

    @Override
    public String toString() {
        return titre + " (" + duree + "h)";
    }
}