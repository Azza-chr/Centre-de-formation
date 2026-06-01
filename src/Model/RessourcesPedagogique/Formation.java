package Model.RessourcesPedagogique;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract sealed class Formation permits FormationEnLigne, FormationPresentiel {
    private String id;
    private String titre;
    private String description;
    private int duree;
    private Map<String, Cours> cours;

    public Formation(String id, String titre, String description, int duree) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.duree = duree;
        this.cours = new HashMap<>();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public int getDuree() { return duree; }
    public void setDuree(int duree) { this.duree = duree; }
    
    public Map<String, Cours> getCours() { return cours; }

    public void ajouterCours(Cours c) throws RessourcesPedagogiqueException {
        if (c == null) throw new RessourcesPedagogiqueException("Cours ne peut pas être null");
        if (cours.containsKey(c.getId())) {
            throw new RessourcesPedagogiqueException("Cours avec ID " + c.getId() + " existe déjà");
        }
        cours.put(c.getId(), c);
    }

    public Cours obtenirCours(String id) throws RessourcesPedagogiqueException {
        Cours c = cours.get(id);
        if (c == null) throw new RessourcesPedagogiqueException("Cours introuvable: " + id);
        return c;
    }

    public void modifierCours(String id, Cours nouveauCours) throws RessourcesPedagogiqueException {
        if (!cours.containsKey(id)) {
            throw new RessourcesPedagogiqueException("Cours introuvable: " + id);
        }
        cours.put(id, nouveauCours);
    }

    public void supprimerCours(String id) throws RessourcesPedagogiqueException {
        if (cours.remove(id) == null) {
            throw new RessourcesPedagogiqueException("Cours introuvable: " + id);
        }
    }

    public List<Cours> filtrerCoursParDuree(int dureeMin) {
        return cours.values().stream()
                .filter(c -> c.getDuree() >= dureeMin)
                .collect(Collectors.toList());
    }

    public double calculerDureeTotale() {
        return cours.values().stream()
                .mapToInt(Cours::getDuree)
                .sum();
    }

    public abstract String getType();
    
    @Override
    public String toString() {
        return titre + " (" + getType() + ") - " + cours.size() + " cours";
    }
}