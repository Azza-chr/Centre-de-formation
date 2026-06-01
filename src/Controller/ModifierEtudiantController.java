package Controller;

import Model.RessourcesHumaines.Etudiant;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.HBox;

public class ModifierEtudiantController {

    @FXML
    public TextField nomField;

    @FXML
    public TextField cinField;

    @FXML
    public TextField telephoneField;

    @FXML
    public TextField emailField;

    @FXML
    public ComboBox<String> niveauCombo;

    @FXML
    public ComboBox<String> filiereCombo;

    @FXML
    public TextField moyenneField;

    @FXML
    public TextField dateNaissField;

    @FXML
    public TextField adresseField;

    @FXML
    public TextField classeField;

    @FXML
    public TextField prenomField;

    @FXML
    public TableView<Float> notesTable;

    @FXML
    public TableView<String> formationsTable;

    @FXML
    public Label certificationLabel;

    @FXML
    public Button btnRetourList;

    @FXML
    public Button btnEnregistrer;

    @FXML
    public Button btnAnnuler;

    @FXML
    public Button btnAjouterNote;

    @FXML
    public Button btnAjouterFormation;

    @FXML
    public Button btnAjouterCertif;

    private Etudiant etudiant;
    private EtudiantController etudiantController;
    private int nextFormationId = 1;

