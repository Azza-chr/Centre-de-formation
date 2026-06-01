package Model.EmploisDeTemps;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EmploisDeTemps {
    private String id;
    private String nom;
    private List<Sceance> sceances;
    private Planifiable verificateur;

    public EmploisDeTemps(String id, String nom) {
        this.id = id;
        this.nom = nom;
        this.sceances = new ArrayList<>();
        this.verificateur = (debut, fin) -> {
            Horraire nouvelleHorraire = new Horraire(debut, fin);
            return sceances.stream()
                    .noneMatch(s -> s.getHorraire().chevauche(nouvelleHorraire));
        };
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public List<Sceance> getSceances() { return sceances; }

    public void ajouterSceance(Sceance s) throws EmploisDeTempsException {
        if (s == null) throw new EmploisDeTempsException("Séance ne peut pas être null");
        
        boolean conflit = sceances.stream()
                .anyMatch(existante -> existante.getHorraire().chevauche(s.getHorraire()));
        
        if (conflit) {
            throw new EmploisDeTempsException("Conflit d'horaire détecté");
        }
        sceances.add(s);
    }

    public Sceance obtenirSceance(String id) throws EmploisDeTempsException {
        return sceances.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new EmploisDeTempsException("Séance introuvable: " + id));
    }

    public void modifierSceance(String id, Sceance nouvelleSceance) throws EmploisDeTempsException {
        int index = -1;
        for (int i = 0; i < sceances.size(); i++) {
            if (sceances.get(i).getId().equals(id)) {
                index = i;
                break;
            }
        }
        if (index == -1) throw new EmploisDeTempsException("Séance introuvable: " + id);
        sceances.set(index, nouvelleSceance);
    }

    public void supprimerSceance(String id) throws EmploisDeTempsException {
        boolean removed = sceances.removeIf(s -> s.getId().equals(id));
        if (!removed) throw new EmploisDeTempsException("Séance introuvable: " + id);
    }

    public List<Sceance> obtenirSceancesParFormation(String formationId) {
        return sceances.stream()
                .filter(s -> s.getFormationId().equals(formationId))
                .collect(Collectors.toList());
    }

    public List<Sceance> obtenirSceancesParSalle(String salle) {
        return sceances.stream()
                .filter(s -> s.getSalle().equals(salle))
                .sorted((s1, s2) -> s1.getHorraire().debut().compareTo(s2.getHorraire().debut()))
                .collect(Collectors.toList());
    }

    public boolean verifierDisponibilite(LocalDateTime debut, LocalDateTime fin) {
        return verificateur.estDisponible(debut, fin);
    }
}