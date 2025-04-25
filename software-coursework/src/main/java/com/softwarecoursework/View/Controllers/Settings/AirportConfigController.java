package com.softwarecoursework.View.Controllers.Settings;

import com.softwarecoursework.Model.*;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.softwarecoursework.Utils.ImportExportUtils;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class AirportConfigController implements Initializable {


    // Flatten the data
    ObservableList<Airport> flattenedData = FXCollections.observableArrayList();
    //For the Table
    @FXML
    private TableView<Airport> airportTV;
    @FXML
    private TableColumn<Airport, String> airportTC;
    @FXML
    private TableColumn<Airport, String> cityTC;
    @FXML
    private TableColumn<Airport, Double> latitudeTC;
    @FXML
    private TableColumn<Airport, Double> longitudeTC;

    //For the UI Design
    @FXML
    private VBox rootContainer;
    @FXML
    private Text title;
    @FXML
    private VBox backButton;
    @FXML
    //private VBox addRunwayButton;
    private final AirportList airportList = AirportList.getInstance();

    // Stages
    private Stage editRunwayStage;
    @FXML
    private Button findFileButton;
    @FXML
    private Button setExportButton;
    @FXML
    private TextField importFilePathField;
    @FXML
    private TextField exportDirPathField;
    @FXML
    private Button exportButton;

    // To remember what is in the dropdowns
    private Runway selectedRunway;
    private Obstacle selectedObstacle;
    private Airport selectedAirport;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Airport Configuration Settings Initialized");

        // Initialize the columns
        airportTC.setCellValueFactory(cellData -> cellData.getValue().airportNameProperty());
        airportTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.25));

        cityTC.setCellValueFactory(cellData -> cellData.getValue().cityProperty());
        cityTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.25));

        latitudeTC.setCellValueFactory(cellData -> cellData.getValue().latitudeProperty().asObject());
        latitudeTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.25));

        longitudeTC.setCellValueFactory(cellData -> cellData.getValue().longitudeProperty().asObject());
        longitudeTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.25));


        //UI Design
        title.styleProperty().bind(
                Bindings.concat("-fx-font-size: ", rootContainer.widthProperty().divide(23).asString(),
                        ";"));

        backButton.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.15));
        backButton.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.15));

        //addRunwayButton.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.85));
        //addRunwayButton.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.15));

        loadAirportData();
    }

    @FXML
    void backButtonClicked(ActionEvent event) {
        System.out.println("back button clicked");

        // Try load the settings scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/settings.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Parent root = loader.load();

            // To remember what is in the dropdowns
            SettingsController settingsController = loader.getController();
            settingsController.setSelectedAirport(selectedAirport);
            settingsController.setSelectedObstacle(selectedObstacle);
            settingsController.setSelectedRunway(selectedRunway);

            stage.setTitle("Runway Management System - Settings");
            Scene scene = new Scene(root, 1100, 700);

            stage.setScene(scene);
            stage.setMinWidth(400);
            stage.setMinHeight(300);
            stage.setResizable(true);
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    void addAirportButtonClicked(ActionEvent event) {
        System.out.println("add runway button clicked");

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/addAirport.fxml"));
            Parent root = loader.load();
            var addRunwayControl = (AddAirportController) loader.getController();
            addRunwayControl.setAiportConfigController(this);
            Stage stage = new Stage();
            stage.setTitle("Add Runway");
            Scene scene = new Scene(root);
            //stage.initModality(Modality.APPLICATION_MODAL);
            //stage.initStyle(StageStyle.TRANSPARENT);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    void deleteAirportButtonClicked(ActionEvent event) throws Exception {
        System.out.println("delete airport button clicked");

        Airport airport = airportTV.getSelectionModel().getSelectedItem();

        // Check this airport is valid
        if (airport == null) {
            showAlert("Error: Please select an airport to delete!");
            return;
        }

        removeAirport(airport);
    }

    @FXML
    void editAirportButtonClicked(ActionEvent event) {
        System.out.println("edit airport button clicked");

        Airport airport = airportTV.getSelectionModel().getSelectedItem();

        // Check this airport is valid
        if (airport == null) {
            showAlert("Error: Please select an airport to edit!");
            return;
        }

        // Try edit it
        try {

            // Check there is no window already open
            if (editRunwayStage != null && editRunwayStage.isShowing()) {
                editRunwayStage.toFront();
                return;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/editAirport.fxml"));
            Parent root = loader.load();
            var editRunwayControl = (EditAirportController) loader.getController();
            editRunwayControl.setAiportConfigController(this);
            editRunwayControl.setAirportToEdit(airport);
            editRunwayStage = new Stage();
            editRunwayStage.setTitle("Edit Airport");
            Scene scene = new Scene(root);
            editRunwayStage.setResizable(false);
            editRunwayStage.setScene(scene);
            editRunwayStage.show();
        } catch (Exception e) {
            showAlert(e.getMessage());
            System.err.println("Error: " + e.getMessage() + "\n AirportConfigController.class editAirportButtonClicked");
        }


    }


    private void loadAirportData() {
        System.out.println("Loading airport data");
        flattenedData.clear();

        for (Airport airport : airportList.getAirports()) {

            // Check if airport is null
            if (airport == null) {
                showAlert("Error: Imported airport data is incomplete!");
                return;
            }

            flattenedData.add(airport);
        }

        // Force set table data source
        airportTV.setItems(flattenedData);
    }


    public void addAirport(Airport airport) throws IOException {
        airportList.addAirport(airport);
        flattenedData.add(airport);

        // Display runways
        airportTV.setItems(flattenedData);

    }

    // Remove an airport
    public void removeAirport(Airport airport) throws Exception {
        airportList.removeAirport(airport);
        flattenedData.remove(airport);
        airportTV.setItems(flattenedData);
    }

    // Edit the airport with new values
    public void editAirport(Airport oldAirport, Airport newAirport) throws Exception{
        System.out.println("Editing " + oldAirport.getName() + " to " + newAirport.getName());
        Airport airport = airportList.getAirport(oldAirport.getName());
        airport.changeVals(newAirport);
        airportTV.refresh();
    }

    // Shows an alert message if there is an error
    protected void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


    // Handle "Find File" button click event
    @FXML
    private void handleFindFile(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select XML File to Import");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("XML Files", "*.xml"));
        File selectedFile = fileChooser.showOpenDialog(null);
        ObservableList<Airport> oldList = FXCollections.observableArrayList(airportList.getAirports());

        if (selectedFile != null) {
            importFilePathField.setText(selectedFile.getAbsolutePath());
            try {
                // Clear old data and import new data
                List<Airport> importedAirports = new ArrayList<>();
                ImportExportUtils.importEverything(
                        selectedFile,
                        new ArrayList<>(), // Pass an empty list if obstacles are not being imported
                        new ArrayList<>(),
                        importedAirports
                );

                // Update the AirportList instance
                airportList.getAirports().clear();
                for (Airport ap : importedAirports) {
                    airportList.addAirport(ap);
                }
                // Force refresh the table
                loadAirportData();
                airportTV.refresh(); // Explicitly refresh the table view

                showSuccessAlert("Successfully imported " + importedAirports.size() + " airport records!");
            } catch (Exception e) {
                System.out.println("Failed Import");
                showErrorAlert("Import failed: " + e.getMessage());
                airportList.getAirports().clear();
                airportList.getAirports().setAll(oldList);
                loadAirportData();
                airportTV.refresh();
            }
        }
    }

    // Handle the "Set Export Location" button click event
    @FXML
    private void handleSetExport(ActionEvent event) {
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Select Export Directory");
        File selectedDir = directoryChooser.showDialog(null);

        if (selectedDir != null) {
            exportDirPathField.setText(selectedDir.getAbsolutePath());
            ImportExportUtils.setExportDirectory(selectedDir.getAbsolutePath());
        }
    }

    @FXML
    private void handleExport(ActionEvent event) {
        try {
            // Call a utility class to export data
            ImportExportUtils.exportAirports(airportList.getAirports());
            showSuccessAlert("Export completed successfully!");
        } catch (Exception e) {
            showErrorAlert("Export failed: " + e.getMessage());
        }
    }

    // Display success message
    protected void showSuccessAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Display error message
    protected void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    //--------------------------------------------------------------------------------------------------------------
    // Setters

    public void setSelectedAirport(Airport _airport) {
        this.selectedAirport = _airport;
    }

    public void setSelectedRunway(Runway _runway) {
        this.selectedRunway = _runway;
    }

    public void setSelectedObstacle(Obstacle _obstacle) {
        this.selectedObstacle = _obstacle;
    }
}
