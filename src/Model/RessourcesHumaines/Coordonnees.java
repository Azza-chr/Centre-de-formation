package model.ressourceshumaines;

public record Coordonnees(String email,int telephone,String adresse,String ville,int codePostal){
    
    public String afficherComplet() {
        return String.format("%s, %s %d\nTél: %d\nEmail: %s", 
                             adresse, ville, codePostal, telephone, email);
    }
}