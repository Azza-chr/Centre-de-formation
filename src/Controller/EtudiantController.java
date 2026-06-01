package Controller;

import Model.RessourcesHumaines.Etudiant;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class EtudiantController implements Initializable {

    @FXML
    private Button btnRetour;

    @FXML
    private Button btnGestionFormateurs;

    @FXML
    private Button btnGestionEtudiants;

    @FXML
    private TextField searchField;

    @FXML
    private Button btnAjouterEtudiant;

    @FXML
    private VBox etudiantsContainer;

    
    private List<Etudiant> etudiants = new ArrayList<>();
    private List<Etudiant> etudiantsFiltres = new ArrayList<>();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        
        loadEtudiants();

      
        initializeSearch();

        
        displayEtudiants(etudiants);

        
        setupButtonHoverEffects();
    }

    
    private void loadEtudiants() {
        etudiants.add(new Etudiant("Slimani", "Aymen", "aymen@student.tn", "15/05/2002", "Tunis", 55667788, 11223344, "1A", "L1", "Développement", 16.5f));
        etudiants.add(new Etudiant("Hamdi", "Ines", "ines@student.tn", "22/08/2001", "Ariana", 56778899, 22334455, "1B", "L1", "Design", 14.2f));
        etudiants.add(new Etudiant("Kacem", "Youssef", "youssef@student.tn", "10/12/2002", "Sfax", 52889900, 33445566, "2A", "L2", "Réseaux", 13.8f));
        etudiants.add(new Etudiant("Mejri", "Amira", "amira@student.tn", "05/03/2003", "Sousse", 54990011, 44556677, "1C", "L1", "Marketing", 15.0f));
        etudiants.add(new Etudiant("Zaouali", "Malek", "malek@student.tn", "18/07/2002", "Bizerte", 50011122, 55667788, "2B", "L2", "Gestion", 12.5f));
        etudiants.add(new Etudiant("Bouaziz", "Salma", "salma@student.tn", "30/11/2001", "Monastir", 51122233, 66778899, "3A", "L3", "Langues", 17.3f));
        
        etudiantsFiltres = new ArrayList<>(etudiants);
    }

    
    private void initializeSearch() {
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filterEtudiants(newValue.toLowerCase().trim());
        });
    }

    
    private void filterEtudiants(String searchText) {
        if (searchText.isEmpty()) {
            etudiantsFiltres = new ArrayList<>(etudiants);
        } else {
            etudiantsFiltres = etudiants.stream()
                .filter(e -> 
                    e.getNom().toLowerCase().contains(searchText) ||
                    e.getPrenom().toLowerCase().contains(searchText) ||
                    (e.getNom() + " " + e.getPrenom()).toLowerCase().contains(searchText) ||
                    String.valueOf(e.getCin()).contains(searchText) ||
                    e.getNiveau().toLowerCase().contains(searchText) ||
                    e.getFiliere().toLowerCase().contains(searchText) ||
                    e.getEmail().toLowerCase().contains(searchText) ||
                    String.valueOf(e.getTel()).contains(searchText)
                )
                .collect(Collectors.toList());
        }
        displayEtudiants(etudiantsFiltres);
    }

    
    private void displayEtudiants(List<Etudiant> etudiantsToDisplay) {
        etudiantsContainer.getChildren().clear();
        
        boolean alternate = false;
        for (Etudiant etudiant : etudiantsToDisplay) {
            HBox row = createEtudiantRow(etudiant, alternate);
            etudiantsContainer.getChildren().add(row);
            alternate = !alternate;
        }
        
        if (etudiantsToDisplay.isEmpty()) {
            Label noResult = new Label("Aucun étudiant trouvé");
            noResult.setStyle("-fx-text-fill: #95a5a6; -fx-font-size: 14px; -fx-padding: 30;");
            etudiantsContainer.getChildren().add(noResult);
        }
    }

    
    private HBox createEtudiantRow(Etudiant etudiant, boolean grayBackground) {
        HBox row = new HBox();
        row.setSpacing(0);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle(
            "-fx-background-color: " + (grayBackground ? "#f8f9fa" : "white") + "; " +
            "-fx-padding: 14 15; " +
            "-fx-border-color: #e8e8e8; " +
            "-fx-border-width: 0 0 1 0;"
        );

       
        Label lblNom = createLabel(etudiant.getPrenom() + " " + etudiant.getNom(), 100, true);
        
        Label lblCin = createLabel(String.valueOf(etudiant.getCin()), 70, false);
      
        Label lblTel = createLabel(formatTelephone(etudiant.getTel()), 80, false);
        
        Label lblEmail = createLabel(etudiant.getEmail(), 130, false);
        
        Label lblNiveau = createLabel(etudiant.getNiveau(), 50, false);
        
        Label lblFiliere = createLabel(etudiant.getFiliere(), 90, false);
        lblFiliere.setStyle(
            "-fx-text-fill: #D4AF37; " +
            "-fx-font-size: 10px; " +
            "-fx-font-weight: bold; " +
            "-fx-min-width: 90; " +
            "-fx-max-width: 90; " +
            "-fx-background-color: #FFF9E6; " +
            "-fx-padding: 4 10; " +
            "-fx-background-radius: 5; " +
            "-fx-alignment: CENTER;"
        );
        
        Label lblMoyenne = createLabel(String.format("%.2f", etudiant.getMoyenne()), 60, false);

       
        HBox actionsBox = new HBox(6);
        actionsBox.setAlignment(Pos.CENTER);

        Button btnModifier = new Button("✏️");
        btnModifier.setStyle(
            "-fx-background-color: #3498db; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 11px; " +
            "-fx-padding: 6 12; " +
            "-fx-cursor: hand; " +
            "-fx-background-radius: 5;"
        );
        btnModifier.setOnAction(e -> handleModifierEtudiant(etudiant));

        Button btnSupprimer = new Button("🗑️");
        btnSupprimer.setStyle(
            "-fx-background-color: #95a5a6; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 11px; " +
            "-fx-padding: 6 12; " +
            "-fx-cursor: hand; " +
            "-fx-background-radius: 5;"
        );
        btnSupprimer.setOnAction(e -> handleSupprimerEtudiant(etudiant));

        actionsBox.getChildren().addAll(btnModifier, btnSupprimer);

        row.getChildren().addAll(lblNom, lblCin, lblTel, lblEmail, lblNiveau, lblFiliere, lblMoyenne, actionsBox);
        return row;
    }

    
    private String formatTelephone(int tel) {
        String telStr = String.valueOf(tel);
        if (telStr.length() == 8) {
            return telStr.substring(0, 2) + " " + telStr.substring(2, 5) + " " + telStr.substring(5);
        }
        return telStr;
    }

    private Label createLabel(String text, int width, boolean bold) {
        Label label = new Label(text);
        label.setStyle(
            "-fx-text-fill: " + (bold ? "#2c3e50" : "#7f8c8d") + "; " +
            "-fx-font-size: " + (bold ? "11" : "10") + "px; " +
            (bold ? "-fx-font-weight: bold; " : "") +
            "-fx-min-width: " + width + "; " +
            "-fx-max-width: " + width + ";"
        );
        return label;
    }

    
    private void setupButtonHoverEffects() {
        btnGestionFormateurs.setOnMouseEntered(e -> {
            btnGestionFormateurs.setStyle(
                "-fx-background-color: #f8f9fa; -fx-text-fill: #34495e; " +
                "-fx-font-weight: bold; -fx-font-size: 13px; -fx-padding: 16 40; " +
                "-fx-border-width: 0 0 1 0; -fx-border-color: #e0e0e0; " +
                "-fx-background-radius: 0; -fx-cursor: hand;"
            );
        });

        btnGestionFormateurs.setOnMouseExited(e -> {
            btnGestionFormateurs.setStyle(
                "-fx-background-color: white; -fx-text-fill: #7f8c8d; " +
                "-fx-font-weight: bold; -fx-font-size: 13px; -fx-padding: 16 40; " +
                "-fx-border-width: 0 0 1 0; -fx-border-color: #e0e0e0; " +
                "-fx-background-radius: 0; -fx-cursor: hand;"
            );
        });
    }

    
    @FXML
    private void handleGestionFormateurs() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vieww/Formateur.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) btnGestionFormateurs.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("FormaNova - Gestion des Formateurs");
            stage.show();

        } catch (IOException e) {
            showError("Erreur de navigation", "Impossible de charger la page des formateurs.");
            e.printStackTrace();
        }
    }

    
    @FXML
