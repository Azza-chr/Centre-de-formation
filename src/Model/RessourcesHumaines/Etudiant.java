package Model.RessourcesHumaines;

import java.util.*;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author azzao
 */
 public non-sealed class Etudiant extends Personne {
    private String classe;
    private String niveau;
    private String filiere;
    private float moyenne;
    private HashMap<Integer, String> pack;
    private ArrayList<Float> notes;
    
    public Etudiant(String nom,String prenom,String email,String dateNaiss , String adresse, int Tel, int cin,String classe,String niveau,String filiere,float moyenne){
        super(nom, prenom, email, dateNaiss, adresse, Tel, cin);

        this.classe=classe;
        this.niveau=niveau;
        this.filiere=filiere;
        this.moyenne=moyenne;
        this.notes=new ArrayList<>();
        this.pack = new HashMap<>();
    }
    
    public String getClasse() { 
        return classe; 
    }
    
    
    public void setClasse(String classe) { 
        this.classe = classe; 
    }
    
    public String getFiliere() { 
        return filiere; 
    }
    
    
    public void setFiliere(String filiere) { 
        this.filiere = filiere; 
    }
    
    public String getNiveau() { 
        return niveau; 
    }
    
    
    public void setNiveau(String niveau) { 
        this.niveau = niveau; 
    }
    
    public float getMoyenne() { 
        return moyenne; 
    }
    
    
    public void setMoyenne(float moyenne) { 
        this.moyenne = moyenne; 
    }
    
    public ArrayList<Float> getNotes(){
        return notes;
    }
    
    public void setNotes(ArrayList<Float> notes){
        this.notes=notes;
    }
    
    public HashMap<Integer, String> getPack(){
        return pack;
    }
    
    public void setPack(HashMap<Integer, String> pack){
        this.pack=pack;
    }
    
    public void ajouterNote(float note) {
        notes.add(note);
        calculerMoy(notes);
    }
    
    public void supprimerNote(int index) {
        if (index >= 0 && index < notes.size()) {
            notes.remove(index);
            calculerMoy(notes);
        }
    }
    
     public void modifierNote(int index, float nouvelleNote) {
        if (index >= 0 && index < notes.size()) {
            notes.set(index, nouvelleNote);
            calculerMoy(notes);
        }
    }
     
    public float calculerMoy(ArrayList<Float> notes) {
        if (notes.isEmpty()) return 0;
        float somme = 0;
        for (float note : notes) somme += note;
        this.moyenne = somme / notes.size();
        return this.moyenne;
    }
    
    public boolean avoirCertif(float moy) {
        return moy >= 10;
    }
    
    public void ajouterFormation(int id, String formation) {
        pack.put(id, formation);
    }
    
    public void supprimerFormation(int id) {
        pack.remove(id);
    }
    
    public String getFormation(int id) {
        return pack.get(id);
    }
    
    public void changerClasse(String nouvelleClasse) {
        this.classe = nouvelleClasse;
    }
    
    public void changerNiveau(String nouveauNiveau) {
        this.niveau = nouveauNiveau;
    }
    
    @Override
    public void afficher() {
        System.out.println("===== ÉTUDIANT =====");
        System.out.println("Classe: " + classe);
        System.out.println("Niveau: " + niveau);
        System.out.println("Moyenne: " + moyenne);
        System.out.println("Formations: " + pack.size());
    }
    
}
