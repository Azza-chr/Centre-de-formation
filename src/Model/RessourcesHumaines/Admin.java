/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.RessourcesHumaines;

/**
 *
 * @author azzao
 */
public final class Admin extends Personne {
    private String mdp;
    private String departement;
    private boolean acces;
    
    public Admin(String nom,String prenom,String email, String dateNaiss, String adresse, int Tel, int cin, String mdp, String departement , boolean acces) {
        super(nom,prenom,email, dateNaiss, adresse, Tel, cin);
        this.mdp = mdp;
        this.departement=departement;
        this.acces = true;
    }
    
     public String getMdp() { 
         return mdp; 
     
    }
     
    public void setMdp(String mdp) { 
        this.mdp = mdp; 
    }
    
    public String getDepartement() { 
        return departement; 
    }
    
    public void setDepartement(String departement) {
        this.departement = departement; 
    }
    
    public boolean getAcces() { 
        return acces; 
    }
    
    public void setAcces(boolean acces) { 
        this.acces = acces; 
    }
    
    public void donnerAccess() {
        this.acces = true;
        System.out.println("Accès accordé");
    }
    
    public void bloquerAcces() {
        this.acces = false;
        System.out.println("Accès bloqué");
    }
    
    public void changerMotDePasse(String ancienMdp, String nouveauMdp) {
        if (this.mdp.equals(ancienMdp)) {
            this.mdp = nouveauMdp;
            System.out.println("Mot de passe changé");
        } else {
            System.out.println("Ancien mot de passe incorrect");
        }    
    }
    
     @Override
    public void afficher() {
        System.out.println("===== ADMINISTRATEUR =====");
        System.out.println("Département: " + departement);
        System.out.println("Accès: " + acces);
    }
}
