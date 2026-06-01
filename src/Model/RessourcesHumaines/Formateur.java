package Model.RessourcesHumaines;

import java.util.*;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author azzao
 */
final public class Formateur extends Personne {
    private String specialite;
    private ArrayList<Etudiant> etudiants;
    private double salaire;
    private String experience;
    
    public Formateur(String nom,String prenom, String email ,String dateNaiss , String adresse, int Tel, int cin,String specialite,String experience , double salaire){
        super(nom,prenom,email, dateNaiss, adresse, Tel, cin);
        this.specialite = specialite;
        this.experience=experience;
        this.salaire=salaire;
        this.etudiants=new ArrayList<>();
    }
    
    public String getSpecialite() {
        return specialite;
    }
    
    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
    
    public String getExp() {
        return experience;
    }
    
    public void setExp(String experience) {
        this.experience = experience;
    }
    
    public double getSalaire(){
        return salaire;
    }
    
    public void SetSalaire(double salaire){
        this.salaire=salaire;
    }
    
    public ArrayList<Etudiant> getEtudiant(){
        return etudiants;
    }
    
    public void SetEtudiants(ArrayList<Etudiant> etudiants){
        this.etudiants=etudiants;
    }
    
    @Override
    public void afficher() {
        System.out.println("===== FORMATEUR =====");
        System.out.println("Spécialité: " + specialite);
        System.out.println("Nombre d'étudiants: " + etudiants.size()); 
    }
}
