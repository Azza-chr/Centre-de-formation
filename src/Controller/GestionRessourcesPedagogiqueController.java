package Controller;

import Model.RessourcesPedagogique.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.*;

public class GestionRessourcesPedagogiqueController {

    @FXML private TabPane tabPane;
    @FXML private TableView<Formation> tableFormations;
    @FXML private TableColumn<Formation, String> colFormationId;
    @FXML private TableColumn<Formation, String> colFormationTitre;
    @FXML private TableColumn<Formation, String> colFormationType;
    @FXML private TableColumn<Formation, Integer> colFormationDuree;
    @FXML private TableColumn<Formation, Integer> colFormationNbCours;
    @FXML private TableColumn<Formation, Void> colFormationActions;
    
    @FXML private Button btnAjouterFormation;
    
    @FXML private TableView<Cours> tableCours;
    @FXML private TableColumn<Cours, String> colCoursId;
    @FXML private TableColumn<Cours, String> colCoursTitre;
    @FXML private TableColumn<Cours, Integer> colCoursDuree;
    @FXML private TableColumn<Cours, String> colCoursFormateur;
    @FXML private TableColumn<Cours, Void> colCoursActions;
    
    @FXML private Button btnAjouterCours;
    
    @FXML private TextField txtRechercheFormation;
    @FXML private TextField txtRechercheCours;
    @FXML private ComboBox<String> cbFiltreType;
    @FXML private Label lblTotalFormations;
    @FXML private Label lblTotalCours;
    @FXML private Label lblFormationsEnLigne;
    @FXML private Label lblFormationsPresentiel;
    @FXML private Button btnRetourDashboard;

    private ObservableList<Formation> formationsOriginales;
    private ObservableList<Cours> coursOriginaux;

    @FXML
    public void initialize() {
        System.out.println("=== INITIALISATION CONTROLLER ===");
        formationsOriginales = FXCollections.observableArrayList();
        coursOriginaux = FXCollections.observableArrayList();
        configurerTableFormations();
        configurerTableCours();
        configurerFiltres();
        chargerDonneesTest();
        mettreAJourStatistiques();
        System.out.println("✅ Initialisé : " + formationsOriginales.size() + " formations");
    }

