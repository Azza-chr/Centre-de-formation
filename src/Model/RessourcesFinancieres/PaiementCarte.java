/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.RessourcesFinancieres;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author azzao
 */
public class PaiementCarte extends Paiement{
    private int idCarte;
    private int code;
    private String numeroCarte;
    private String nomTitulaire;
    private String dateExpiration;
    private String typeCarte; 
    private final String numeroTransaction;
    private String numeroAutorisation;
    private final boolean transactionApprouvee;
    private static int compteurTransaction = 1;
    
    public PaiementCarte(int IdFacture, int Montant, float prixFormation, boolean statue, String DDL, int idCarte, int code, String numeroCarte, String nomTitulaire, String dateExpiration, String typeCarte) {
        super(IdFacture, Montant, prixFormation, statue, DDL);
        this.idCarte = idCarte;
        this.code = code;
        this.numeroCarte = numeroCarte;
        this.nomTitulaire = nomTitulaire;
        this.dateExpiration = dateExpiration;
        this.typeCarte = typeCarte;
        this.transactionApprouvee = false;
        this.numeroTransaction = genererNumeroTransaction();
    }
    
    public int getIdCarte() {
        return idCarte;
    }
    
    public void setIdCarte(int idCarte) {
        this.idCarte = idCarte;
    }
    
    public int getCode() {
        return code;
    }
    
    public void setCode(int code) {
        this.code = code;
    }
    
    public String getNumeroCarte() {
        return numeroCarte;
    }
    
    public void setNumeroCarte(String numeroCarte) {
        this.numeroCarte = numeroCarte;
    }
    
    public String getNomTitulaire() {
        return nomTitulaire;
    }
    
    public void setNomTitulaire(String nomTitulaire) {
        this.nomTitulaire = nomTitulaire;
    }
    
    public String getDateExpiration() {
        return dateExpiration;
    }
    
    public void setDateExpiration(String dateExpiration) {
        this.dateExpiration = dateExpiration;
    }
    
    public String getTypeCarte() {
        return typeCarte;
    }
    
    public void setTypeCarte(String typeCarte) {
        this.typeCarte = typeCarte;
    }
    
    public String getNumeroTransaction() {
        return numeroTransaction;
    }
    
    public String getNumeroAutorisation() {
        return numeroAutorisation;
    }
    
    public boolean isTransactionApprouvee() {
        return transactionApprouvee;
    }
    
    public void validerNumeroCarte() throws NumeroCarteInvalideException {
        if (numeroCarte == null || numeroCarte.isEmpty()) {
            throw new NumeroCarteInvalideException("Le numéro de carte ne peut pas être vide");
        }
        
        if (numeroCarte.length() < 13 || numeroCarte.length() > 19) {
            throw new NumeroCarteInvalideException(
                "Le numéro de carte doit contenir entre 13 et 19 chiffres. Longueur actuelle: " + numeroCarte.length()
            );
        }
        
        if (!numeroCarte.matches("\\d+")) {
            throw new NumeroCarteInvalideException("Le numéro de carte ne doit contenir que des chiffres");
        }
    }
    
    
    public void verifierSoldeAvecException() throws SoldeInsuffisantException {
        System.out.println("Vérification du solde...");
        Random rand = new Random();
        boolean soldeSuffisant = rand.nextInt(10) > 2;
        
        if (!soldeSuffisant) {
            int montantDisponible = rand.nextInt(getMontant());
            throw new SoldeInsuffisantException(
                "Solde insuffisant pour effectuer cette transaction",
                getMontant(),
                montantDisponible
            );
        }
        
        System.out.println("Solde suffisant");
    }
    
     public void saisirInformationsCarte() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numéro de carte (16 chiffres): ");
        this.numeroCarte = sc.nextLine().replaceAll("\\s+", "");
        
        System.out.print("Nom du titulaire: ");
        this.nomTitulaire = sc.nextLine();
        
        System.out.print("Date d'expiration (MM/YY): ");
        this.dateExpiration = sc.nextLine();
        
        System.out.print("Type de carte (Visa/MasterCard/Autre): ");
        this.typeCarte = sc.nextLine();
        
        System.out.print("Code PIN (4 chiffres): ");
        this.code = sc.nextInt();
    }
    
    
    private String genererNumeroTransaction() {
    StringBuilder numeroTransaction = new StringBuilder("TRX-");
    
    String numero = String.format("%010d", compteurTransaction);
    for (int i = 0; i < numero.length(); i++) {
        numeroTransaction.append(numero.charAt(i));
    }
    compteurTransaction++;   
    return numeroTransaction.toString();
    }
    
    public boolean validerCode(int codeEntre) {
        return this.code == codeEntre;
    }
    
    public boolean estCarteExpiree() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("MM/yy");
            Date dateExp = sdf.parse(dateExpiration);
            Date dateActuelle = new Date();
            return dateActuelle.after(dateExp);
        } catch (ParseException e) {
            System.out.println("Erreur de format de date d'expiration");
            return true;
        }
    }
    
    public boolean verifierSolde() {
        System.out.println(" Vérification du solde...");
        Random rand = new Random();
        boolean soldeSuffisant = rand.nextInt(10) > 0;
        
        if (soldeSuffisant) {
            System.out.println("Solde suffisant");
            return true;
        } else {
            System.out.println("Solde insuffisant");
            return false;
        }
    }
    
    public boolean validerCarte() {
        System.out.println("Validation de la carte en cours...");
        if (estCarteExpiree()) {
            System.out.println("Carte expirée!");
            return false;
        }
        if (numeroCarte == null || numeroCarte.length() < 13) {
            System.out.println("Numéro de carte invalide!");
            return false;
        }       
        System.out.println("Carte validée");
        return true;
    }
    
    public boolean effectuerPaiementCarte() {
        Scanner sc = new Scanner(System.in);
        if (!validerCarte()) {
            return false;
        }
        System.out.print("Entrez le code PIN: ");
        int codeEntre = sc.nextInt();       
        if (!validerCode(codeEntre)) {
            System.out.println("Code PIN incorrect!");
            return false;
        }
        System.out.println("\nConnexion à la banque...");
        System.out.println("Traitement du paiement...");
        if (!verifierSolde()) {
            return false;
        }
        setStatue(true);   
        System.out.println("\nTransaction approuvée!");
        System.out.println("Numéro d'autorisation: " + numeroAutorisation);  
        return true;
    }
    
    public void imprimerTicketCarte() {
        System.out.println("Date: " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date()));
        System.out.println("Transaction: " + numeroTransaction);
        System.out.println("Carte: " + numeroCarte);
        System.out.println("Type: " + typeCarte);
        System.out.println("Titulaire: " + nomTitulaire);
        System.out.println("Montant: " + getMontant() + " DT");
        System.out.println("Statut: " + getStatue() );
        System.out.println("Auth: " + numeroAutorisation);
        System.out.println("      PAIEMENT ACCEPTÉ - MERCI   ");
    }
    
    @Override
    public String toString() {
        return "PaiementParCarte{" +
                "idCarte=" + idCarte +
                ", numeroCarte='" + numeroCarte + '\'' +
                ", nomTitulaire='" + nomTitulaire + '\'' +
                ", typeCarte='" + typeCarte + '\'' +
                ", numeroTransaction='" + numeroTransaction + '\'' +
                ", transactionApprouvee=" + transactionApprouvee +
                ", " + super.toString() +
                '}';
    }
    
    
}