    // Set the student to be modified
    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
        loadEtudiantData();
    }

    // Set reference to parent controller
    public void setEtudiantController(EtudiantController etudiantController) {
        this.etudiantController = etudiantController;
    }

    // Load student data into the form fields
    private void loadEtudiantData() {
        if (etudiant != null) {
            try {
                if (nomField != null) nomField.setText(etudiant.getNom());
                if (prenomField != null) prenomField.setText(etudiant.getPrenom());
                if (cinField != null) {
                    cinField.setText(String.valueOf(etudiant.getCin()));
                    cinField.setEditable(false);
                }
                if (telephoneField != null) telephoneField.setText(String.valueOf(etudiant.getTel()));
                if (emailField != null) emailField.setText(etudiant.getEmail());
                if (dateNaissField != null) dateNaissField.setText(etudiant.getDateNaiss());
                if (adresseField != null) adresseField.setText(etudiant.getAdresse());
                if (classeField != null) classeField.setText(etudiant.getClasse());
                if (niveauCombo != null) niveauCombo.setValue(etudiant.getNiveau());
                if (filiereCombo != null) filiereCombo.setValue(etudiant.getFiliere());
                if (moyenneField != null) moyenneField.setText(String.valueOf(etudiant.getMoyenne()));

                // Load notes
                loadNotes();

                // Load certifications
                loadCertification();

                // Load formations
                loadFormations();

                // Setup button listeners
                setupButtonListeners();

            } catch (Exception e) {
                System.err.println("Erreur lors du chargement des données: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    /**
     * Setup button event listeners
     */
    private void setupButtonListeners() {
        if (btnRetourList != null) {
            btnRetourList.setOnAction(e -> handleRetourEtudiants());
        }
        if (btnEnregistrer != null) {
            btnEnregistrer.setOnAction(e -> handleEnregistrerModification());
        }
        if (btnAnnuler != null) {
            btnAnnuler.setOnAction(e -> handleAnnulerModification());
        }
        if (btnAjouterNote != null) {
            btnAjouterNote.setOnAction(e -> handleAjouterNote());
        }
        if (btnAjouterFormation != null) {
            btnAjouterFormation.setOnAction(e -> handleAjouterFormation());
        }
        if (btnAjouterCertif != null) {
            btnAjouterCertif.setOnAction(e -> handleAjouterCertif());
        }
    }

    private void loadNotes() {
        if (notesTable != null && etudiant.getNotes() != null) {
            ObservableList<Float> notesList = FXCollections.observableArrayList(etudiant.getNotes());
            notesTable.setItems(notesList);
            setupNotesTable();
        }
    }

    private void setupNotesTable() {
        TableColumn<Float, String> valueColumn = new TableColumn<>("Valeur");
        valueColumn.setCellValueFactory(cellData ->
            new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue())));
       
        TableColumn<Float, Void> actionsColumn = new TableColumn<>("Actions");
        actionsColumn.setCellFactory(col -> new TableCell<Float, Void>() {
            private final Button editBtn = new Button("✏️");
            private final Button deleteBtn = new Button("🗑️");
            {
                editBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-padding: 4 8; -fx-font-size: 10px;");
                deleteBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-padding: 4 8; -fx-font-size: 10px;");
               
                editBtn.setOnAction(e -> {
                    int index = getIndex();
                    handleModifierNote(index);
                });
                deleteBtn.setOnAction(e -> {
                    int index = getIndex();
                    handleSupprimerNote(index);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox hbox = new HBox(5, editBtn, deleteBtn);
                    setGraphic(hbox);
                }
            }
        });

        notesTable.getColumns().clear();
        notesTable.getColumns().addAll(valueColumn, actionsColumn);
    }

    private void loadCertification() {
        if (certificationLabel != null) {
            if (etudiant.avoirCertif(etudiant.getMoyenne())) {
                certificationLabel.setText("✓ Certification obtenue (Moyenne >= 10)");
                certificationLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold; -fx-font-size: 12px;");
            } else {
                certificationLabel.setText("✗ Pas de certification (Moyenne < 10)");
                certificationLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold; -fx-font-size: 12px;");
            }
        }
    }

    private void loadFormations() {
        if (formationsTable != null && etudiant.getPack() != null) {
            ObservableList<String> formationsList = FXCollections.observableArrayList(etudiant.getPack().values());
            formationsTable.setItems(formationsList);
            setupFormationsTable();
            nextFormationId = etudiant.getPack().keySet().stream().mapToInt(Integer::intValue).max().orElse(0) + 1;
        }
    }

    private void setupFormationsTable() {
        TableColumn<String, String> nameColumn = new TableColumn<>("Nom");
        nameColumn.setCellValueFactory(cellData ->
            new javafx.beans.property.SimpleStringProperty(cellData.getValue()));
       
        TableColumn<String, Void> actionsColumn = new TableColumn<>("Actions");
        actionsColumn.setCellFactory(col -> new TableCell<String, Void>() {
            private final Button editBtn = new Button("✏️");
            private final Button deleteBtn = new Button("🗑️");
            {
                editBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-padding: 4 8; -fx-font-size: 10px;");
                deleteBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-padding: 4 8; -fx-font-size: 10px;");
               
                editBtn.setOnAction(e -> {
                    String formation = getTableView().getItems().get(getIndex());
                    handleModifierFormation(formation);
                });
                deleteBtn.setOnAction(e -> {
                    String formation = getTableView().getItems().get(getIndex());
                    handleSupprimerFormation(formation);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox hbox = new HBox(5, editBtn, deleteBtn);
                    setGraphic(hbox);
                }
            }
        });

        formationsTable.getColumns().clear();
        formationsTable.getColumns().addAll(nameColumn, actionsColumn);
    }

    /**
     * Handle adding a new note
     */
    @FXML
    private void handleAjouterNote() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Ajouter une Note");
        dialog.setHeaderText("Ajouter une nouvelle note");
        dialog.setContentText("Nom de la matiere");
        dialog.setContentText("Note (0-20):");
        dialog.getDialogPane().setPrefWidth(400);

        var result = dialog.showAndWait();
        result.ifPresent(noteStr -> {
            try {
                float note = Float.parseFloat(noteStr);
                if (note < 0 || note > 20) {
                    showError("Erreur", "La note doit être entre 0 et 20.");
                } else {
                    etudiant.ajouterNote(note);
                    loadNotes();
                    loadCertification();
                    moyenneField.setText(String.valueOf(etudiant.getMoyenne()));
                    showSuccess("Succès", "Note ajoutée avec succès!");
                }
            } catch (NumberFormatException e) {
                showError("Erreur", "Veuillez entrer une valeur numérique valide.");
            }
        });
    }

    private void handleModifierNote(int index) {
        float noteActuelle = etudiant.getNotes().get(index);
        TextInputDialog dialog = new TextInputDialog(String.valueOf(noteActuelle));
        dialog.setTitle("Modifier une Note");
        dialog.setHeaderText("Modifiez la valeur de la note");
        dialog.setContentText("Note (0-20):");
        dialog.getDialogPane().setPrefWidth(400);

        var result = dialog.showAndWait();
        result.ifPresent(noteStr -> {
            try {
                float note = Float.parseFloat(noteStr);
                if (note < 0 || note > 20) {
                    showError("Erreur", "La note doit être entre 0 et 20.");
                } else {
                    etudiant.modifierNote(index, note);
                    loadNotes();
                    loadCertification();
                    moyenneField.setText(String.valueOf(etudiant.getMoyenne()));
                    showSuccess("Succès", "Note modifiée avec succès!");
                }
            } catch (NumberFormatException e) {
                showError("Erreur", "Veuillez entrer une valeur numérique valide.");
            }
        });
    }

    private void handleSupprimerNote(int index) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Supprimer la note?");
        alert.setContentText("Êtes-vous sûr de vouloir supprimer cette note?");

        if (alert.showAndWait().get() == ButtonType.OK) {
            etudiant.supprimerNote(index);
            loadNotes();
            loadCertification();
            moyenneField.setText(String.valueOf(etudiant.getMoyenne()));
            showSuccess("Succès", "Note supprimée avec succès!");
        }
    }

    /**
     * Handle adding a new formation
     */
    @FXML
    private void handleAjouterFormation() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Ajouter une Formation");
        dialog.setHeaderText("Entrez le nom de la formation");
        dialog.setContentText("Nom de la formation:");
        dialog.getDialogPane().setPrefWidth(400);

        var result = dialog.showAndWait();
        result.ifPresent(formation -> {
            if (!formation.trim().isEmpty()) {
                etudiant.ajouterFormation(nextFormationId++, formation);
                loadFormations();
                showSuccess("Succès", "Formation ajoutée avec succès!");
            } else {
                showError("Erreur", "Le nom de la formation ne peut pas être vide.");
            }
        });
    }

    private void handleModifierFormation(String formation) {
        TextInputDialog dialog = new TextInputDialog(formation);
        dialog.setTitle("Modifier une Formation");
        dialog.setHeaderText("Modifiez le nom de la formation");
        dialog.setContentText("Nom de la formation:");
        dialog.getDialogPane().setPrefWidth(400);

        var result = dialog.showAndWait();
        result.ifPresent(newFormation -> {
            if (!newFormation.trim().isEmpty()) {
                // Find and update
                for (int id : etudiant.getPack().keySet()) {
                    if (etudiant.getPack().get(id).equals(formation)) {
                        etudiant.getPack().put(id, newFormation);
                        break;
                    }
                }
                loadFormations();
                showSuccess("Succès", "Formation modifiée avec succès!");
            } else {
                showError("Erreur", "Le nom de la formation ne peut pas être vide.");
            }
        });
    }

    private void handleSupprimerFormation(String formation) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Supprimer la formation?");
        alert.setContentText("Êtes-vous sûr de vouloir supprimer cette formation?");

        if (alert.showAndWait().get() == ButtonType.OK) {
            for (int id : etudiant.getPack().keySet()) {
                if (etudiant.getPack().get(id).equals(formation)) {
                    etudiant.supprimerFormation(id);
                    break;
                }
            }
            loadFormations();
            showSuccess("Succès", "Formation supprimée avec succès!");
        }
    }

    /**
     * Handle adding a certification (automatic based on moyenne)
     */
    @FXML
    private void handleAjouterCertif() {
        if (etudiant.getMoyenne() >= 10) {
            showSuccess("Succès", "Certification obtenue! (Moyenne >= 10)");
            loadCertification();
        } else {
            showError("Erreur", "La moyenne est inférieure à 10. Certification non disponible.");
        }
    }

    /**
     * Handle saving modifications
     */
    @FXML
    private void handleEnregistrerModification() {
        try {
            if (nomField.getText().trim().isEmpty() ||
                prenomField.getText().trim().isEmpty() ||
                telephoneField.getText().trim().isEmpty() ||
                emailField.getText().trim().isEmpty() ||
                dateNaissField.getText().trim().isEmpty() ||
                adresseField.getText().trim().isEmpty() ||
                classeField.getText().trim().isEmpty() ||
                niveauCombo.getValue() == null ||
                filiereCombo.getValue() == null ||
                moyenneField.getText().trim().isEmpty()) {
               
                showError("Validation", "Veuillez remplir tous les champs obligatoires.");
                return;
            }

            int telephone = Integer.parseInt(telephoneField.getText());
            float moyenne = Float.parseFloat(moyenneField.getText());

            if (moyenne < 0 || moyenne > 20) {
                showError("Validation", "La moyenne doit être entre 0 et 20.");
                return;
            }

            etudiant.setNom(nomField.getText());
            etudiant.setPrenom(prenomField.getText());
            etudiant.setTel(telephone);
            etudiant.setEmail(emailField.getText());
            etudiant.setDateNaiss(dateNaissField.getText());
            etudiant.setAdresse(adresseField.getText());
            etudiant.setClasse(classeField.getText());
            etudiant.setNiveau(niveauCombo.getValue());
            etudiant.setFiliere(filiereCombo.getValue());
            etudiant.setMoyenne(moyenne);

            if (etudiantController != null) {
                etudiantController.refreshEtudiantsList();
            }

            showSuccess("Succès", "Étudiant modifié avec succès !");
            closeWindow();

        } catch (NumberFormatException e) {
            showError("Erreur", "Veuillez entrer des valeurs numériques valides.");
        }
    }

    /**
     * Handle cancel button
     */
    @FXML
    private void handleAnnulerModification() {
        closeWindow();
    }

    /**
     * Handle back button
     */
    @FXML
    private void handleRetourEtudiants() {
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) btnRetourList.getScene().getWindow();
        stage.close();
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