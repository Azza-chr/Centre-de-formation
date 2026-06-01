package Controller;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class WelcomeController {
    
    @FXML
    private Button startBtn;
    
    @FXML
    private BorderPane welcomePane;
    
    @FXML
    private ImageView logoImageView;
    
    @FXML
    private VBox centerVBox;
    
    /**
     * Handle Start button click
     */
    @FXML
    private void handleStart() {
        loadLoginPage();
    }
    
    /**
     * Load login page with fade transition
     */
    private void loadLoginPage() {
        try {
            FadeTransition fadeOut = new FadeTransition(Duration.millis(800), welcomePane);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);
            
            fadeOut.setOnFinished(event -> {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/vieww/LoginView.fxml"));
                    Parent loginPage = loader.load();
                    
                    Stage stage = (Stage) startBtn.getScene().getWindow();
                    Scene newScene = new Scene(loginPage, 600, 600);
                    
                    stage.setScene(newScene);
                    
                    FadeTransition fadeIn = new FadeTransition(Duration.millis(800), loginPage);
                    fadeIn.setFromValue(0.0);
                    fadeIn.setToValue(1.0);
                    fadeIn.play();
                    
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            
            fadeOut.play();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Initialize the controller with sequential animations
     */
    @FXML
    private void initialize() {
        if (logoImageView != null && centerVBox != null) {
            // Initially set logo and center content to invisible
            logoImageView.setOpacity(0.0);
            centerVBox.setOpacity(0.0);
            
            // Fade in logo and text TOGETHER (parallel)
            FadeTransition fadeInLogo = new FadeTransition(Duration.millis(2000), logoImageView);
            fadeInLogo.setFromValue(0.0);
            fadeInLogo.setToValue(1.0);
            
            FadeTransition fadeInText = new FadeTransition(Duration.millis(2000), centerVBox);
            fadeInText.setFromValue(0.0);
            fadeInText.setToValue(1.0);
            
            // Parallel transition for fade in (both appear at the same time)
            ParallelTransition fadeInTogether = new ParallelTransition(fadeInLogo, fadeInText);
            
            // Pause to view the welcome page for 5 seconds
            PauseTransition pause = new PauseTransition(Duration.millis(5000));
            
            // Fade out logo and text TOGETHER (parallel)
            FadeTransition fadeOutLogo = new FadeTransition(Duration.millis(2000), logoImageView);
            fadeOutLogo.setFromValue(1.0);
            fadeOutLogo.setToValue(0.0);
            
            FadeTransition fadeOutText = new FadeTransition(Duration.millis(2000), centerVBox);
            fadeOutText.setFromValue(1.0);
            fadeOutText.setToValue(0.0);
            
            // Parallel transition for fade out (both disappear at the same time)
            ParallelTransition fadeOutTogether = new ParallelTransition(fadeOutLogo, fadeOutText);
            
            // When fade out completes, load login page
            fadeOutTogether.setOnFinished(event -> loadLoginPage());
            
            // Create sequence: fade in together -> pause -> fade out together
            SequentialTransition sequence = new SequentialTransition(
                fadeInTogether,
                pause, 
                fadeOutTogether
            );
            sequence.play();
        }
    }
}