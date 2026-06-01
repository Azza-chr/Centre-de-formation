package Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class StatistiquesController implements Initializable {

    @FXML
    private Button btnRetour;

    @FXML
    private Button btnRevenus;

    @FXML
    private Button btnDepenses;

    @FXML
    private Button btnStatistiques;

    @FXML
    private Label lblTotalRevenus;

    @FXML
    private Label lblTotalDepenses;

    @FXML
    private Label lblSolde;

    @FXML
    private Label lblEvolutionRevenus;

    @FXML
    private Label lblEvolutionDepenses;

    @FXML
    private Label lblEtatSolde;

    @FXML
    private LineChart<String, Number> lineChartEvolution;

    @FXML
    private BarChart<String, Number> barChartComparaison;

    @FXML
    private PieChart pieChartDepenses;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Charger les statistiques
        loadStatistics();
        
        // Charger les graphiques
        loadLineChart();
        loadBarChart();
        loadPieChart();
    }

    private void loadStatistics() {
        // Simuler des calculs de statistiques
        double totalRevenus = 45000;
        double totalDepenses = 40500;
        double solde = totalRevenus - totalDepenses;
        
        // Mettre à jour les labels
        if (lblTotalRevenus != null) {
            lblTotalRevenus.setText(String.format("%.0f DT", totalRevenus));
        }
        
        if (lblTotalDepenses != null) {
            lblTotalDepenses.setText(String.format("%.0f DT", totalDepenses));
        }
        
        if (lblSolde != null) {
            lblSolde.setText(String.format("%.0f DT", solde));
        }
        
        if (lblEvolutionRevenus != null) {
            lblEvolutionRevenus.setText("↑ +12% ce mois");
        }
        
        if (lblEvolutionDepenses != null) {
            lblEvolutionDepenses.setText("↑ +8% ce mois");
        }
        
        if (lblEtatSolde != null) {
            lblEtatSolde.setText("✓ Positif");
        }
    }

    private void loadLineChart() {
        if (lineChartEvolution == null) return;

        lineChartEvolution.setTitle("Évolution Mensuelle");
        lineChartEvolution.setAnimated(true);

        // Série Revenus
        XYChart.Series<String, Number> seriesRevenus = new XYChart.Series<>();
        seriesRevenus.setName("Revenus");
        seriesRevenus.getData().add(new XYChart.Data<>("Jan", 42000));
        seriesRevenus.getData().add(new XYChart.Data<>("Fév", 44000));
        seriesRevenus.getData().add(new XYChart.Data<>("Mar", 45000));
        seriesRevenus.getData().add(new XYChart.Data<>("Avr", 43500));
        seriesRevenus.getData().add(new XYChart.Data<>("Mai", 46000));
        seriesRevenus.getData().add(new XYChart.Data<>("Juin", 47500));

        // Série Dépenses
        XYChart.Series<String, Number> seriesDepenses = new XYChart.Series<>();
        seriesDepenses.setName("Dépenses");
        seriesDepenses.getData().add(new XYChart.Data<>("Jan", 38500));
        seriesDepenses.getData().add(new XYChart.Data<>("Fév", 40000));
        seriesDepenses.getData().add(new XYChart.Data<>("Mar", 40500));
        seriesDepenses.getData().add(new XYChart.Data<>("Avr", 39000));
        seriesDepenses.getData().add(new XYChart.Data<>("Mai", 41500));
        seriesDepenses.getData().add(new XYChart.Data<>("Juin", 42000));

        lineChartEvolution.getData().addAll(seriesRevenus, seriesDepenses);
    }

    private void loadBarChart() {
        if (barChartComparaison == null) return;

        barChartComparaison.setTitle("Comparaison Trimestrielle");
        barChartComparaison.setAnimated(true);

        // Série Revenus
        XYChart.Series<String, Number> seriesRevenus = new XYChart.Series<>();
        seriesRevenus.setName("Revenus");
        seriesRevenus.getData().add(new XYChart.Data<>("T1", 131000));
        seriesRevenus.getData().add(new XYChart.Data<>("T2", 137000));
        seriesRevenus.getData().add(new XYChart.Data<>("T3", 145000));
        seriesRevenus.getData().add(new XYChart.Data<>("T4", 152000));

        // Série Dépenses
        XYChart.Series<String, Number> seriesDepenses = new XYChart.Series<>();
        seriesDepenses.setName("Dépenses");
        seriesDepenses.getData().add(new XYChart.Data<>("T1", 119000));
        seriesDepenses.getData().add(new XYChart.Data<>("T2", 122500));
        seriesDepenses.getData().add(new XYChart.Data<>("T3", 128000));
        seriesDepenses.getData().add(new XYChart.Data<>("T4", 135000));

        barChartComparaison.getData().addAll(seriesRevenus, seriesDepenses);
    }

    private void loadPieChart() {
        if (pieChartDepenses == null) return;

        pieChartDepenses.setTitle("Répartition des Dépenses");
        pieChartDepenses.setAnimated(true);

        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
            new PieChart.Data("Salaires (37%)", 15000),
            new PieChart.Data("Fournitures (6%)", 2500),
            new PieChart.Data("Maintenance (8%)", 3200),
            new PieChart.Data("Électricité (4%)", 1800),
            new PieChart.Data("Transport (11%)", 4500),
            new PieChart.Data("Autres (34%)", 13500)
        );

        pieChartDepenses.setData(pieChartData);
        pieChartDepenses.setLegendVisible(true);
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
                System.out.println("Vérifiez que le fichier existe dans le dossier View/");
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
}