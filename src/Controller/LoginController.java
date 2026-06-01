package Controller;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.layout.BorderPane;

public class LoginController implements Initializable {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private CheckBox rememberMeCheckbox;

    @FXML
    private Hyperlink forgotPasswordLink;

    @FXML
    private Label errorLabel;

    @FXML
    private Button loginBtn;
    
    @FXML
    private BorderPane loginPane;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        
        errorLabel.setVisible(false);
    }

    @FXML
    private void handleLogin(ActionEvent event) {
  
        errorLabel.setVisible(false);
 
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        
     
        if (username.isEmpty()) {
            showError("Veuillez entrer votre nom et prénom");
            return;
        }
        
        if (password.isEmpty()) {
            showError("Veuillez entrer votre mot de passe");
            return;
        }
        
  
        if (authenticateUser(username, password)) {
           
            navigateToMainPage();
        } else {

            showError("Nom d'utilisateur ou mot de passe incorrect");
        }
    }

    @FXML
    private void handleForgotPassword(ActionEvent event) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Mot de passe oublié");
        alert.setHeaderText(null);
        alert.setContentText("Veuillez contacter l'administrateur pour réinitialiser votre mot de passe.");
        alert.showAndWait();
    }

    private boolean authenticateUser(String username, String password) {
      
        return username.equalsIgnoreCase("admin") && password.equals("admin123");
    }

    private void navigateToMainPage() {
        try {
            System.out.println("Tentative de chargement du Dashboard...");
           
            String[] possiblePaths = {
                "/View/Dashboard.fxml",
                "View/Dashboard.fxml",
                "/vieww/Dashboard.fxml",
                "view/Dashboard.fxml",
                "../View/Dashboard.fxml",
                "Dashboard.fxml"
            };
            
            FXMLLoader loader = null;
            URL fxmlLocation = null;
            
            for (String path : possiblePaths) {
                fxmlLocation = getClass().getResource(path);
                System.out.println("Essai du chemin: " + path + " -> " + (fxmlLocation != null ? "Trouvé!" : "Non trouvé"));
                if (fxmlLocation != null) {
                    loader = new FXMLLoader(fxmlLocation);
                    break;
                }
            }
            
            if (fxmlLocation == null) {
                showError("Dashboard.fxml introuvable. Vérifiez que le fichier existe dans le dossier View/");
                System.err.println("ERREUR: Aucun chemin n'a fonctionné pour Dashboard.fxml");
                System.err.println("Chemin de la classe: " + getClass().getResource("").getPath());
                return;
            }
            
            Parent mainView = loader.load();
            System.out.println("Dashboard chargé avec succès!");
            
            
            try {
                DashboardController dashboardController = loader.getController();
                if (dashboardController != null) {
                    dashboardController.setUserName(usernameField.getText().trim());
                }
            } catch (Exception e) {
                System.err.println("Erreur lors de la configuration du controller: " + e.getMessage());
            }
            
            // Fade out animation for login page
            FadeTransition fadeOut = new FadeTransition(Duration.millis(800), loginPane != null ? loginPane : loginBtn.getScene().getRoot());
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);
            
            fadeOut.setOnFinished(event -> {
                Stage stage = (Stage) loginBtn.getScene().getWindow();
                Scene scene = new Scene(mainView, 600, 600);
                
                stage.setScene(scene);
                stage.setTitle("FormaNova - Tableau de bord");
                stage.centerOnScreen();
                
                // Fade in animation for dashboard page
                FadeTransition fadeIn = new FadeTransition(Duration.millis(800), mainView);
                fadeIn.setFromValue(0.0);
                fadeIn.setToValue(1.0);
                fadeIn.play();
            });
            
            fadeOut.play();
            
        } catch (IOException e) {
            e.printStackTrace();
            showError("Erreur: " + e.getMessage());
            System.err.println("Erreur détaillée: " + e.toString());
        } catch (Exception e) {
            e.printStackTrace();
            showError("Erreur inattendue: " + e.getMessage());
        }
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
    }
}