    private void configurerTableFormations() {
        colFormationId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFormationTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        colFormationType.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getType()));
        colFormationDuree.setCellValueFactory(new PropertyValueFactory<>("duree"));
        colFormationNbCours.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getCours().size()).asObject());
        
        // Ajouter la colonne d'actions
        colFormationActions.setCellFactory(col -> new TableCell<Formation, Void>() {
            private final Button btnModifier = new Button("✏️");
            private final Button btnSupprimer = new Button("🗑️");
            private final HBox hbox = new HBox(5, btnModifier, btnSupprimer);

            {
                btnModifier.setStyle("-fx-background-color: #0D1B3D; -fx-text-fill: #D4AF37; " +
                        "-fx-cursor: hand; -fx-padding: 5 10; -fx-background-radius: 3;");
                btnSupprimer.setStyle("-fx-background-color: #D4AF37; -fx-text-fill: #0D1B3D; " +
                        "-fx-cursor: hand; -fx-padding: 5 10; -fx-background-radius: 3;");
                
                hbox.setAlignment(Pos.CENTER);

                btnModifier.setOnAction(event -> {
                    Formation formation = getTableView().getItems().get(getIndex());
                    handleModifierFormation(formation);
                });

                btnSupprimer.setOnAction(event -> {
                    Formation formation = getTableView().getItems().get(getIndex());
                    handleSupprimerFormation(formation);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : hbox);
            }
        });
        
        tableFormations.setItems(formationsOriginales);
        tableFormations.setPlaceholder(new Label("Aucune formation disponible"));
    }

    private void configurerTableCours() {
        colCoursId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCoursTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        colCoursDuree.setCellValueFactory(new PropertyValueFactory<>("duree"));
        colCoursFormateur.setCellValueFactory(new PropertyValueFactory<>("formateurId"));
        
        // Ajouter la colonne d'actions
        colCoursActions.setCellFactory(col -> new TableCell<Cours, Void>() {
            private final Button btnModifier = new Button("✏️");
            private final Button btnSupprimer = new Button("🗑️");
            private final HBox hbox = new HBox(5, btnModifier, btnSupprimer);

            {
                btnModifier.setStyle("-fx-background-color: #0D1B3D; -fx-text-fill: #D4AF37; " +
                        "-fx-cursor: hand; -fx-padding: 5 10; -fx-background-radius: 3;");
                btnSupprimer.setStyle("-fx-background-color: #D4AF37; -fx-text-fill: #0D1B3D; " +
                        "-fx-cursor: hand; -fx-padding: 5 10; -fx-background-radius: 3;");
                
                hbox.setAlignment(Pos.CENTER);

                btnModifier.setOnAction(event -> {
                    Cours cours = getTableView().getItems().get(getIndex());
                    handleModifierCours(cours);
                });

                btnSupprimer.setOnAction(event -> {
                    Cours cours = getTableView().getItems().get(getIndex());
                    handleSupprimerCours(cours);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : hbox);
            }
        });
        
        tableCours.setItems(coursOriginaux);
        tableCours.setPlaceholder(new Label("Aucun cours disponible"));
    }

    private void configurerFiltres() {
        if (cbFiltreType != null) {
            cbFiltreType.setItems(FXCollections.observableArrayList("Tous", "En Ligne", "Présentiel"));
            cbFiltreType.setValue("Tous");
            cbFiltreType.setOnAction(e -> appliquerFiltres());
        }
        if (txtRechercheFormation != null) {
            txtRechercheFormation.textProperty().addListener((obs, old, newVal) -> appliquerFiltres());
        }
        if (txtRechercheCours != null) {
            txtRechercheCours.textProperty().addListener((obs, old, newVal) -> filtrerCours());
        }
    }

    @FXML
    public void handleAjouterFormation() {
        System.out.println("🔵 Ajouter Formation");
        Dialog<Formation> dialog = creerDialogFormation(null);
        dialog.showAndWait().ifPresent(formation -> {
            formationsOriginales.add(formation);
            mettreAJourStatistiques();
            showSuccess("Formation ajoutée avec succès!");
        });
    }

    private void handleModifierFormation(Formation selected) {
        System.out.println("🔵 Modifier Formation");
        if (selected == null) {
            showWarning("Veuillez sélectionner une formation à modifier");
            return;
        }
        Dialog<Formation> dialog = creerDialogFormation(selected);
        dialog.showAndWait().ifPresent(formation -> {
            int index = formationsOriginales.indexOf(selected);
            formationsOriginales.set(index, formation);
            tableFormations.refresh();
            mettreAJourStatistiques();
            showSuccess("Formation modifiée avec succès!");
        });
    }

    private void handleSupprimerFormation(Formation selected) {
        System.out.println("🔵 Supprimer Formation");
        if (selected == null) {
            showWarning("Veuillez sélectionner une formation à supprimer");
            return;
        }
        if (confirmer("Supprimer la formation '" + selected.getTitre() + "' ?")) {
            formationsOriginales.remove(selected);
            mettreAJourStatistiques();
            showSuccess("Formation supprimée!");
        }
    }

    @FXML
    public void handleAjouterCours() {
        System.out.println("🔵 Ajouter Cours");
        Dialog<Cours> dialog = creerDialogCours(null);
        dialog.showAndWait().ifPresent(cours -> {
            coursOriginaux.add(cours);
            mettreAJourStatistiques();
            showSuccess("Cours ajouté avec succès!");
        });
    }

    private void handleModifierCours(Cours selected) {
        System.out.println("🔵 Modifier Cours");
        if (selected == null) {
            showWarning("Veuillez sélectionner un cours à modifier");
            return;
        }
        Dialog<Cours> dialog = creerDialogCours(selected);
        dialog.showAndWait().ifPresent(cours -> {
            int index = coursOriginaux.indexOf(selected);
            coursOriginaux.set(index, cours);
            tableCours.refresh();
            mettreAJourStatistiques();
            showSuccess("Cours modifié avec succès!");
        });
    }

    private void handleSupprimerCours(Cours selected) {
        System.out.println("🔵 Supprimer Cours");
        if (selected == null) {
            showWarning("Veuillez sélectionner un cours à supprimer");
            return;
        }
        if (confirmer("Supprimer le cours '" + selected.getTitre() + "' ?")) {
            coursOriginaux.remove(selected);
            mettreAJourStatistiques();
            showSuccess("Cours supprimé!");
        }
    }

    private Dialog<Formation> creerDialogFormation(Formation existing) {
        Dialog<Formation> dialog = new Dialog<>();
        dialog.setTitle(existing == null ? "➕ Nouvelle Formation" : "✏️ Modifier Formation");
        dialog.setHeaderText(null);
        
        ButtonType okBtn = new ButtonType("Valider", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(okBtn, ButtonType.CANCEL);

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(450);
        
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: white;");

        TextField txtId = new TextField();
        txtId.setPromptText("Ex: F001");
        txtId.setStyle("-fx-font-size: 13px; -fx-padding: 8;");
        
        TextField txtTitre = new TextField();
        txtTitre.setPromptText("Ex: Formation Java Avancé");
        txtTitre.setStyle("-fx-font-size: 13px; -fx-padding: 8;");
        
        TextArea txtDesc = new TextArea();
        txtDesc.setPromptText("Description de la formation...");
        txtDesc.setPrefRowCount(3);
        txtDesc.setWrapText(true);
        txtDesc.setStyle("-fx-font-size: 13px;");
        
        TextField txtDuree = new TextField();
        txtDuree.setPromptText("Ex: 40");
        txtDuree.setStyle("-fx-font-size: 13px; -fx-padding: 8;");
        
        ComboBox<String> cbType = new ComboBox<>();
        cbType.setItems(FXCollections.observableArrayList("En Ligne", "Présentiel"));
        cbType.setPromptText("Sélectionnez le type");
        cbType.setStyle("-fx-font-size: 13px;");
        cbType.setMaxWidth(Double.MAX_VALUE);

        TextField txtPlateforme = new TextField();
        txtPlateforme.setPromptText("Ex: Zoom, Teams...");
        txtPlateforme.setStyle("-fx-font-size: 13px; -fx-padding: 8;");
        
        TextField txtLien = new TextField();
        txtLien.setPromptText("Ex: https://zoom.us/j/123456");
        txtLien.setStyle("-fx-font-size: 13px; -fx-padding: 8;");
        
        CheckBox chkDirect = new CheckBox("Formation en direct");
        chkDirect.setStyle("-fx-font-size: 13px;");

        TextField txtSalle = new TextField();
        txtSalle.setPromptText("Ex: A101");
        txtSalle.setStyle("-fx-font-size: 13px; -fx-padding: 8;");
        
        TextField txtAdresse = new TextField();
        txtAdresse.setPromptText("Ex: 123 Avenue...");
        txtAdresse.setStyle("-fx-font-size: 13px; -fx-padding: 8;");
        
        TextField txtCapacite = new TextField();
        txtCapacite.setPromptText("Ex: 30");
        txtCapacite.setStyle("-fx-font-size: 13px; -fx-padding: 8;");

        if (existing != null) {
            txtId.setText(existing.getId());
            txtId.setDisable(true);
            txtTitre.setText(existing.getTitre());
            txtDesc.setText(existing.getDescription());
            txtDuree.setText(String.valueOf(existing.getDuree()));
            cbType.setValue(existing.getType());
            if (existing instanceof FormationEnLigne) {
                FormationEnLigne fel = (FormationEnLigne) existing;
                txtPlateforme.setText(fel.getPlateforme());
                txtLien.setText(fel.getLienAcces());
                chkDirect.setSelected(fel.isEnDirect());
            } else if (existing instanceof FormationPresentiel) {
                FormationPresentiel fp = (FormationPresentiel) existing;
                txtSalle.setText(fp.getSalle());
                txtAdresse.setText(fp.getAdresse());
                txtCapacite.setText(String.valueOf(fp.getCapaciteMax()));
            }
        }

        VBox detailsBox = new VBox(10);
        detailsBox.setStyle("-fx-background-color: #f8f9fa; -fx-padding: 15; -fx-background-radius: 5;");

        cbType.setOnAction(e -> {
            detailsBox.getChildren().clear();
            String type = cbType.getValue();
            if ("En Ligne".equals(type)) {
                Label lblEnLigne = new Label("💻 Informations Formation En Ligne");
                lblEnLigne.setStyle("-fx-font-weight: bold; -fx-text-fill: #0D1B3D; -fx-font-size: 14px;");
                detailsBox.getChildren().addAll(
                    lblEnLigne,
                    new Label("Plateforme *"), txtPlateforme,
                    new Label("Lien d'accès"), txtLien,
                    chkDirect
                );
            } else if ("Présentiel".equals(type)) {
                Label lblPresentiel = new Label("🏛️ Informations Formation Présentiel");
                lblPresentiel.setStyle("-fx-font-weight: bold; -fx-text-fill: #0D1B3D; -fx-font-size: 14px;");
                detailsBox.getChildren().addAll(
                    lblPresentiel,
                    new Label("Salle *"), txtSalle,
                    new Label("Adresse *"), txtAdresse,
                    new Label("Capacité maximale *"), txtCapacite
                );
            }
        });

        if (existing != null && existing.getType() != null) {
            cbType.fireEvent(new javafx.event.ActionEvent());
        }

        mainBox.getChildren().addAll(
            creerChampDialog("ID *", txtId),
            creerChampDialog("Titre *", txtTitre),
            creerChampDialog("Description", txtDesc),
            creerChampDialog("Durée (heures) *", txtDuree),
            creerChampDialog("Type de formation *", cbType),
            detailsBox
        );

        scrollPane.setContent(mainBox);
        dialog.getDialogPane().setContent(scrollPane);
        dialog.getDialogPane().setPrefWidth(500);
        
        dialog.setResultConverter(btn -> {
            if (btn == okBtn) {
                try {
                    String id = txtId.getText().trim();
                    String titre = txtTitre.getText().trim();
                    String desc = txtDesc.getText().trim();
                    String dureeStr = txtDuree.getText().trim();
                    String type = cbType.getValue();

                    if (id.isEmpty() || titre.isEmpty() || dureeStr.isEmpty() || type == null) {
                        showWarning("Veuillez remplir tous les champs obligatoires (*)");
                        return null;
                    }

                    int duree = Integer.parseInt(dureeStr);

                    if ("En Ligne".equals(type)) {
                        String plat = txtPlateforme.getText().trim();
                        if (plat.isEmpty()) {
                            showWarning("La plateforme est obligatoire pour une formation en ligne");
                            return null;
                        }
                        return new FormationEnLigne(id, titre, desc, duree, plat,
                            txtLien.getText().trim(), chkDirect.isSelected());
                    } else {
                        String salle = txtSalle.getText().trim();
                        String adr = txtAdresse.getText().trim();
                        String capStr = txtCapacite.getText().trim();
                        if (salle.isEmpty() || adr.isEmpty() || capStr.isEmpty()) {
                            showWarning("Tous les champs sont obligatoires pour une formation présentiel");
                            return null;
                        }
                        int cap = Integer.parseInt(capStr);
                        return new FormationPresentiel(id, titre, desc, duree, salle, adr, cap);
                    }
                } catch (NumberFormatException e) {
                    showWarning("Veuillez entrer des valeurs numériques valides");
                    return null;
                }
            }
            return null;
        });
        
        return dialog;
    }

    private Dialog<Cours> creerDialogCours(Cours existing) {
        Dialog<Cours> dialog = new Dialog<>();
        dialog.setTitle(existing == null ? "➕ Nouveau Cours" : "✏️ Modifier Cours");
        dialog.setHeaderText(null);
        
        ButtonType okBtn = new ButtonType("Valider", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(okBtn, ButtonType.CANCEL);

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(400);
        
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: white;");

        TextField txtId = new TextField();
        txtId.setPromptText("Ex: C001");
        txtId.setStyle("-fx-font-size: 13px; -fx-padding: 8;");
        
        TextField txtTitre = new TextField();
        txtTitre.setPromptText("Ex: Introduction à Java");
        txtTitre.setStyle("-fx-font-size: 13px; -fx-padding: 8;");
        
        TextArea txtContenu = new TextArea();
        txtContenu.setPromptText("Description du contenu du cours...");
        txtContenu.setPrefRowCount(4);
        txtContenu.setWrapText(true);
        txtContenu.setStyle("-fx-font-size: 13px;");
        
        TextField txtDuree = new TextField();
        txtDuree.setPromptText("Ex: 5");
        txtDuree.setStyle("-fx-font-size: 13px; -fx-padding: 8;");
        
        TextField txtFormateur = new TextField();
        txtFormateur.setPromptText("Ex: FORM001");
        txtFormateur.setStyle("-fx-font-size: 13px; -fx-padding: 8;");

        if (existing != null) {
            txtId.setText(existing.getId());
            txtId.setDisable(true);
            txtTitre.setText(existing.getTitre());
            txtContenu.setText(existing.getContenu());
            txtDuree.setText(String.valueOf(existing.getDuree()));
            txtFormateur.setText(existing.getFormateurId());
        }

        mainBox.getChildren().addAll(
            creerChampDialog("ID *", txtId),
            creerChampDialog("Titre *", txtTitre),
            creerChampDialog("Contenu", txtContenu),
            creerChampDialog("Durée (heures) *", txtDuree),
            creerChampDialog("ID Formateur *", txtFormateur)
        );

        scrollPane.setContent(mainBox);
        dialog.getDialogPane().setContent(scrollPane);
        dialog.getDialogPane().setPrefWidth(500);

        dialog.setResultConverter(btn -> {
            if (btn == okBtn) {
                try {
                    String id = txtId.getText().trim();
                    String titre = txtTitre.getText().trim();
                    String contenu = txtContenu.getText().trim();
                    String dureeStr = txtDuree.getText().trim();
                    String formId = txtFormateur.getText().trim();

                    if (id.isEmpty() || titre.isEmpty() || dureeStr.isEmpty() || formId.isEmpty()) {
                        showWarning("Veuillez remplir tous les champs obligatoires (*)");
                        return null;
                    }

                    int duree = Integer.parseInt(dureeStr);
                    return new Cours(id, titre, contenu, duree, formId);
                } catch (NumberFormatException e) {
                    showWarning("Veuillez entrer une durée valide");
                    return null;
                }
            }
            return null;
        });
        
        return dialog;
    }

    private VBox creerChampDialog(String label, Control control) {
        VBox box = new VBox(5);
        Label lbl = new Label(label);
        lbl.setStyle("-fx-font-weight: bold; -fx-text-fill: #0D1B3D; -fx-font-size: 13px;");
        box.getChildren().addAll(lbl, control);
        return box;
    }

    private void appliquerFiltres() {
        String search = txtRechercheFormation != null ? txtRechercheFormation.getText().toLowerCase() : "";
        String typeFilter = cbFiltreType != null ? cbFiltreType.getValue() : "Tous";
        
        if (search.isEmpty() && "Tous".equals(typeFilter)) {
            tableFormations.setItems(formationsOriginales);
            return;
        }
        
        ObservableList<Formation> filtered = FXCollections.observableArrayList();
        for (Formation f : formationsOriginales) {
            boolean matchSearch = search.isEmpty() || 
                f.getTitre().toLowerCase().contains(search) ||
                f.getId().toLowerCase().contains(search);
            boolean matchType = "Tous".equals(typeFilter) || f.getType().equals(typeFilter);
            if (matchSearch && matchType) filtered.add(f);
        }
        tableFormations.setItems(filtered);
    }

    private void filtrerCours() {
        String search = txtRechercheCours != null ? txtRechercheCours.getText().toLowerCase() : "";
        if (search.isEmpty()) {
            tableCours.setItems(coursOriginaux);
            return;
        }
        ObservableList<Cours> filtered = FXCollections.observableArrayList();
        for (Cours c : coursOriginaux) {
            if (c.getTitre().toLowerCase().contains(search) ||
                c.getId().toLowerCase().contains(search)) {
                filtered.add(c);
            }
        }
        tableCours.setItems(filtered);
    }

    private void mettreAJourStatistiques() {
        if (lblTotalFormations != null) {
            lblTotalFormations.setText(String.valueOf(formationsOriginales.size()));
        }
        if (lblTotalCours != null) {
            lblTotalCours.setText(String.valueOf(coursOriginaux.size()));
        }
        
        long enLigne = formationsOriginales.stream()
            .filter(f -> f instanceof FormationEnLigne).count();
        long presentiel = formationsOriginales.stream()
            .filter(f -> f instanceof FormationPresentiel).count();
            
        if (lblFormationsEnLigne != null) {
            lblFormationsEnLigne.setText(String.valueOf(enLigne));
        }
        if (lblFormationsPresentiel != null) {
            lblFormationsPresentiel.setText(String.valueOf(presentiel));
        }
    }

    private void chargerDonneesTest() {
        try {
            Formation f1 = new FormationEnLigne("F001", "Développement Web Full Stack",
                "Formation complète sur le développement web", 120,
                "Zoom", "https://zoom.us/j/12345", true);
            Formation f2 = new FormationPresentiel("F002", "Management et Leadership",
                "Techniques de management moderne", 40,
                "Salle A101", "123 Avenue de la Formation, Tunis", 25);
            formationsOriginales.addAll(f1, f2);

            Cours c1 = new Cours("C001", "HTML & CSS", "Introduction au web", 10, "FORM001");
            Cours c2 = new Cours("C002", "JavaScript Avancé", "JS moderne", 15, "FORM001");
            Cours c3 = new Cours("C003", "Leadership", "Principes de leadership", 8, "FORM002");
            coursOriginaux.addAll(c1, c2, c3);
        } catch (Exception e) {
            System.err.println("Erreur données test: " + e.getMessage());
        }
    }

    private void showSuccess(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("✅ Succès");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.setStyle("-fx-background-color: white;");
        alert.showAndWait();
    }

    private void showWarning(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("⚠️ Attention");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private boolean confirmer(String msg) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    @FXML
    public void handleRetourDashboard() {
        try {
            Stage stage = (Stage) btnRetourDashboard.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vieww/Dashboard.fxml"));
            Parent root = loader.load();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
            showWarning("Erreur lors du retour au tableau de bord");
        }
    }
}

