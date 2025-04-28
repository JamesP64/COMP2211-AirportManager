package com.softwarecoursework.View.Controllers.Settings;

import com.softwarecoursework.Model.Airport;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.ObstacleList;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.softwarecoursework.Model.Runway;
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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.*;

public class ObstacleConfigController implements Initializable {

    // Reference to the obstacle data table
    @FXML
    private TableView<Obstacle> obstacleTable;

    @FXML
    private TableColumn<Obstacle, String> runway;

    @FXML
    private TableColumn<Obstacle, String> name;

    @FXML
    private TableColumn<Obstacle, Integer> height;

    @FXML
    private TableColumn<Obstacle, Integer> leftThresholdDist;

    @FXML
    private TableColumn<Obstacle, Integer> rightThresholdDist;

    @FXML
    private TableColumn<Obstacle, Integer> centrelineDist;

    private ObservableList<Obstacle> obstacleData = FXCollections.observableArrayList();

    private ObstacleList obstacleLst = ObstacleList.getInstance();

    //For the UI Design
    @FXML
    private VBox rootContainer;
    @FXML
    private Text title;
    @FXML
    private VBox backButton;
    //@FXML private VBox addObstacleButton;

    // Stages
    private Stage editObstacleStage;
    private Stage addObstacleStage;

    @FXML
    private Button findFileButton;
    @FXML
    private Button setExportButton;
    @FXML
    private TextField importFilePathField;
    @FXML
    private TextField exportDirPathField;

    // To remember what is in the dropdowns
    private Runway selectedRunway;
    private Obstacle selectedObstacle;
    private Airport selectedAirport;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Obstacle Configuration Initialized");

        obstacleTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Initialize the columns
        int numColumns = obstacleTable.getColumns().size();

        // Set the runway as the name rather than id
        runway.setCellValueFactory(data -> {
            Runway runway = data.getValue().getRunway();
            return new javafx.beans.property.SimpleStringProperty(runway != null ? runway.getName() : "N/A");
        });

        // Set the other values
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        name.prefWidthProperty().bind(rootContainer.widthProperty().multiply(1.0/numColumns));

        height.setCellValueFactory(new PropertyValueFactory<>("height"));
        height.prefWidthProperty().bind(rootContainer.widthProperty().multiply(1.0/numColumns));

        leftThresholdDist.setCellValueFactory(new PropertyValueFactory<>("leftThresholdDistance"));
        leftThresholdDist.prefWidthProperty().bind(rootContainer.widthProperty().multiply(1.0/numColumns));

        rightThresholdDist.setCellValueFactory(new PropertyValueFactory<>("rightThresholdDistance"));
        rightThresholdDist.prefWidthProperty().bind(rootContainer.widthProperty().multiply(1.0/numColumns));

        centrelineDist.setCellValueFactory(new PropertyValueFactory<>("centreLineDistance"));
        centrelineDist.prefWidthProperty().bind(rootContainer.widthProperty().multiply(1.0/numColumns));

        //UI Design
        title.styleProperty().bind(
                Bindings.concat("-fx-font-size: ", rootContainer.widthProperty().divide(23).asString(), ";")
        );

