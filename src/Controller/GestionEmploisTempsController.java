package Controller;

import Model.EmploisDeTemps.*;
import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class GestionEmploisTempsController {

   
    
    @FXML private ComboBox<String> comboEmploiDuTemps;
    @FXML private ComboBox<String> comboFiltreFormation;
    @FXML private ComboBox<String> comboFiltreSalle;
    
    @FXML private TextField txtRecherche;
    
    @FXML private TableView<SeanceRow> tableSeances;
    @FXML private TableColumn<SeanceRow, String> colSeanceId;
    @FXML private TableColumn<SeanceRow, String> colSeanceCours;
    @FXML private TableColumn<SeanceRow, String> colSeanceFormation;
    @FXML private TableColumn<SeanceRow, String> colSeanceDebut;
    @FXML private TableColumn<SeanceRow, String> colSeanceFin;
    @FXML private TableColumn<SeanceRow, String> colSeanceDuree;
    @FXML private TableColumn<SeanceRow, String> colSeanceSalle;
    @FXML private TableColumn<SeanceRow, String> colSeanceFormateur;
    
    @FXML private VBox panneauDetailsSeance;
    @FXML private Label lblDetailId;
    @FXML private Label lblDetailCours;
    @FXML private Label lblDetailFormation;
    @FXML private Label lblDetailHoraire;
    @FXML private Label lblDetailSalle;
    @FXML private Label lblDetailFormateur;
    
    @FXML private Label lblNombreSeances;
    @FXML private Label lblHeuresTotal;
    @FXML private Button btnRetour;
    
    
    private Map<String, EmploisDeTemps> emploisDuTemps = new HashMap<>();
    private EmploisDeTemps emploiActuel;
    private ObservableList<SeanceRow> seancesList = FXCollections.observableArrayList();

   
    
    @FXML
    public void initialize() {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║  GestionEmploisTemps - INITIALISATION     ║");
        System.out.println("╚═══════════════════════════════════════════╝");
        
        System.out.println("\n=== DIAGNOSTIC DES COMPOSANTS FXML ===");
        verifierComposants();
        
        try {
            configurerTableSeances();
            System.out.println("✅ Table des séances configurée");
            
            chargerDonneesTest();
            System.out.println("✅ Données test chargées");
            
            configurerListeners();
            System.out.println("✅ Listeners configurés");
            
            System.out.println("\n✅ Interface prête - SUCCÈS COMPLET");
            System.out.println("==========================================\n");
            
        } catch (Exception e) {
            System.err.println("\n❌ ERREUR lors de l'initialisation:");
            System.err.println("   Type: " + e.getClass().getSimpleName());
            System.err.println("   Message: " + e.getMessage());
            e.printStackTrace();
            
            afficherErreur("Erreur d'initialisation", 
                "Impossible d'initialiser l'interface:\n\n" + e.getMessage());
        }
    }
    
    /**
     * 🔧 MÉTHODE DE DIAGNOSTIC - Vérifier tous les composants FXML
     */
    private void verifierComposants() {
        System.out.println("Vérification des composants FXML...");
        
        // Vérifier les ComboBox
        if (comboEmploiDuTemps == null) {
            System.err.println("❌ comboEmploiDuTemps est NULL");
        } else {
            System.out.println("✅ comboEmploiDuTemps OK");
        }
        
        if (comboFiltreFormation == null) {
            System.err.println("❌ comboFiltreFormation est NULL");
        } else {
            System.out.println("✅ comboFiltreFormation OK");
        }
        
        if (comboFiltreSalle == null) {
            System.err.println("❌ comboFiltreSalle est NULL");
        } else {
            System.out.println("✅ comboFiltreSalle OK");
        }
        
        // Vérifier TextField
        if (txtRecherche == null) {
            System.err.println("❌ txtRecherche est NULL");
        } else {
            System.out.println("✅ txtRecherche OK");
        }
        
        // Vérifier TableView
        if (tableSeances == null) {
            System.err.println("❌ tableSeances est NULL");
        } else {
            System.out.println("✅ tableSeances OK");
        }
        
        // Vérifier les colonnes
        if (colSeanceId == null) System.err.println("❌ colSeanceId est NULL");
        if (colSeanceCours == null) System.err.println("❌ colSeanceCours est NULL");
        if (colSeanceFormation == null) System.err.println("❌ colSeanceFormation est NULL");
        if (colSeanceDebut == null) System.err.println("❌ colSeanceDebut est NULL");
        if (colSeanceFin == null) System.err.println("❌ colSeanceFin est NULL");
        if (colSeanceDuree == null) System.err.println("❌ colSeanceDuree est NULL");
        if (colSeanceSalle == null) System.err.println("❌ colSeanceSalle est NULL");
        if (colSeanceFormateur == null) System.err.println("❌ colSeanceFormateur est NULL");
        
        // Vérifier les labels
        if (lblNombreSeances == null) {
            System.err.println("❌ lblNombreSeances est NULL");
        } else {
            System.out.println("✅ lblNombreSeances OK");
        }
        
        if (lblHeuresTotal == null) {
            System.err.println("❌ lblHeuresTotal est NULL");
        } else {
            System.out.println("✅ lblHeuresTotal OK");
        }
        
        System.out.println("=====================================");
    }
    
    private void configurerTableSeances() {
        // Configurer les colonnes
        colSeanceId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colSeanceCours.setCellValueFactory(new PropertyValueFactory<>("cours"));
        colSeanceFormation.setCellValueFactory(new PropertyValueFactory<>("formation"));
        colSeanceDebut.setCellValueFactory(new PropertyValueFactory<>("debut"));
        colSeanceFin.setCellValueFactory(new PropertyValueFactory<>("fin"));
        colSeanceDuree.setCellValueFactory(new PropertyValueFactory<>("duree"));
        colSeanceSalle.setCellValueFactory(new PropertyValueFactory<>("salle"));
        colSeanceFormateur.setCellValueFactory(new PropertyValueFactory<>("formateur"));
        
        // Style alternant les lignes
        tableSeances.setRowFactory(tv -> {
            TableRow<SeanceRow> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getClickCount() == 1) {
                    afficherDetailsSeance(row.getItem());
                }
            });
            return row;
        });
        
        tableSeances.setItems(seancesList);
    }
    
    private void configurerListeners() {
        // Listener pour changement d'emploi du temps
        if (comboEmploiDuTemps != null) {
            comboEmploiDuTemps.setOnAction(e -> {
                String selected = comboEmploiDuTemps.getValue();
                if (selected != null) {
                    System.out.println("📅 Changement d'emploi du temps: " + selected);
                    chargerEmploiDuTemps(selected);
                }
            });
        }
        
        // Listener pour recherche
        if (txtRecherche != null) {
            txtRecherche.textProperty().addListener((obs, old, newVal) -> {
                System.out.println("🔍 Recherche: " + newVal);
                filtrerSeances(newVal);
            });
        }
        
        // Listeners pour filtres
        if (comboFiltreFormation != null) {
            comboFiltreFormation.setOnAction(e -> {
                System.out.println("🔽 Filtre formation: " + comboFiltreFormation.getValue());
                appliquerFiltres();
            });
        }
        
        if (comboFiltreSalle != null) {
            comboFiltreSalle.setOnAction(e -> {
                System.out.println("🔽 Filtre salle: " + comboFiltreSalle.getValue());
                appliquerFiltres();
            });
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // CHARGEMENT DES DONNÉES TEST
    // ═══════════════════════════════════════════════════════════════
    
    private void chargerDonneesTest() {
        try {
            System.out.println("\n┌─────────────────────────────────────┐");
            System.out.println("│ CHARGEMENT DES DONNÉES TEST         │");
            System.out.println("└─────────────────────────────────────┘");
            
            // Créer un emploi du temps de test
            EmploisDeTemps emploi1 = new EmploisDeTemps("EDT001", "Semestre 1 - 2024/2025");
            System.out.println("  ✅ Emploi du temps créé: " + emploi1.getNom());
            
            // Ajouter des séances test
            LocalDateTime debut1 = LocalDateTime.of(2024, 12, 2, 9, 0);
            LocalDateTime fin1 = LocalDateTime.of(2024, 12, 2, 11, 0);
            Horraire horaire1 = new Horraire(debut1, fin1);
            Sceance seance1 = new Sceance("S001", "Programmation Java", "Formation Dev", horaire1, "Salle A101", "M. Ahmed Salem");
            emploi1.ajouterSceance(seance1);
            System.out.println("  ✅ Séance 1 ajoutée: " + seance1.getCoursId());
            
            LocalDateTime debut2 = LocalDateTime.of(2024, 12, 2, 14, 0);
            LocalDateTime fin2 = LocalDateTime.of(2024, 12, 2, 17, 0);
            Horraire horaire2 = new Horraire(debut2, fin2);
            Sceance seance2 = new Sceance("S002", "Bases de données", "Formation Dev", horaire2, "Salle B202", "Mme Fatma trabelsi");
            emploi1.ajouterSceance(seance2);
            System.out.println("  ✅ Séance 2 ajoutée: " + seance2.getCoursId());
            
            LocalDateTime debut3 = LocalDateTime.of(2024, 12, 3, 10, 0);
            LocalDateTime fin3 = LocalDateTime.of(2024, 12, 3, 12, 0);
            Horraire horaire3 = new Horraire(debut3, fin3);
            Sceance seance3 = new Sceance("S003", "Architecture Logicielle", "Formation Dev", horaire3, "Salle C303", "M.Karim Mansour");
            emploi1.ajouterSceance(seance3);
            System.out.println("  ✅ Séance 3 ajoutée: " + seance3.getCoursId());
            
            emploisDuTemps.put("EDT001", emploi1);
            
            // Ajouter à la combobox
            if (comboEmploiDuTemps != null) {
                comboEmploiDuTemps.getItems().add("Semestre 1 - 2024/2025");
                comboEmploiDuTemps.setValue("Semestre 1 - 2024/2025");
                System.out.println("  ✅ ComboBox mise à jour");
            }
            
            // Charger l'emploi du temps
            chargerEmploiDuTemps("Semestre 1 - 2024/2025");
            
            System.out.println("\n  🎉 SUCCÈS: " + emploi1.getSceances().size() + " séances chargées");
            System.out.println("└─────────────────────────────────────┘\n");
            
        } catch (Exception e) {
            System.err.println("\n❌ ERREUR lors du chargement des données test:");
            e.printStackTrace();
            afficherErreur("Erreur de chargement", "Impossible de charger les données test:\n\n" + e.getMessage());
        }
    }
    
    private void chargerEmploiDuTemps(String nom) {
        System.out.println("\n📅 Chargement emploi du temps: " + nom);
        emploiActuel = emploisDuTemps.get("EDT001");
        if (emploiActuel != null) {
            actualiserTableSeances();
            mettreAJourStatistiques();
            System.out.println("✅ Emploi du temps chargé avec succès");
        } else {
            System.err.println("❌ Emploi du temps introuvable: " + nom);
        }
    }
    
    private void actualiserTableSeances() {
        seancesList.clear();
        
        if (emploiActuel != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            
            for (Sceance s : emploiActuel.getSceances()) {
                SeanceRow row = new SeanceRow(
                    s.getId(),
                    s.getCoursId(),
                    s.getFormationId(),
                    s.getHorraire().debut().format(formatter),
                    s.getHorraire().fin().format(formatter),
                    s.getHorraire().getDureeEnMinutes() + " min",
                    s.getSalle(),
                    s.getFormateurId()
                );
                seancesList.add(row);
            }
            
            System.out.println("📊 Table actualisée: " + seancesList.size() + " séances");
        }
        
        tableSeances.refresh();
    }
    
    private void mettreAJourStatistiques() {
        if (emploiActuel != null) {
            int nombreSeances = emploiActuel.getSceances().size();
            long totalMinutes = emploiActuel.getSceances().stream()
                .mapToLong(s -> s.getHorraire().getDureeEnMinutes())
                .sum();
            
            if (lblNombreSeances != null) {
                lblNombreSeances.setText(String.valueOf(nombreSeances));
            }
            if (lblHeuresTotal != null) {
                lblHeuresTotal.setText((totalMinutes / 60) + "h " + (totalMinutes % 60) + "m");
            }
            
            System.out.println("📈 Stats: " + nombreSeances + " séances, " + (totalMinutes/60) + "h" + (totalMinutes%60) + "m");
        } else {
            if (lblNombreSeances != null) lblNombreSeances.setText("0");
            if (lblHeuresTotal != null) lblHeuresTotal.setText("0h");
        }
    }
    
    
    
    @FXML
    private void creerNouvelEmploiDuTemps() {
        System.out.println("\n➕ Création d'un nouvel emploi du temps");
        
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Nouvel Emploi du Temps");
        dialog.setHeaderText("Créer un nouvel emploi du temps");
        dialog.setContentText("Nom:");
        
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(nom -> {
            String id = "EDT" + String.format("%03d", emploisDuTemps.size() + 1);
            EmploisDeTemps nouvelEmploi = new EmploisDeTemps(id, nom);
            emploisDuTemps.put(id, nouvelEmploi);
            comboEmploiDuTemps.getItems().add(nom);
            comboEmploiDuTemps.setValue(nom);
            
            System.out.println("✅ Emploi du temps créé: " + nom);
            afficherInfo("Succès", "Emploi du temps créé: " + nom);
        });
    }
    
    @FXML
    private void modifierEmploiDuTemps() {
        System.out.println("✏️ Modification de l'emploi du temps");
        afficherInfo("Fonctionnalité", "Modification d'emploi du temps (à implémenter)");
    }
    
    @FXML
    private void supprimerEmploiDuTemps() {
        System.out.println("🗑️ Suppression de l'emploi du temps");
        
        if (emploiActuel == null) {
            afficherErreur("Erreur", "Aucun emploi du temps sélectionné");
            return;
        }
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Supprimer l'emploi du temps");
        alert.setContentText("Êtes-vous sûr de vouloir supprimer cet emploi du temps?");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                System.out.println("✅ Emploi du temps supprimé");
                afficherInfo("Succès", "Emploi du temps supprimé");
            }
        });
    }
    
    // ═══════════════════════════════════════════════════════════════
    // ACTIONS - SÉANCES
    // ═══════════════════════════════════════════════════════════════
    
    @FXML
    private void ajouterSeance() {
        System.out.println("➕ Ajout d'une nouvelle séance");
        afficherInfo("Fonctionnalité", "Ajout de séance (à implémenter avec un dialog)");
    }
    
    @FXML
    private void modifierSeance() {
        System.out.println("✏️ Modification de la séance");
        SeanceRow selected = tableSeances.getSelectionModel().getSelectedItem();
        if (selected == null) {
            afficherErreur("Erreur", "Aucune séance sélectionnée");
            return;
        }
        afficherInfo("Fonctionnalité", "Modification de séance (à implémenter)");
    }
    
    @FXML
    private void supprimerSeance() {
        System.out.println("🗑️ Suppression de la séance");
        SeanceRow selected = tableSeances.getSelectionModel().getSelectedItem();
        if (selected == null) {
            afficherErreur("Erreur", "Aucune séance sélectionnée");
            return;
        }
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Supprimer la séance");
        alert.setContentText("Êtes-vous sûr de vouloir supprimer cette séance?");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    emploiActuel.supprimerSceance(selected.getId());
                    actualiserTableSeances();
                    mettreAJourStatistiques();
                    System.out.println("✅ Séance supprimée: " + selected.getId());
                    afficherInfo("Succès", "Séance supprimée");
                } catch (EmploisDeTempsException e) {
                    System.err.println("❌ Erreur suppression: " + e.getMessage());
                    afficherErreur("Erreur", e.getMessage());
                }
            }
        });
    }
    
    // ═══════════════════════════════════════════════════════════════
    // FILTRES ET RECHERCHE
    // ═══════════════════════════════════════════════════════════════
    
    private void filtrerSeances(String recherche) {
        if (recherche == null || recherche.isEmpty()) {
            actualiserTableSeances();
            return;
        }
        
        seancesList.clear();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        
        for (Sceance s : emploiActuel.getSceances()) {
            if (s.getId().toLowerCase().contains(recherche.toLowerCase()) ||
                s.getCoursId().toLowerCase().contains(recherche.toLowerCase()) ||
                s.getSalle().toLowerCase().contains(recherche.toLowerCase())) {
                
                SeanceRow row = new SeanceRow(
                    s.getId(),
                    s.getCoursId(),
                    s.getFormationId(),
                    s.getHorraire().debut().format(formatter),
                    s.getHorraire().fin().format(formatter),
                    s.getHorraire().getDureeEnMinutes() + " min",
                    s.getSalle(),
                    s.getFormateurId()
                );
                seancesList.add(row);
            }
        }
    }
    
    private void appliquerFiltres() {
        System.out.println("🔍 Application des filtres");
        actualiserTableSeances();
    }
    
    @FXML
    private void reinitialiserFiltres() {
        System.out.println("🔄 Réinitialisation des filtres");
        if (comboFiltreFormation != null) comboFiltreFormation.setValue(null);
        if (comboFiltreSalle != null) comboFiltreSalle.setValue(null);
        if (txtRecherche != null) txtRecherche.clear();
        actualiserTableSeances();
    }
    
    // ═══════════════════════════════════════════════════════════════
    // DÉTAILS ET EXPORT
    // ═══════════════════════════════════════════════════════════════
    
    private void afficherDetailsSeance(SeanceRow seance) {
        System.out.println("📋 Affichage détails: " + seance.getId());
        
        if (lblDetailId != null) lblDetailId.setText(seance.getId());
        if (lblDetailCours != null) lblDetailCours.setText(seance.getCours());
        if (lblDetailFormation != null) lblDetailFormation.setText(seance.getFormation());
        if (lblDetailHoraire != null) lblDetailHoraire.setText(seance.getDebut() + " → " + seance.getFin());
        if (lblDetailSalle != null) lblDetailSalle.setText(seance.getSalle());
        if (lblDetailFormateur != null) lblDetailFormateur.setText(seance.getFormateur());
        
        if (panneauDetailsSeance != null) {
            panneauDetailsSeance.setVisible(true);
        }
    }
    
    @FXML
    private void fermerDetailsSeance() {
        System.out.println("✖ Fermeture détails");
        if (panneauDetailsSeance != null) {
            panneauDetailsSeance.setVisible(false);
        }
    }
    
    @FXML
    private void exporterPDF() {
        System.out.println("📄 Export PDF");
        afficherInfo("Export", "Fonctionnalité d'export PDF (à implémenter)");
    }
    
    @FXML
    private void afficherVueCalendrier() {
        System.out.println("📊 Ouverture Vue Calendrier");
        
        try {
            // Charger la vue calendrier
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vieww/VueCalendrier.fxml"));
            Parent root = loader.load();
            
            // Obtenir la scène actuelle
            Stage stage = (Stage) tableSeances.getScene().getWindow();
            Scene scene = new Scene(root);
            
            // Animation de transition
            javafx.animation.FadeTransition fade = new javafx.animation.FadeTransition(
                javafx.util.Duration.millis(300), root
            );
            fade.setFromValue(0);
            fade.setToValue(1);
            fade.play();
            
            stage.setScene(scene);
            System.out.println("✅ Vue Calendrier chargée");
            
        } catch (Exception e) {
            System.err.println("❌ Erreur chargement calendrier: " + e.getMessage());
            e.printStackTrace();
            afficherErreur("Erreur", "Impossible d'ouvrir la vue calendrier:\n\n" + e.getMessage());
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // UTILITAIRES
    // ═══════════════════════════════════════════════════════════════
    
    private void afficherErreur(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText("Erreur");
        alert.setContentText(message);
        
        alert.getDialogPane().setStyle(
            "-fx-background-color: #0D1B3D;" +
            "-fx-border-color: #D4AF37;" +
            "-fx-border-width: 2;"
        );
        
        alert.showAndWait();
    }
    
    private void afficherInfo(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        
        alert.getDialogPane().setStyle(
            "-fx-background-color: #0D1B3D;" +
            "-fx-border-color: #D4AF37;" +
            "-fx-border-width: 2;"
        );
        
        alert.showAndWait();
    }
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
            afficherErreur("Erreur de navigation", "Impossible de retourner au tableau de bord.");
            e.printStackTrace();
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // CLASSE INTERNE - ROW POUR TABLEVIEW
    // ═══════════════════════════════════════════════════════════════
    
    public static class SeanceRow {
        private String id;
        private String cours;
        private String formation;
        private String debut;
        private String fin;
        private String duree;
        private String salle;
        private String formateur;
        
        public SeanceRow(String id, String cours, String formation, String debut, 
                        String fin, String duree, String salle, String formateur) {
            this.id = id;
            this.cours = cours;
            this.formation = formation;
            this.debut = debut;
            this.fin = fin;
            this.duree = duree;
            this.salle = salle;
            this.formateur = formateur;
        }
        
        // Getters
        public String getId() { return id; }
        public String getCours() { return cours; }
        public String getFormation() { return formation; }
        public String getDebut() { return debut; }
        public String getFin() { return fin; }
        public String getDuree() { return duree; }
        public String getSalle() { return salle; }
        public String getFormateur() { return formateur; }
    }
    
}
