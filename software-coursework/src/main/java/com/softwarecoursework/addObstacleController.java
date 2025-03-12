package com.softwarecoursework;

import com.softwarecoursework.Model.Obstacle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class addObstacleController {

    @FXML
    private TextField obstacleNameField;

    @FXML
    private TextField heightField;

    @FXML
    private TextField widthField;

    @FXML
    private TextField displacedThresholdField;

    @FXML
    void cancelButtonClicked(ActionEvent event) {
        closeWindow(event);
    }

    @FXML
    void okayButtonClicked(ActionEvent event) {
        System.out.println( obstacleNameField.getText() + "\n"  + heightField.getText() + "\n"  + widthField.getText() + "\n"  + displacedThresholdField.getText());
        try {
            Obstacle obstacle = new Obstacle(obstacleNameField.getText(), Integer.parseInt(heightField.getText()), Integer.parseInt(widthField.getText()), Integer.parseInt(displacedThresholdField.getText()));
        } catch (Exception e){
            System.err.println(e.getMessage());
        }

        closeWindow(event);
    }

    private void closeWindow(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

}
