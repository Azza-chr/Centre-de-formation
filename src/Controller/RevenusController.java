package Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class RevenusController implements Initializable {

    @FXML
    private Button btnRetour;

    @FXML
    private Button btnRevenus;

    @FXML
    private Button btnDepenses;

    @FXML
    private Button btnStatistiques;

    @FXML
    private TableView<Revenu> tableRevenus;

    @FXML
    private TableColumn<Revenu, String> colID;

    @FXML
    private TableColumn<Revenu, String> colEtudiant;

    @FXML
    private TableColumn<Revenu, String> colMontant;

    @FXML
    private TableColumn<Revenu, String> colStatut;

    @FXML
    private TableColumn<Revenu, Void> colActions;

    // Liste observable des revenus
    private ObservableList<Revenu> revenusList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Initialiser les colonnes
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colEtudiant.setCellValueFactory(new PropertyValueFactory<>("etudiant"));
        colMontant.setCellValueFactory(new PropertyValueFactory<>("montant"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));

        // Ajouter des boutons d'action dans la colonne Actions
        addButtonsToTable();

        // Charger les données de test
        loadSampleData();

        // Afficher les données dans le tableau
        tableRevenus.setItems(revenusList);
    }

    // Ajouter les boutons Voir, Modifier, Supprimer
    private void addButtonsToTable() {
        colActions.setCellFactory(param -> new TableCell<>() {
            private final Button btnVoir = new Button("Voir");
            private final Button btnModifier = new Button("Modifier");
            private final Button btnSupprimer = new Button("Supprimer");
            private final HBox hbox = new HBox(6, btnVoir, btnModifier, btnSupprimer);

            {
                hbox.setAlignment(Pos.CENTER);

                // Style des boutons
                btnVoir.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                                "-fx-font-size: 9px; -fx-padding: 5 8; -fx-cursor: hand;");
                btnModifier.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white; " +
                                    "-fx-font-size: 8px; -fx-padding: 4 6; -fx-cursor: hand;");
                btnSupprimer.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; " +
                                     "-fx-font-size: 9px; -fx-padding: 5 8; -fx-cursor: hand;");

                // Actions des boutons
                btnVoir.setOnAction(event -> {
                    Revenu revenu = getTableView().getItems().get(getIndex());
                    handleVoir(revenu);
                });

                btnModifier.setOnAction(event -> {
                    Revenu revenu = getTableView().getItems().get(getIndex());
                    handleModifier(revenu);
                });

                btnSupprimer.setOnAction(event -> {
                    Revenu revenu = getTableView().getItems().get(getIndex());
                    handleSupprimer(revenu);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : hbox);
            }
        });
    }

    // Charger des données de test
    private void loadSampleData() {
        revenusList.add(new Revenu("00123", "Ahmed Ben Ali", "2,500 DT", "Validé"));
        revenusList.add(new Revenu("00124", "Fatma Trabelsi", "1,800 DT", "Validé"));
        revenusList.add(new Revenu("00125", "Mohamed Saidi", "3,200 DT", "En Attente"));
        revenusList.add(new Revenu("00126", "Leila Mansour", "2,100 DT", "Validé"));
    }

    // -----------------------------
    //     ACTIONS DES BOUTONS
    // -----------------------------

    private void handleVoir(Revenu revenu) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Détails du Revenu");
        alert.setHeaderText("Revenu #" + revenu.getId());
        alert.setContentText(
            "Étudiant: " + revenu.getEtudiant() + "\n" +
            "Montant: " + revenu.getMontant() + "\n" +
            "Statut: " + revenu.getStatut()
        );
        alert.showAndWait();
    }

    private void handleModifier(Revenu revenu) {
        // Créer un dialog pour modifier
        Dialog<Revenu> dialog = new Dialog<>();
        dialog.setTitle("Modifier le Revenu");
        dialog.setHeaderText("Modifier #" + revenu.getId());

        ButtonType btnSave = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnSave, ButtonType.CANCEL);

        // Créer les champs
        TextField txtEtudiant = new TextField(revenu.getEtudiant());
        TextField txtMontant = new TextField(revenu.getMontant());
        ComboBox<String> cmbStatut = new ComboBox<>();
        cmbStatut.getItems().addAll("Validé", "En Attente", "Refusé");
        cmbStatut.setValue(revenu.getStatut());

        javafx.scene.layout.GridPane grid = new javafx.scene.layout.GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Étudiant:"), 0, 0);
        grid.add(txtEtudiant, 1, 0);
        grid.add(new Label("Montant:"), 0, 1);
        grid.add(txtMontant, 1, 1);
        grid.add(new Label("Statut:"), 0, 2);
        grid.add(cmbStatut, 1, 2);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnSave) {
                revenu.setEtudiant(txtEtudiant.getText());
                revenu.setMontant(txtMontant.getText());
                revenu.setStatut(cmbStatut.getValue());
                return revenu;
            }
            return null;
        });

        Optional<Revenu> result = dialog.showAndWait();
        result.ifPresent(r -> {
            tableRevenus.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Succès", "Le revenu a été modifié avec succès!");
        });
    }

    private void handleSupprimer(Revenu revenu) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Supprimer le revenu");
        alert.setContentText("Êtes-vous sûr de vouloir supprimer le revenu de " + revenu.getEtudiant() + " ?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            revenusList.remove(revenu);
            showAlert(Alert.AlertType.INFORMATION, "Succès", "Le revenu a été supprimé avec succès!");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

    // -----------------------------
    //     NAVIGATION ENTRE PAGES
    // -----------------------------

    @FXML
    private void handleRetour(ActionEvent event) {
        loadPage(event, "/vieww/Dashboard.fxml");
    }

    @FXML
    private void handleRevenusTab(ActionEvent event) {
        String path = "/vieww/Revenus.fxml";
        if (getClass().getResource(path) == null) {
            path = "/vieww/Revenues.fxml";
        }
        loadPage(event, path);
    }

    @FXML
    private void handleDepensesTab(ActionEvent event) {
        loadPage(event, "/vieww/Depenses.fxml");
    }

    @FXML
    private void handleStatistiquesTab(ActionEvent event) {
        loadPage(event, "/vieww/Statistiques.fxml");
    }

    private void loadPage(ActionEvent event, String fxmlPath) {
        try {
            if (getClass().getResource(fxmlPath) == null) {
                System.out.println("⚠️ ERREUR: Fichier introuvable: " + fxmlPath);
                return;
            }

            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            System.out.println("⚠️ Erreur chargement FXML : " + fxmlPath);
            e.printStackTrace();
        }
    }

    // -----------------------------
    //     CLASSE MODÈLE REVENU
    // -----------------------------

    public static class Revenu {
        private String id;
        private String etudiant;
        private String montant;
        private String statut;

        public Revenu(String id, String etudiant, String montant, String statut) {
            this.id = id;
            this.etudiant = etudiant;
            this.montant = montant;
            this.statut = statut;
        }

        // Getters et Setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getEtudiant() { return etudiant; }
        public void setEtudiant(String etudiant) { this.etudiant = etudiant; }

        public String getMontant() { return montant; }
        public void setMontant(String montant) { this.montant = montant; }

        public String getStatut() { return statut; }
        public void setStatut(String statut) { this.statut = statut; }
    }
}