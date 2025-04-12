package com.softwarecoursework.View.Controllers;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.Model.RunwayList;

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
    ObservableList<DirectedRunway> flattenedData = FXCollections.observableArrayList();
    //For the Table
    @FXML
    private TableView<DirectedRunway> airportTV;
    @FXML
    private TableColumn<DirectedRunway, String> airportTC;
    @FXML
    private TableColumn<DirectedRunway, String> runwayNameTC;
    @FXML
    private TableColumn<DirectedRunway, Integer> runwayNoTC;
    @FXML
    private TableColumn<DirectedRunway, String> runwayLetterTC;
    @FXML
    private TableColumn<DirectedRunway, Integer> toraTC;
    @FXML
    private TableColumn<DirectedRunway, Integer> todaTC;
    @FXML
    private TableColumn<DirectedRunway, Integer> asdaTC;
    @FXML
    private TableColumn<DirectedRunway, Integer> ldaTC;
    @FXML
    private TableColumn<DirectedRunway, Integer> displacedThreshTC;
    @FXML
    private TableColumn<DirectedRunway, Integer> stopwayTC;
    @FXML
    private TableColumn<DirectedRunway, Integer> clearwayTC;
    //For the UI Design
    @FXML
    private VBox rootContainer;
    @FXML
    private Text title;
    @FXML
    private VBox backButton;
    @FXML
    //private VBox addRunwayButton;
    private final RunwayList runwayLst = RunwayList.getInstance();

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
    private String selectedAirport;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Airport Configuration Settings Initialized");

        // Initialize the columns
        airportTC.setCellValueFactory(cellData -> cellData.getValue().airportNameProperty());
        airportTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

        runwayNameTC.setCellValueFactory(cellData -> cellData.getValue().runwayNameProperty());
        runwayNameTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

        runwayNoTC.setCellValueFactory(cellData -> cellData.getValue().runwayNumProperty().asObject());
        runwayNoTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

        runwayLetterTC.setCellValueFactory(cellData -> cellData.getValue().runwayLetProperty());
        runwayNameTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

        toraTC.setCellValueFactory(cellData -> cellData.getValue().toraProperty().asObject());
        toraTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

        todaTC.setCellValueFactory(cellData -> cellData.getValue().todaProperty().asObject());
        todaTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

        asdaTC.setCellValueFactory(cellData -> cellData.getValue().asdaProperty().asObject());
        asdaTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

        ldaTC.setCellValueFactory(cellData -> cellData.getValue().ldaProperty().asObject());
        ldaTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

        displacedThreshTC.setCellValueFactory(
                cellData -> cellData.getValue().displaceThreshProperty().asObject());
        displacedThreshTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

        stopwayTC.setCellValueFactory(cellData -> cellData.getValue().stopwayProperty().asObject());
        stopwayTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

        clearwayTC.setCellValueFactory(cellData -> cellData.getValue().clearwayProperty().asObject());
        clearwayTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

        //UI Design
        title.styleProperty().bind(
                Bindings.concat("-fx-font-size: ", rootContainer.widthProperty().divide(23).asString(),
                        ";"));

        backButton.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.15));
        backButton.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.15));

        //addRunwayButton.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.85));
        //addRunwayButton.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.15));

        loadRunwayData();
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
    void addRunwayButtonClicked(ActionEvent event) {
        System.out.println("add runway button clicked");

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/addRunway.fxml"));
            Parent root = loader.load();
            var addRunwayControl = (AddRunwayController) loader.getController();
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
    void deleteRunwayButtonClicked(ActionEvent event) {
        System.out.println("delete runway button clicked");

        DirectedRunway runway1 = airportTV.getSelectionModel().getSelectedItem();

        // Check this directed runway is valid
        if (runway1 == null) {
            showAlert("Error: Please select a runway to delete!");
            return;
        }

        DirectedRunway runway2 = runway1.getOtherRunway();

        // Check the other runway is valid
        if (runway2 == null) {
            showAlert("Error: Runway doesn't have other runway!");
            return;
        }

        removeRunway(runway1,runway2);
    }

    @FXML
    void editRunwayButtonClicked(ActionEvent event) {
        System.out.println("edit runway button clicked");

        DirectedRunway runway1 = airportTV.getSelectionModel().getSelectedItem();

        // Check this directed runway is valid
        if (runway1 == null) {
            showAlert("Error: Please select a runway to edit!");
            return;
        }

        DirectedRunway runway2 = runway1.getOtherRunway();

        // Check the other runway is valid
        if (runway2 == null) {
            showAlert("Error: Runway doesn't have other runway!");
            return;
        }



        // Try edit it
        try {
            Runway runway;

            // Set runway correctly
            if (runway1.getRunwayNum() < runway2.getRunwayNum())
                runway = new Runway(runway1, runway2);
            else
                runway = new Runway(runway2, runway1);

            // Check the physical runway is valid
            if (runway == null) {
                showAlert("Error: Runway attempt failed!");
                return;
            }

            // Check there is no window already open
            if (editRunwayStage != null && editRunwayStage.isShowing()) {
                editRunwayStage.toFront();
                return;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/editRunway.fxml"));
            Parent root = loader.load();
            var editRunwayControl = (EditRunwayController) loader.getController();
            editRunwayControl.setAiportConfigController(this);
            editRunwayControl.setRunwayToEdit(runway);
            editRunwayStage = new Stage();
            editRunwayStage.setTitle("Edit Runway");
            Scene scene = new Scene(root);
            editRunwayStage.setResizable(false);
            editRunwayStage.setScene(scene);
            editRunwayStage.show();
        } catch (Exception e) {
            showAlert(e.getMessage());
            System.err.println("Error: " + e.getMessage() + "\n AirportConfigController.class editRunwayButtonClicked");
        }


    }


    private void loadRunwayData() {
        System.out.println("Loading runway data");
        flattenedData.clear();

        for (Runway runway : runwayLst.getRunways()) {
            // Check if LeftRunway and RightRunway are null
            if (runway.getLeftRunway() == null || runway.getRightRunway() == null) {
                showAlert("Error: Imported runway data is incomplete!");
                return;
            }

            // Add left runway
            DirectedRunway left = runway.getLeftRunway();
            flattenedData.add(left);

            // Add right runway
            DirectedRunway right = runway.getRightRunway();
            flattenedData.add(right);
        }

        // Force set table data source
        airportTV.setItems(flattenedData);
    }

    public void addRunway(Runway runway) throws IOException {
        runwayLst.addRunway(runway);
        // add left runway to list of all runways
        DirectedRunway left = runway.getLeftRunway();
        flattenedData.add(left);
        // Add right runway to list of all runways
        DirectedRunway right = runway.getRightRunway();
        flattenedData.add(right);
        // display runways
        airportTV.setItems(flattenedData);

    }

    public void removeRunway(DirectedRunway runway1,DirectedRunway runway2) {
        runwayLst.removeRunwaywithDirected(runway1);
        flattenedData.remove(runway1);
        flattenedData.remove(runway2);
        airportTV.setItems(flattenedData);
    }

    // Edit the runway with new values
    public void editRunway(Runway oldRunway, Runway newRunway) throws Exception{
        System.out.println("Editing " + oldRunway.getName() + " to " + newRunway.getName());
        Runway runway = runwayLst.getRunway(oldRunway.getName());
        System.out.println(runway.getName());
        for (Runway runwayElement : runwayLst.getRunways()) {
            if (!(runwayElement.getName().equals(oldRunway.getName()) || runwayElement.getReverseName().equals(oldRunway.getName()))) {
                if (runwayElement.getName().equals(newRunway.getName()) || runwayElement.getReverseName().equals(newRunway.getName())) {
                    System.out.println(runwayElement.getName() + "  " + newRunway.getName());
                    throw new IOException("Runway already exists: " + runwayElement.getName());
                }
            }
        }
        runway.setName(newRunway.getName());

        // Update the existing DirectedRunway entries in-place
        for (DirectedRunway dr : flattenedData) {
            if (dr.equals(runway.getLeftRunway())) {
                dr.changeVals(newRunway.getLeftRunway());  // Assuming changeVals exists
            }
            if (dr.equals(runway.getRightRunway())) {
                dr.changeVals(newRunway.getRightRunway());
            }
        }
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
        ObservableList<Runway> oldList = FXCollections.observableArrayList(runwayLst.getRunways());

        if (selectedFile != null) {
            importFilePathField.setText(selectedFile.getAbsolutePath());
            try {
                // Clear old data and import new data
                List<Runway> importedRunways = new ArrayList<>();
                ImportExportUtils.importObstaclesAndRunways(
                        selectedFile,
                        new ArrayList<>(), // Pass an empty list if obstacles are not being imported
                        importedRunways
                );

                // Update the RunwayList instance
                runwayLst.getRunways().clear();
                for (Runway rw : importedRunways) {
                    runwayLst.addRunway(rw);
                }
                // Force refresh the table
                loadRunwayData();
                airportTV.refresh(); // Explicitly refresh the table view

                showSuccessAlert("Successfully imported " + importedRunways.size() + " runway records!");
            } catch (Exception e) {
                System.out.println("Failed Import");
                showErrorAlert("Import failed: " + e.getMessage());
                runwayLst.getRunways().clear();
                runwayLst.getRunways().setAll(oldList);
                loadRunwayData();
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
            ImportExportUtils.exportRunways(runwayLst.getRunways());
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

    public void setSelectedAirport(String _airport) {
        this.selectedAirport = _airport;
    }

    public void setSelectedRunway(Runway _runway) {
        this.selectedRunway = _runway;
    }

    public void setSelectedObstacle(Obstacle _obstacle) {
        this.selectedObstacle = _obstacle;
    }
}
