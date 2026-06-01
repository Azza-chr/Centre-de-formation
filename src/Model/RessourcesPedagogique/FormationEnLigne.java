package Model.RessourcesPedagogique;

public final class FormationEnLigne extends Formation {
    private String plateforme;
    private String lienAcces;
    private boolean enDirect;

    public FormationEnLigne(String id, String titre, String description, int duree, 
                            String plateforme, String lienAcces, boolean Endirect) {
        super(id, titre, description, duree);
        this.plateforme = plateforme;
        this.lienAcces = lienAcces;
        this.enDirect = Endirect;
        
    }

    public String getPlateforme() { return plateforme; }
    public void setPlateforme(String plateforme) { this.plateforme = plateforme; }
    
    public String getLienAcces() { return lienAcces; }
    public void setLienAcces(String lienAcces) { this.lienAcces = lienAcces; }
    
    public boolean isEnDirect() { return enDirect; }
    public void setEnDirect(boolean enDirect) { this.enDirect = enDirect; }

    @Override
    public String getType() {
        return "En Ligne";
    }

    @Override
    public String toString() {
        return super.toString() + " - Plateforme: " + plateforme;
    }
}