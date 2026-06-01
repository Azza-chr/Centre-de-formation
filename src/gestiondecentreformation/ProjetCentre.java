package gestiondecentreformation;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.File;

public class ProjetCentre extends Application {
   
    @Override
    public void start(Stage primaryStage) {
        try {
          
            File fxmlFile = new File("src/vieww/Welcome.fxml");
           
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(fxmlFile.toURI().toURL());
            Parent root = loader.load();
           
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setTitle("Centre de Formation - Accueil");
            primaryStage.show();
           
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("❌ Erreur : " + e.getMessage());
        }
    }
   
    public static void main(String[] args) {
        launch(args);
    }
}