        backButton.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.15));
        backButton.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.15));


        loadObstacleData();
    }

    @FXML
    void backButtonClicked(ActionEvent event) {
        System.out.println("back button clicked");

        // Try load the settings scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/settings.fxml"));
            Parent root = loader.load();

            // To remember what is in the dropdowns
            SettingsController settingsController = loader.getController();
            settingsController.setSelectedAirport(selectedAirport);
            settingsController.setSelectedObstacle(selectedObstacle);
            settingsController.setSelectedRunway(selectedRunway);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root);

            stage.setTitle("Runway Management System - Settings");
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
    void addObstacleButtonClicked(ActionEvent event) {
        System.out.println("add obstacle button clicked");

        // Check there is no window already open
        if (addObstacleStage != null && addObstacleStage.isShowing()) {
            addObstacleStage.toFront();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/addObstacle.fxml"));
            Parent root = loader.load();
            var addObstacleControl = (AddObstacleController) loader.getController();
            addObstacleControl.setObstacleConfigController(this);
            addObstacleStage = new Stage();
            addObstacleStage.setTitle("Add Obstacle");
            Scene scene = new Scene(root);
            //stage.initModality(Modality.APPLICATION_MODAL);
            //stage.initStyle(StageStyle.TRANSPARENT);
            addObstacleStage.setResizable(false);
            addObstacleStage.setScene(scene);
            addObstacleStage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }

    @FXML
    void deleteObstacleButtonClicked(ActionEvent event) throws Exception {
        System.out.println("delete obstacle button clicked");

        Obstacle obstacle = obstacleTable.getSelectionModel().getSelectedItem();

        // Check there is a valid obstacle selected
        if (obstacle == null) {
            showAlert("Error: Please select an obstacle to delete!");
            return;
        }

        removeObstacle(obstacle);
    }

    @FXML
    void editObstacleButtonClicked(ActionEvent event) {
        System.out.println("edit obstacle button clicked");

        Obstacle obstacle = obstacleTable.getSelectionModel().getSelectedItem();

        // Check there is a valid obstacle selected
        if (obstacle == null) {
            showAlert("Error: Please select an obstacle to edit!");
            return;
        }

        // Check there is no window already open
        if (editObstacleStage != null && editObstacleStage.isShowing()) {
            editObstacleStage.toFront();
            return;
        }

        // Try edit it
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/editObstacle.fxml"));
            Parent root = loader.load();
            var editObstacleControl = (EditObstacleController) loader.getController();
            editObstacleControl.setObstacleConfigController(this);
            editObstacleControl.setObstacleToEdit(obstacle);
            editObstacleStage = new Stage();
            editObstacleStage.setTitle("Edit Obstacle");
            Scene scene = new Scene(root);
            editObstacleStage.setResizable(false);
            editObstacleStage.setScene(scene);
            editObstacleStage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }


    }

    private void loadObstacleData() {
        obstacleData.clear();
        obstacleData.addAll(obstacleLst.getObstacleList());
        obstacleTable.setItems(obstacleData);
    }

    private ObstacleList getObstacleList() throws Exception {
        return obstacleLst;
    }

    public void addObstacle(Obstacle obstacle) throws IOException {
        obstacleLst.addObstacle(obstacle);
        obstacleData.add(obstacle);
        obstacleTable.setItems(obstacleData);
    }

    public void removeObstacle(Obstacle obstacle) throws Exception {
        obstacleLst.removeObstacle(obstacle);
        obstacleData.remove(obstacle);
        obstacleTable.setItems(obstacleData);
    }

    // Edit the obstacle with new values
    public void editObstacle(Obstacle oldObstacle, Obstacle newObstacle) {
        Obstacle obstacle = obstacleLst.getObstacle(oldObstacle.getName());
        obstacle.changeVals(newObstacle);
        obstacleTable.refresh();
    }

    // Shows an alert message if there is an error
    protected void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


    @FXML
    private void handleFindFile(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select XML File to Import");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("XML Files", "*.xml"));
        File selectedFile = fileChooser.showOpenDialog(null);
        ObservableList<Obstacle> oldList = FXCollections.observableArrayList(obstacleLst.getObstacleList());

        if (selectedFile != null) {
            importFilePathField.setText(selectedFile.getAbsolutePath());
            try {
                List<Obstacle> importedObstacles = new ArrayList<>();
                List<Runway> dummyRunways = new ArrayList<>(); // Do not import runway data
                ImportExportUtils.importObstaclesAndRunways(selectedFile, importedObstacles, dummyRunways);

                // Update obstacle list
                obstacleLst.getObstacleList().clear();
                for (Obstacle ob : importedObstacles){
                    obstacleLst.addObstacle(ob);
                }

                // Refresh table
                loadObstacleData();
                showSuccessAlert("Successfully imported " + importedObstacles.size() + " obstacle records!");
                obstacleTable.refresh();
            } catch (Exception e) {
                showErrorAlert("Import failed: " + e.getMessage());
                obstacleLst.getObstacleList().clear();
                obstacleLst.getObstacleList().setAll(oldList);
                loadObstacleData();
                obstacleTable.refresh();
            }
        }
    }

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
            ImportExportUtils.exportObstacles(obstacleLst.getObstacleList());
            showSuccessAlert("Successfully exported obstacle data!");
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
