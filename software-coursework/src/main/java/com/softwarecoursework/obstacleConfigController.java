package com.softwarecoursework;

import com.softwarecoursework.Model.Obstacle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class obstacleConfigController {

    // Reference to the obstacle data table
    @FXML
    private TableView<Obstacle> obstacleTable;

    @FXML
    private TableColumn<Obstacle, String> name;

    @FXML
    private TableColumn<Obstacle, Integer> height;

    @FXML
    private TableColumn<Obstacle, Integer> width;

    @FXML
    private TableColumn<Obstacle, Integer> displaceThresh;

    @FXML
    void backButtonClicked(ActionEvent event) {
        System.out.println("back button clicked");

        // Try load the settings scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/settings.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    void addObstacleButtonClicked(ActionEvent event) {
        System.out.println("add obstacle button clicked");

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/addObstacle.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Add Obstacle");
            Scene scene = new Scene(root);
            //stage.initModality(Modality.APPLICATION_MODAL);
            //stage.initStyle(StageStyle.TRANSPARENT);
            //stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }

}
