package com.softwarecoursework;

import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.ObstacleList;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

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
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class ObstacleConfigController implements Initializable {

    // Reference to the obstacle data table
    @FXML
    private TableView<Obstacle> obstacleTable;

    @FXML
    private TableColumn<Obstacle, String> name;

    @FXML
    private TableColumn<Obstacle, Integer> height;

    @FXML
    private TableColumn<Obstacle, Integer> leftThresholdDist;

    @FXML
    private TableColumn<Obstacle, Integer> rightThresholdDist;

    private ObservableList<Obstacle> obstacleData = FXCollections.observableArrayList();

    private ObstacleList obstacleLst = ObstacleList.getInstance();

    //For the UI Design
    @FXML private VBox rootContainer;
    @FXML private Text title;
    @FXML private VBox backButton;
    //@FXML private VBox addObstacleButton;

    // Stages
    private Stage editObstacleStage;
    private Stage addObstacleStage;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Obstacle Configuration Initialized");
        // Initialize the columns

        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        name.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.24));

        height.setCellValueFactory(new PropertyValueFactory<>("height"));
        height.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.24));

        leftThresholdDist.setCellValueFactory(new PropertyValueFactory<>("leftThresholdDistance"));
        leftThresholdDist.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.24));

        rightThresholdDist.setCellValueFactory(new PropertyValueFactory<>("rightThresholdDistance"));
        rightThresholdDist.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.24));

        //UI Design
        title.styleProperty().bind(
                Bindings.concat("-fx-font-size: ", rootContainer.widthProperty().divide(23).asString(), ";")
        );

        backButton.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.15));
        backButton.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.15));

        //addObstacleButton.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.85));
        //addObstacleButton.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.15));

        loadObstacleData();
    }

    @FXML
    void backButtonClicked(ActionEvent event) {
        System.out.println("back button clicked");

        // Try load the settings scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/settings.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Parent root = loader.load();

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
    void addObstacleButtonClicked(ActionEvent event) {
        System.out.println("add obstacle button clicked");

        // Check there is no window already open
        if (addObstacleStage != null && addObstacleStage.isShowing()) {
            addObstacleStage.toFront();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/addObstacle.fxml"));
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
    void deleteObstacleButtonClicked(ActionEvent event) {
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/editObstacle.fxml"));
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

    public void addObstacle(Obstacle obstacle) {
        obstacleLst.addObstacle(obstacle);
        obstacleData.add(obstacle);
        obstacleTable.setItems(obstacleData);
    }

    public void removeObstacle(Obstacle obstacle) {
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

}
