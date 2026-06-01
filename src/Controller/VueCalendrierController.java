package Controller;

import Model.EmploisDeTemps.*;
import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.*;

public class VueCalendrierController {

    @FXML private GridPane gridJoursSemaine;
    @FXML private GridPane gridCalendrier;
    @FXML private Label lblMoisAnnee;
    @FXML private Label lblSemaine;
    @FXML private VBox panneauDetailsJour;
    @FXML private Label lblDateSelectionnee;
    @FXML private VBox listeSeancesJour;
    
    private YearMonth moisActuel;
    private LocalDate dateSelectionnee;
    private EmploisDeTemps emploiActuel;
    private Map<LocalDate, List<Sceance>> seancesParJour;
    
    private static final String[] JOURS_SEMAINE = {"Lun", "Mar", "Mer", "Jeu", "Ven", "Sam", "Dim"};
    
    @FXML
    public void initialize() {
        System.out.println("╔═══════════════════════════════════════════╗");
        System.out.println("║  Vue Calendrier initialisée               ║");
        System.out.println("╚═══════════════════════════════════════════╝");
        
        moisActuel = YearMonth.now();
        seancesParJour = new HashMap<>();
        
        initialiserEntetesJours();
        chargerDonneesTest();
        afficherCalendrier();
    }
    
    /**
     * Initialiser les en-têtes des jours de la semaine
     */
    private void initialiserEntetesJours() {
        for (int i = 0; i < JOURS_SEMAINE.length; i++) {
            Label lblJour = new Label(JOURS_SEMAINE[i]);
            lblJour.setStyle(
                "-fx-text-fill: #D4AF37;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-alignment: center;"
            );
            lblJour.setMaxWidth(Double.MAX_VALUE);
            lblJour.setAlignment(Pos.CENTER);
            
            gridJoursSemaine.add(lblJour, i, 0);
            GridPane.setHgrow(lblJour, Priority.ALWAYS);
        }
    }
    
    /**
     * Afficher le calendrier du mois actuel
     */
    private void afficherCalendrier() {
        gridCalendrier.getChildren().clear();
        
        // Mettre à jour le label du mois
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.FRENCH);
        lblMoisAnnee.setText(moisActuel.format(formatter));
        
        // Calculer le numéro de semaine
        LocalDate premierJour = moisActuel.atDay(1);
        int numSemaine = premierJour.get(java.time.temporal.WeekFields.of(Locale.FRENCH).weekOfWeekBasedYear());
        lblSemaine.setText("Semaine " + numSemaine);
        
        // Premier jour du mois
        LocalDate date = moisActuel.atDay(1);
        
        // Jour de la semaine du premier jour (1 = Lundi, 7 = Dimanche)
        int jourSemaine = date.getDayOfWeek().getValue();
        
        int row = 0;
        int col = jourSemaine - 1;
        
        // Parcourir tous les jours du mois
        while (date.getMonth() == moisActuel.getMonth()) {
            creerCelluleJour(date, col, row);
            
            col++;
            if (col > 6) {
                col = 0;
                row++;
            }
            
            date = date.plusDays(1);
        }
        
