package Controller;

import Model.RessourcesHumaines.Formateur;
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
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class FormateurController implements Initializable {

    @FXML
    private Button btnRetour;

    @FXML
    private Button btnGestionFormateurs;

    @FXML
    private Button btnGestionEtudiants;

    @FXML
    private TextField searchField;

    @FXML
    private Button btnAjouterFormateur;

    @FXML
    private VBox formateursContainer;

   
    private List<Formateur> formateurs = new ArrayList<>();
    private List<Formateur> formateursFiltres = new ArrayList<>();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        
        loadFormateurs();

        initializeSearch();

     
        displayFormateurs(formateurs);

        
        setupButtonHoverEffects();
    }

    
    private void loadFormateurs() {
        formateurs.add(new Formateur("Salem", "Ahmed", "ahmed@forma.tn", "15/03/1985", "Tunis", 55123456, 12345678, "Dév Web", "5 ans", 2500.0));
        formateurs.add(new Formateur("Trabelsi", "Fatma", "fatma@forma.tn", "22/07/1990", "Ariana", 58234567, 23456789, "Design", "3 ans", 2200.0));
        formateurs.add(new Formateur("Salah", "Mohamed", "mohamed@forma.tn", "10/11/1982", "Sfax", 52345678, 34567890, "Réseaux", "8 ans", 3000.0));
        formateurs.add(new Formateur("Ben Ali", "Sonia", "sonia@forma.tn", "05/05/1988", "Sousse", 54567890, 45678901, "Marketing", "4 ans", 2400.0));
        formateurs.add(new Formateur("Mansour", "Karim", "karim@forma.tn", "18/09/1986", "Bizerte", 50678901, 56789012, "Gestion", "6 ans", 2700.0));
        formateurs.add(new Formateur("Gharbi", "Leila", "leila@forma.tn", "30/12/1992", "Monastir", 51789012, 67890123, "Langues", "2 ans", 2000.0));
        
        formateursFiltres = new ArrayList<>(formateurs);
    }

    
    private void initializeSearch() {
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filterFormateurs(newValue.toLowerCase().trim());
        });
    }

  
    private void filterFormateurs(String searchText) {
        if (searchText.isEmpty()) {
            formateursFiltres = new ArrayList<>(formateurs);
        } else {
            formateursFiltres = formateurs.stream()
                .filter(f -> 
                    f.getNom().toLowerCase().contains(searchText) ||
                    f.getPrenom().toLowerCase().contains(searchText) ||
                    (f.getNom() + " " + f.getPrenom()).toLowerCase().contains(searchText) ||
                    String.valueOf(f.getCin()).contains(searchText) ||
                    f.getSpecialite().toLowerCase().contains(searchText) ||
                    f.getEmail().toLowerCase().contains(searchText) ||
                    String.valueOf(f.getTel()).contains(searchText)
                )
                .collect(Collectors.toList());
        }
        displayFormateurs(formateursFiltres);
    }

    private void displayFormateurs(List<Formateur> formateursToDisplay) {
        formateursContainer.getChildren().clear();
        
        boolean alternate = false;
        for (Formateur formateur : formateursToDisplay) {
            HBox row = createFormateurRow(formateur, alternate);
            formateursContainer.getChildren().add(row);
            alternate = !alternate;
        }
        
        if (formateursToDisplay.isEmpty()) {
            Label noResult = new Label("Aucun formateur trouvé");
            noResult.setStyle("-fx-text-fill: #95a5a6; -fx-font-size: 14px; -fx-padding: 30;");
            formateursContainer.getChildren().add(noResult);
        }
    }

    
    private HBox createFormateurRow(Formateur formateur, boolean grayBackground) {
        HBox row = new HBox();
        row.setSpacing(0);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle(
            "-fx-background-color: " + (grayBackground ? "#f8f9fa" : "white") + "; " +
            "-fx-padding: 14 15; " +
            "-fx-border-color: #e8e8e8; " +
            "-fx-border-width: 0 0 1 0;"
        );

        
        Label lblNom = createLabel(formateur.getPrenom() + " " + formateur.getNom(), 100, true);
        
        Label lblCin = createLabel(String.valueOf(formateur.getCin()), 70, false);
     
        Label lblTel = createLabel(formatTelephone(formateur.getTel()), 80, false);
        
        Label lblEmail = createLabel(formateur.getEmail(), 130, false);
        Label lblSpec = createLabel(formateur.getSpecialite(), 90, false);
        lblSpec.setStyle(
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
        btnModifier.setOnAction(e -> handleModifierFormateur(formateur));

        Button btnSupprimer = new Button("🗑️");
        btnSupprimer.setStyle(
            "-fx-background-color: #95a5a6; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 11px; " +
            "-fx-padding: 6 12; " +
            "-fx-cursor: hand; " +
            "-fx-background-radius: 5;"
        );
        btnSupprimer.setOnAction(e -> handleSupprimerFormateur(formateur));

        actionsBox.getChildren().addAll(btnModifier, btnSupprimer);

        row.getChildren().addAll(lblNom, lblCin, lblTel, lblEmail, lblSpec, actionsBox);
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
        btnGestionEtudiants.setOnMouseEntered(e -> {
            btnGestionEtudiants.setStyle(
                "-fx-background-color: #f8f9fa; -fx-text-fill: #34495e; " +
                "-fx-font-weight: bold; -fx-font-size: 13px; -fx-padding: 16 40; " +
                "-fx-border-width: 0 0 1 0; -fx-border-color: #e0e0e0; " +
                "-fx-background-radius: 0; -fx-cursor: hand;"
            );
        });

        btnGestionEtudiants.setOnMouseExited(e -> {
            btnGestionEtudiants.setStyle(
                "-fx-background-color: white; -fx-text-fill: #7f8c8d; " +
                "-fx-font-weight: bold; -fx-font-size: 13px; -fx-padding: 16 40; " +
                "-fx-border-width: 0 0 1 0; -fx-border-color: #e0e0e0; " +
                "-fx-background-radius: 0; -fx-cursor: hand;"
            );
        });
    }

    
    @FXML
    private void handleGestionEtudiants() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vieww/Etudiant.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) btnGestionEtudiants.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("FormaNova - Gestion des Étudiants");
            stage.show();

        } catch (IOException e) {
            showError("Erreur de navigation", "Impossible de charger la page des étudiants.");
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
    private void handleAjouterFormateur() {
        Dialog<Formateur> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un Formateur");
        dialog.setHeaderText("Veuillez remplir les informations du formateur");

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
        TextField txtSpecialite = new TextField();
        txtSpecialite.setPromptText("Spécialité");
        TextField txtExperience = new TextField();
        txtExperience.setPromptText("Expérience");
        TextField txtSalaire = new TextField();
        txtSalaire.setPromptText("Salaire");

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
        grid.add(new Label("Spécialité:"), 0, 7);
        grid.add(txtSpecialite, 1, 7);
        grid.add(new Label("Expérience:"), 0, 8);
        grid.add(txtExperience, 1, 8);
        grid.add(new Label("Salaire:"), 0, 9);
        grid.add(txtSalaire, 1, 9);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnAjouter) {
                try {
                    return new Formateur(
                        txtNom.getText(),
                        txtPrenom.getText(),
                        txtEmail.getText(),
                        txtDateNaiss.getText(),
                        txtAdresse.getText(),
                        Integer.parseInt(txtTel.getText()),
                        Integer.parseInt(txtCIN.getText()),
                        txtSpecialite.getText(),
                        txtExperience.getText(),
                        Double.parseDouble(txtSalaire.getText())
                    );
                } catch (NumberFormatException e) {
                    showError("Erreur", "Veuillez entrer des valeurs numériques valides pour CIN, Téléphone et Salaire.");
                    return null;
                }
            }
            return null;
        });

        Optional<Formateur> result = dialog.showAndWait();
        result.ifPresent(formateur -> {
            formateurs.add(formateur);
            filterFormateurs(searchField.getText().toLowerCase().trim());
            showSuccess("Succès", "Formateur ajouté avec succès !");
        });
    }

    private void handleModifierFormateur(Formateur formateur) {
        Dialog<Formateur> dialog = new Dialog<>();
        dialog.setTitle("Modifier le Formateur");
        dialog.setHeaderText("Modification de " + formateur.getPrenom() + " " + formateur.getNom());

        ButtonType btnModifier = new ButtonType("Modifier", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnModifier, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField txtNom = new TextField(formateur.getNom());
        TextField txtPrenom = new TextField(formateur.getPrenom());
        TextField txtCIN = new TextField(String.valueOf(formateur.getCin()));
        txtCIN.setEditable(false);
        TextField txtTel = new TextField(String.valueOf(formateur.getTel()));
        TextField txtEmail = new TextField(formateur.getEmail());
        TextField txtDateNaiss = new TextField(formateur.getDateNaiss());
        TextField txtAdresse = new TextField(formateur.getAdresse());
        TextField txtSpecialite = new TextField(formateur.getSpecialite());
        TextField txtExperience = new TextField(formateur.getExp());
        TextField txtSalaire = new TextField(String.valueOf(formateur.getSalaire()));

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
        grid.add(new Label("Spécialité:"), 0, 7);
        grid.add(txtSpecialite, 1, 7);
        grid.add(new Label("Expérience:"), 0, 8);
        grid.add(txtExperience, 1, 8);
        grid.add(new Label("Salaire:"), 0, 9);
        grid.add(txtSalaire, 1, 9);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnModifier) {
                try {
                    formateur.setNom(txtNom.getText());
                    formateur.setPrenom(txtPrenom.getText());
                    formateur.setTel(Integer.parseInt(txtTel.getText()));
                    formateur.setEmail(txtEmail.getText());
                    formateur.setDateNaiss(txtDateNaiss.getText());
                    formateur.setAdresse(txtAdresse.getText());
                    formateur.setSpecialite(txtSpecialite.getText());
                    formateur.setExp(txtExperience.getText());
                    formateur.SetSalaire(Double.parseDouble(txtSalaire.getText()));
                    return formateur;
                } catch (NumberFormatException e) {
                    showError("Erreur", "Veuillez entrer des valeurs numériques valides.");
                    return null;
                }
            }
            return null;
        });

        Optional<Formateur> result = dialog.showAndWait();
        result.ifPresent(f -> {
            filterFormateurs(searchField.getText().toLowerCase().trim());
            showSuccess("Succès", "Formateur modifié avec succès !");
        });
    }

    
    private void handleSupprimerFormateur(Formateur formateur) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Supprimer le formateur");
        alert.setContentText("Êtes-vous sûr de vouloir supprimer " + formateur.getPrenom() + " " + formateur.getNom() + " ?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            formateurs.remove(formateur);
            filterFormateurs(searchField.getText().toLowerCase().trim());
            showSuccess("Succès", "Formateur supprimé avec succès !");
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
}