package Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class DashboardController {
    
    @FXML
    private Button btnTableauDeBord;
    
    @FXML
    private Button btnRessourcesHumaines;
    
    @FXML
    private Button btnRessourcesFinancieres;
    
    @FXML
    private Button btnRessourcesPedagogiques;
    
    @FXML
    private Button btnEmploiTemps;
    
    // Style for active button (highlighted like Tableau de Bord)
    private static final String ACTIVE_BUTTON_STYLE = 
        "-fx-background-color: linear-gradient(to right, #D4AF37, #f59e0b); " +
        "-fx-text-fill: #0D1B3D; " +
        "-fx-font-size: 12px; " +
        "-fx-font-weight: bold; " +
        "-fx-padding: 13; " +
        "-fx-background-radius: 8; " +
        "-fx-alignment: CENTER_LEFT; " +
        "-fx-effect: dropshadow(gaussian, rgba(212,175,55,0.4), 8, 0, 0, 2);";
    
    // Style for inactive button
    private static final String INACTIVE_BUTTON_STYLE = 
        "-fx-background-color: rgba(255, 255, 255, 0.05); " +
        "-fx-text-fill: rgba(255, 255, 255, 0.85); " +
        "-fx-font-size: 11px; " +
        "-fx-font-weight: bold; " +
        "-fx-padding: 13; " +
        "-fx-background-radius: 8; " +
        "-fx-alignment: CENTER_LEFT;";
    
    /**
     * Reset all buttons to inactive style
     */
    private void resetButtonStyles() {
        btnRessourcesHumaines.setStyle(INACTIVE_BUTTON_STYLE);
        btnRessourcesFinancieres.setStyle(INACTIVE_BUTTON_STYLE);
        btnRessourcesPedagogiques.setStyle(INACTIVE_BUTTON_STYLE);
        btnEmploiTemps.setStyle(INACTIVE_BUTTON_STYLE);
    }
    
    /**
     * Handle click on Ressources Humaines button
     */
    @FXML
    private void handleRessourcesHumaines() {
        resetButtonStyles();
        btnRessourcesHumaines.setStyle(ACTIVE_BUTTON_STYLE);
        loadNewScene("/vieww/Etudiant.fxml", "Ressources Humaines");
    }
    
    /**
     * Handle click on Ressources Financières button
     */
    @FXML
    private void handleRessourcesFinancieres() {
        resetButtonStyles();
        btnRessourcesFinancieres.setStyle(ACTIVE_BUTTON_STYLE);
        loadNewScene("/vieww/Revenues.fxml", "Ressources Financières");
    }
    
    /**
     * Handle click on Ressources Pédagogiques button
     */
    @FXML
    private void handleRessourcesPedagogiques() {
        resetButtonStyles();
        btnRessourcesPedagogiques.setStyle(ACTIVE_BUTTON_STYLE);
        loadNewScene("/vieww/GestionRessourcesPedagogique.fxml", "Ressources Pédagogiques");
    }
    
    /**
     * Handle click on Emploi du Temps button
     */
    @FXML
    private void handleEmploiTemps() {
        resetButtonStyles();
        btnEmploiTemps.setStyle(ACTIVE_BUTTON_STYLE);
        loadNewScene("/vieww/GestionEmploisTemps.fxml", "Planning - Emploi du Temps");
    }
    
    /**
     * Load new FXML and replace the entire scene (removes sidebar)
     * @param fxmlPath Path to the FXML file
     * @param title Title for the window
     */
    private void loadNewScene(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent content = loader.load();
            Stage stage = (Stage) btnRessourcesHumaines.getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(new Scene(content, 600, 600));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error loading FXML: " + fxmlPath);
        }
    }
    
    /**
     * Handle logout button click - Go back to login
     */
    @FXML
    private void handleDeconnexion() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vieww/LoginView.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) btnRessourcesHumaines.getScene().getWindow();
            stage.setTitle("FormaNova - Login");
            stage.setScene(new Scene(root, 600, 600));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Initialize the controller
     */
    @FXML
    private void initialize() {
        // Initialize with Tableau de Bord as active (it's already styled in FXML)
    }

    void setUserName(String trim) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}