        System.out.println("📅 Calendrier affiché: " + moisActuel);
    }
    
    /**
     * Créer une cellule pour un jour
     */
    private void creerCelluleJour(LocalDate date, int col, int row) {
        VBox cellule = new VBox(5);
        cellule.setAlignment(Pos.TOP_CENTER);
        cellule.setMinHeight(80);
        cellule.setMaxHeight(Double.MAX_VALUE);
        
        // Style de base
        boolean estAujourdhui = date.equals(LocalDate.now());
        boolean aDesSeances = seancesParJour.containsKey(date);
        
        String style = "-fx-background-color: " + 
            (estAujourdhui ? "rgba(212, 175, 55, 0.3)" : "rgba(26, 39, 68, 0.2)") + ";" +
            "-fx-border-color: " + (estAujourdhui ? "#D4AF37" : "rgba(212, 175, 55, 0.2)") + ";" +
            "-fx-border-width: " + (estAujourdhui ? "2" : "1") + ";" +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5;" +
            "-fx-padding: 5;" +
            "-fx-cursor: hand;";
        
        cellule.setStyle(style);
        
        
        Label lblNumero = new Label(String.valueOf(date.getDayOfMonth()));
        lblNumero.setStyle(
            "-fx-text-fill: " + (estAujourdhui ? "#D4AF37" : "white") + ";" +
            "-fx-font-size: " + (estAujourdhui ? "16" : "14") + "px;" +
            "-fx-font-weight: bold;"
        );
        
        cellule.getChildren().add(lblNumero);
        
        
        if (aDesSeances) {
            List<Sceance> seances = seancesParJour.get(date);
            
            
            Label badge = new Label(seances.size() + " séance" + (seances.size() > 1 ? "s" : ""));
            badge.setStyle(
                "-fx-background-color: #D4AF37;" +
                "-fx-text-fill: #0D1B3D;" +
                "-fx-font-size: 9px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 2 6;" +
                "-fx-background-radius: 10;"
            );
            cellule.getChildren().add(badge);
            
            // Mini-aperçu des séances (max 2)
            int count = 0;
            for (Sceance seance : seances) {
                if (count >= 2) {
                    Label plus = new Label("...");
                    plus.setStyle(
                        "-fx-text-fill: rgba(255, 255, 255, 0.7);" +
                        "-fx-font-size: 10px;"
                    );
                    cellule.getChildren().add(plus);
                    break;
                }
                
                Label miniSeance = new Label(seance.getHorraire().debut().format(DateTimeFormatter.ofPattern("HH:mm")));
                miniSeance.setStyle(
                    "-fx-text-fill: rgba(212, 175, 55, 0.8);" +
                    "-fx-font-size: 9px;"
                );
                cellule.getChildren().add(miniSeance);
                count++;
            }
        }
        
        // Effet hover
        final String styleOriginal = style;
        cellule.setOnMouseEntered(e -> {
            cellule.setStyle(styleOriginal.replace(
                estAujourdhui ? "rgba(212, 175, 55, 0.3)" : "rgba(26, 39, 68, 0.2)",
                "rgba(212, 175, 55, 0.4)"
            ));
        });
        
        cellule.setOnMouseExited(e -> {
            cellule.setStyle(styleOriginal);
        });
        
        // Clic pour afficher les détails
        final LocalDate dateFinale = date;
        cellule.setOnMouseClicked(e -> {
            afficherDetailsJour(dateFinale);
        });
        
        // Ajouter à la grille
        gridCalendrier.add(cellule, col, row);
        GridPane.setHgrow(cellule, Priority.ALWAYS);
        GridPane.setVgrow(cellule, Priority.ALWAYS);
    }
    
    
    private void afficherDetailsJour(LocalDate date) {
        dateSelectionnee = date;
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE d MMMM yyyy", Locale.FRENCH);
        lblDateSelectionnee.setText(date.format(formatter));
        
        listeSeancesJour.getChildren().clear();
        
        if (seancesParJour.containsKey(date)) {
            List<Sceance> seances = seancesParJour.get(date);
            
            for (Sceance seance : seances) {
                VBox carteSeance = creerCarteSeance(seance);
                listeSeancesJour.getChildren().add(carteSeance);
            }
        } else {
            Label aucune = new Label("Aucune séance ce jour");
            aucune.setStyle(
                "-fx-text-fill: rgba(255, 255, 255, 0.5);" +
                "-fx-font-size: 12px;" +
                "-fx-font-style: italic;"
            );
            listeSeancesJour.getChildren().add(aucune);
        }
        
        
        panneauDetailsJour.setVisible(true);
        FadeTransition fade = new FadeTransition(Duration.millis(300), panneauDetailsJour);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();
        
        System.out.println(" Détails du jour: " + date);
    }
    
    
    private VBox creerCarteSeance(Sceance seance) {
        VBox carte = new VBox(8);
        carte.setStyle(
            "-fx-background-color: rgba(212, 175, 55, 0.15);" +
            "-fx-border-color: #D4AF37;" +
            "-fx-border-width: 1;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 12;"
        );
        
       
        Label titre = new Label(seance.getCoursId());
        titre.setStyle(
            "-fx-text-fill: #D4AF37;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: bold;"
        );
        
       
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        Label horaire = new Label("🕐 " + 
            seance.getHorraire().debut().format(timeFormatter) + " - " +
            seance.getHorraire().fin().format(timeFormatter) +
            " (" + seance.getHorraire().getDureeEnMinutes() + " min)");
        horaire.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 11px;"
        );
        
        
        Label salle = new Label("📍 " + seance.getSalle());
        salle.setStyle(
            "-fx-text-fill: rgba(255, 255, 255, 0.8);" +
            "-fx-font-size: 10px;"
        );
        
        
        Label formateur = new Label("👤 " + seance.getFormateurId());
        formateur.setStyle(
            "-fx-text-fill: rgba(255, 255, 255, 0.8);" +
            "-fx-font-size: 10px;"
        );
        
        carte.getChildren().addAll(titre, horaire, salle, formateur);
        
        return carte;
    }
    
    
    private void chargerDonneesTest() {
        try {
            emploiActuel = new EmploisDeTemps("EDT001", "Test");
            
            
            LocalDate debut = LocalDate.now().withDayOfMonth(1);
            
            for (int i = 0; i < 15; i++) {
                LocalDate jour = debut.plusDays(i * 2);
                
                LocalDateTime debut1 = jour.atTime(9, 0);
                LocalDateTime fin1 = jour.atTime(11, 0);
                Horraire horaire1 = new Horraire(debut1, fin1);
                Sceance seance1 = new Sceance(
                    "S" + (i * 2 + 1), 
                    "Cours " + (i + 1), 
                    "Formation Dev", 
                    horaire1, 
                    "Salle " + ((i % 3) + 1), 
                    "Formateur " + ((i % 2) + 1)
                );
                emploiActuel.ajouterSceance(seance1);
                
                
                if (!seancesParJour.containsKey(jour)) {
                    seancesParJour.put(jour, new ArrayList<>());
                }
                seancesParJour.get(jour).add(seance1);
                
               
                if (i % 3 == 0) {
                    LocalDateTime debut2 = jour.atTime(14, 0);
                    LocalDateTime fin2 = jour.atTime(17, 0);
                    Horraire horaire2 = new Horraire(debut2, fin2);
                    Sceance seance2 = new Sceance(
                        "S" + (i * 2 + 2), 
                        "TP " + (i + 1), 
                        "Formation Dev", 
                        horaire2, 
                        "Salle " + ((i % 3) + 1), 
                        "Formateur " + ((i % 2) + 1)
                    );
                    emploiActuel.ajouterSceance(seance2);
                    seancesParJour.get(jour).add(seance2);
                }
            }
            
            System.out.println(" Données test chargées: " + seancesParJour.size() + " jours avec séances");
            
        } catch (Exception e) {
            System.err.println(" Erreur chargement données: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
   
    @FXML
    private void moisPrecedent() {
        moisActuel = moisActuel.minusMonths(1);
        afficherCalendrier();
        System.out.println("◄ Mois précédent: " + moisActuel);
    }
    
    
    @FXML
    private void moisSuivant() {
        moisActuel = moisActuel.plusMonths(1);
        afficherCalendrier();
        System.out.println("► Mois suivant: " + moisActuel);
    }
    
    
    @FXML
    private void allerAujourdhui() {
        moisActuel = YearMonth.now();
        afficherCalendrier();
        System.out.println("📅 Retour au mois actuel");
    }
    
    
    @FXML
    private void fermerDetails() {
        FadeTransition fade = new FadeTransition(Duration.millis(200), panneauDetailsJour);
        fade.setFromValue(1);
        fade.setToValue(0);
        fade.setOnFinished(e -> panneauDetailsJour.setVisible(false));
        fade.play();
    }
    
    
    @FXML
    private void retourEmploisTemps() {
        try {
            System.out.println("← Retour à la vue Emplois du Temps");
            
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vieww/Dashboard.fxml"));
            Parent root = loader.load();
            
            
            Stage stage = (Stage) gridCalendrier.getScene().getWindow();
            Scene scene = new Scene(root);
            
            
            FadeTransition fade = new FadeTransition(Duration.millis(300), root);
            fade.setFromValue(0);
            fade.setToValue(1);
            fade.play();
            
            stage.setScene(scene);
            
        } catch (Exception e) {
            System.err.println("❌ Erreur retour: " + e.getMessage());
            e.printStackTrace();
        }
    }
}