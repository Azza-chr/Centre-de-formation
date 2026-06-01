/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.RessourcesFinancieres;

/**
 *
 * @author azzao
 */
public class SoldeInsuffisantException extends Exception {
    private float montantRequis;
    private float montantDisponible;
    
    public SoldeInsuffisantException(String message, float montantRequis, float montantDisponible) {
        super(message);
        this.montantRequis = montantRequis;
        this.montantDisponible = montantDisponible;
    }
    
    public float getMontantRequis() {
        return montantRequis;
    }
    
    public void setMontantRequis(float montantRequis){
        this.montantRequis= montantRequis;
    }
    
    public float getMontantDisponible() {
        return montantDisponible;
    }
    
    public void setmontantDisponible(float montantDisponible){
        this.montantDisponible= montantDisponible;
    }
}