private void handleRetourDashboard() {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vieww/Dashboard.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) btnRetour.getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("FormaNova - Tableau de Bord");
        stage.show();

    } catch (IOException e) {
        showError("Erreur de navigation", "Impossible de retourner au tableau de bord.");
        e.printStackTrace();
    }
}

    
    @FXML
    private void handleAjouterEtudiant() {
        Dialog<Etudiant> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un Étudiant");
        dialog.setHeaderText("Veuillez remplir les informations de l'étudiant");

        ButtonType btnAjouter = new ButtonType("Ajouter", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnAjouter, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField txtNom = new TextField();
        txtNom.setPromptText("Nom");
        TextField txtPrenom = new TextField();
        txtPrenom.setPromptText("Prénom");
        TextField txtCIN = new TextField();
        txtCIN.setPromptText("CIN");
        TextField txtTel = new TextField();
        txtTel.setPromptText("Téléphone");
        TextField txtEmail = new TextField();
        txtEmail.setPromptText("Email");
        TextField txtDateNaiss = new TextField();
        txtDateNaiss.setPromptText("Date de naissance (JJ/MM/AAAA)");
        TextField txtAdresse = new TextField();
        txtAdresse.setPromptText("Adresse");
        TextField txtClasse = new TextField();
        txtClasse.setPromptText("Classe (ex: 1A)");
        TextField txtNiveau = new TextField();
        txtNiveau.setPromptText("Niveau (L1, L2, L3, M1, M2)");
        TextField txtFiliere = new TextField();
        txtFiliere.setPromptText("Filière");
        TextField txtMoyenne = new TextField();
        txtMoyenne.setPromptText("Moyenne");

        grid.add(new Label("Nom:"), 0, 0);
        grid.add(txtNom, 1, 0);
        grid.add(new Label("Prénom:"), 0, 1);
        grid.add(txtPrenom, 1, 1);
        grid.add(new Label("CIN:"), 0, 2);
        grid.add(txtCIN, 1, 2);
        grid.add(new Label("Téléphone:"), 0, 3);
        grid.add(txtTel, 1, 3);
        grid.add(new Label("Email:"), 0, 4);
        grid.add(txtEmail, 1, 4);
        grid.add(new Label("Date de naissance:"), 0, 5);
        grid.add(txtDateNaiss, 1, 5);
        grid.add(new Label("Adresse:"), 0, 6);
        grid.add(txtAdresse, 1, 6);
        grid.add(new Label("Classe:"), 0, 7);
        grid.add(txtClasse, 1, 7);
        grid.add(new Label("Niveau:"), 0, 8);
        grid.add(txtNiveau, 1, 8);
        grid.add(new Label("Filière:"), 0, 9);
        grid.add(txtFiliere, 1, 9);
        grid.add(new Label("Moyenne:"), 0, 10);
        grid.add(txtMoyenne, 1, 10);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnAjouter) {
                try {
                    return new Etudiant(
                        txtNom.getText(),
                        txtPrenom.getText(),
                        txtEmail.getText(),
                        txtDateNaiss.getText(),
                        txtAdresse.getText(),
                        Integer.parseInt(txtTel.getText()),
                        Integer.parseInt(txtCIN.getText()),
                        txtClasse.getText(),
                        txtNiveau.getText(),
                        txtFiliere.getText(),
                        Float.parseFloat(txtMoyenne.getText())
                    );
                } catch (NumberFormatException e) {
                    showError("Erreur", "Veuillez entrer des valeurs valides pour CIN, Téléphone et Moyenne.");
                    return null;
                }
            }
            return null;
        });

        Optional<Etudiant> result = dialog.showAndWait();
        result.ifPresent(etudiant -> {
            etudiants.add(etudiant);
            filterEtudiants(searchField.getText().toLowerCase().trim());
            showSuccess("Succès", "Étudiant ajouté avec succès !");
        });
    }

    
    private void handleModifierEtudiant(Etudiant etudiant) {
        Dialog<Etudiant> dialog = new Dialog<>();
        dialog.setTitle("Modifier un Étudiant");
        dialog.setHeaderText("Modifiez les informations de l'étudiant");

        ButtonType btnModifier = new ButtonType("Modifier", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnModifier, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField txtNom = new TextField();
        txtNom.setText(etudiant.getNom());
        TextField txtPrenom = new TextField();
        txtPrenom.setText(etudiant.getPrenom());
        TextField txtCIN = new TextField();
        txtCIN.setText(String.valueOf(etudiant.getCin()));
        txtCIN.setDisable(true);
        TextField txtTel = new TextField();
        txtTel.setText(String.valueOf(etudiant.getTel()));
        TextField txtEmail = new TextField();
        txtEmail.setText(etudiant.getEmail());
        TextField txtDateNaiss = new TextField();
        txtDateNaiss.setText(etudiant.getDateNaiss());
        TextField txtAdresse = new TextField();
        txtAdresse.setText(etudiant.getAdresse());
        TextField txtClasse = new TextField();
        txtClasse.setText(etudiant.getClasse());
        TextField txtNiveau = new TextField();
        txtNiveau.setText(etudiant.getNiveau());
        TextField txtFiliere = new TextField();
        txtFiliere.setText(etudiant.getFiliere());
        TextField txtMoyenne = new TextField();
        txtMoyenne.setText(String.valueOf(etudiant.getMoyenne()));

        grid.add(new Label("Nom:"), 0, 0);
        grid.add(txtNom, 1, 0);
        grid.add(new Label("Prénom:"), 0, 1);
        grid.add(txtPrenom, 1, 1);
        grid.add(new Label("CIN:"), 0, 2);
        grid.add(txtCIN, 1, 2);
        grid.add(new Label("Téléphone:"), 0, 3);
        grid.add(txtTel, 1, 3);
        grid.add(new Label("Email:"), 0, 4);
        grid.add(txtEmail, 1, 4);
        grid.add(new Label("Date de naissance:"), 0, 5);
        grid.add(txtDateNaiss, 1, 5);
        grid.add(new Label("Adresse:"), 0, 6);
        grid.add(txtAdresse, 1, 6);
        grid.add(new Label("Classe:"), 0, 7);
        grid.add(txtClasse, 1, 7);
        grid.add(new Label("Niveau:"), 0, 8);
        grid.add(txtNiveau, 1, 8);
        grid.add(new Label("Filière:"), 0, 9);
        grid.add(txtFiliere, 1, 9);
        grid.add(new Label("Moyenne:"), 0, 10);
        grid.add(txtMoyenne, 1, 10);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnModifier) {
                try {
                    etudiant.setNom(txtNom.getText());
                    etudiant.setPrenom(txtPrenom.getText());
                    etudiant.setTel(Integer.parseInt(txtTel.getText()));
                    etudiant.setEmail(txtEmail.getText());
                    etudiant.setDateNaiss(txtDateNaiss.getText());
                    etudiant.setAdresse(txtAdresse.getText());
                    etudiant.setClasse(txtClasse.getText());
                    etudiant.setNiveau(txtNiveau.getText());
                    etudiant.setFiliere(txtFiliere.getText());
                    etudiant.setMoyenne(Float.parseFloat(txtMoyenne.getText()));
                    return etudiant;
                } catch (NumberFormatException e) {
                    showError("Erreur", "Veuillez entrer des valeurs valides pour Téléphone et Moyenne.");
                    return null;
                }
            }
            return null;
        });

        Optional<Etudiant> result = dialog.showAndWait();
        result.ifPresent(e -> {
            filterEtudiants(searchField.getText().toLowerCase().trim());
            showSuccess("Succès", "Étudiant modifié avec succès !");
        });
    }

    
    private void handleSupprimerEtudiant(Etudiant etudiant) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Supprimer l'étudiant");
        alert.setContentText("Êtes-vous sûr de vouloir supprimer " + etudiant.getPrenom() + " " + etudiant.getNom() + " ?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            etudiants.remove(etudiant);
            filterEtudiants(searchField.getText().toLowerCase().trim());
            showSuccess("Succès", "Étudiant supprimé avec succès !");
        }
    }

   
    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    
    private void showSuccess(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText("✓ Succès");
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Getter for etudiants list
    public List<Etudiant> getEtudiants() {
        return etudiants;
    }

    // Method to refresh the display
    public void refreshEtudiantsList() {
        filterEtudiants(searchField.getText().toLowerCase().trim());
    }
}