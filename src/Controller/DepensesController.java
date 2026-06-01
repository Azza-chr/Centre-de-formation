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

public class DepensesController implements Initializable {

    @FXML
    private Button btnRetour;

    @FXML
    private Button btnRevenus;

    @FXML
    private Button btnDepenses;

    @FXML
    private Button btnStatistiques;

    @FXML
    private TableView<Depense> tableDepenses;

    @FXML
    private TableColumn<Depense, String> colID;

    @FXML
    private TableColumn<Depense, String> colCategorie;

    @FXML
    private TableColumn<Depense, String> colDescription;

    @FXML
    private TableColumn<Depense, String> colMontant;

    @FXML
    private TableColumn<Depense, String> colStatut;

    @FXML
    private TableColumn<Depense, Void> colActions;

    // Liste observable des dépenses
    private ObservableList<Depense> depensesList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Initialiser les colonnes
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCategorie.setCellValueFactory(new PropertyValueFactory<>("categorie"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colMontant.setCellValueFactory(new PropertyValueFactory<>("montant"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));

        // Ajouter des boutons d'action dans la colonne Actions
        addButtonsToTable();

        // Charger les données de test
        loadSampleData();

        // Afficher les données dans le tableau
        tableDepenses.setItems(depensesList);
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
                    Depense depense = getTableView().getItems().get(getIndex());
                    handleVoir(depense);
                });

                btnModifier.setOnAction(event -> {
                    Depense depense = getTableView().getItems().get(getIndex());
                    handleModifier(depense);
                });

                btnSupprimer.setOnAction(event -> {
                    Depense depense = getTableView().getItems().get(getIndex());
                    handleSupprimer(depense);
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
        depensesList.add(new Depense("D001", "Salaires", "Salaire enseignants", "15,000 DT", "Payé"));
        depensesList.add(new Depense("D002", "Fournitures", "Matériel scolaire", "2,500 DT", "En Attente"));
        depensesList.add(new Depense("D003", "Maintenance", "Réparation équipement", "3,200 DT", "Payé"));
        depensesList.add(new Depense("D004", "Électricité", "Facture mensuelle", "1,800 DT", "En Attente"));
        depensesList.add(new Depense("D005", "Transport", "Bus scolaire", "4,500 DT", "Payé"));
    }

    // -----------------------------
    //     ACTIONS DES BOUTONS
    // -----------------------------

    private void handleVoir(Depense depense) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Détails de la Dépense");
        alert.setHeaderText("Dépense #" + depense.getId());
        alert.setContentText(
            "Catégorie: " + depense.getCategorie() + "\n" +
            "Description: " + depense.getDescription() + "\n" +
            "Montant: " + depense.getMontant() + "\n" +
            "Statut: " + depense.getStatut()
        );
        alert.showAndWait();
    }

    private void handleModifier(Depense depense) {
        // Créer un dialog pour modifier
        Dialog<Depense> dialog = new Dialog<>();
        dialog.setTitle("Modifier la Dépense");
        dialog.setHeaderText("Modifier #" + depense.getId());

        ButtonType btnSave = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnSave, ButtonType.CANCEL);

        // Créer les champs
        ComboBox<String> cmbCategorie = new ComboBox<>();
        cmbCategorie.getItems().addAll("Salaires", "Fournitures", "Maintenance", "Électricité", "Transport", "Autre");
        cmbCategorie.setValue(depense.getCategorie());

        TextField txtDescription = new TextField(depense.getDescription());
        TextField txtMontant = new TextField(depense.getMontant());
        
        ComboBox<String> cmbStatut = new ComboBox<>();
        cmbStatut.getItems().addAll("Payé", "En Attente", "Annulé");
        cmbStatut.setValue(depense.getStatut());

        javafx.scene.layout.GridPane grid = new javafx.scene.layout.GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Catégorie:"), 0, 0);
        grid.add(cmbCategorie, 1, 0);
        grid.add(new Label("Description:"), 0, 1);
        grid.add(txtDescription, 1, 1);
        grid.add(new Label("Montant:"), 0, 2);
        grid.add(txtMontant, 1, 2);
        grid.add(new Label("Statut:"), 0, 3);
        grid.add(cmbStatut, 1, 3);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnSave) {
                depense.setCategorie(cmbCategorie.getValue());
                depense.setDescription(txtDescription.getText());
                depense.setMontant(txtMontant.getText());
                depense.setStatut(cmbStatut.getValue());
                return depense;
            }
            return null;
        });

        Optional<Depense> result = dialog.showAndWait();
        result.ifPresent(d -> {
            tableDepenses.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Succès", "La dépense a été modifiée avec succès!");
        });
    }

    private void handleSupprimer(Depense depense) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Supprimer la dépense");
        alert.setContentText("Êtes-vous sûr de vouloir supprimer la dépense \"" + depense.getDescription() + "\" ?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            depensesList.remove(depense);
            showAlert(Alert.AlertType.INFORMATION, "Succès", "La dépense a été supprimée avec succès!");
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
    //     CLASSE MODÈLE DEPENSE
    // -----------------------------

    public static class Depense {
        private String id;
        private String categorie;
        private String description;
        private String montant;
        private String statut;

        public Depense(String id, String categorie, String description, String montant, String statut) {
            this.id = id;
            this.categorie = categorie;
            this.description = description;
            this.montant = montant;
            this.statut = statut;
        }

        // Getters et Setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getCategorie() { return categorie; }
        public void setCategorie(String categorie) { this.categorie = categorie; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public String getMontant() { return montant; }
        public void setMontant(String montant) { this.montant = montant; }

        public String getStatut() { return statut; }
        public void setStatut(String statut) { this.statut = statut; }
    }
}