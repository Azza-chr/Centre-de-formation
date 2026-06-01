/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.RessourcesFinancieres;

/**
 *
 * @author azzao
 */
public class Paiement {
    private int IdFacture;
    private int Montant;
    private float prixFormation;
    private boolean statue;
    private String DDL;
    
    public Paiement(int IdFacture , int Montant , float PrixFormation , boolean statue , String DDL ){
        this.IdFacture=IdFacture;
        this.Montant=Montant;
        this.prixFormation=prixFormation;
        this.statue=statue;
        this.DDL=DDL;    
    }
    
    public int getIdFacture() {
        return IdFacture;
    }

    public void setIdFacture(int idFacture) {
        this.IdFacture = idFacture;
    }

    public int getMontant() {
        return Montant;
    }

    public void setMontant(int montant) {
        this.Montant = montant;
    }

    public float getPrixFormation() {
        return prixFormation;
    }

    public void setPrixFormation(float prixFormation) {
        this.prixFormation = prixFormation;
    }
    
    public boolean getStatue() {
        return statue;
    }

    public void setStatue(boolean statue) {
        this.statue = statue;
    }

    public String getDDL() {
        return DDL;
    }

    public void setDDL(String DDL) {
        this.DDL=DDL;
    }

    
    public void appliquerRemise(float pourcentageRemise, float montant) {
        if (pourcentageRemise > 0 && pourcentageRemise <= 100) {
            float nouveauPrix = prixFormation * (1 - pourcentageRemise / 100);
            this.prixFormation = nouveauPrix;
            System.out.println("Remise de " + pourcentageRemise + "% appliquée.");
            System.out.println("Nouveau montant total: " + montant);
        } else {
            System.out.println("Pourcentage de remise invalide.");
        }               
    }
    
    public String genererRecu() {
        StringBuilder recu = new StringBuilder();
        System.out.println("\n========== REÇU DE PAIEMENT ==========\n");
        System.out.println("Numéro de Facture: "+IdFacture);
        System.out.println("Montant payé: "+Montant+" DT\n");
        System.out.println("Statut: "+statue);
        return recu.toString();
    }
    
    public void envoyerRappel() {
        if (!statue ) {
            System.out.println("📧 RAPPEL DE PAIEMENT");
            System.out.println("Facture N°: " + IdFacture);
            System.out.println("Montant dû: " + Montant + " DT");
            System.out.println("Veuillez régulariser votre situation.");
        }
    }
    
    @Override
    public String toString() {
        return "Paiement{" +
                "IdFacture=" + IdFacture +
                ", Montant=" + Montant +
                ", PrixFormation=" + prixFormation +
                ", MontantTotal=" + Montant +
                ", Status='" + statue + '\'' +
                ", Deadline='" + DDL + '\'' +
                '}';
    }
   
}
