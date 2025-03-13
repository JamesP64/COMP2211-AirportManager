package com.softwarecoursework;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuButton;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;


public class TopViewController implements Initializable {

    @FXML
    private MenuButton viewDropdown;
    @FXML
    private MenuButton aiportDropdown;
    @FXML
    private MenuButton runwayDropdown;
    @FXML
    private MenuButton obstacleDropdown;
    @FXML
    private MenuButton parameterDropdown;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


    }

    @FXML
    void calculateButtonPressed(ActionEvent event) {
      System.out.println("calculate button pressed");

    }

    @FXML
    void helpButtonClicked(ActionEvent event) {
        System.out.println("helpButtonClicked");
    }

    @FXML
    void settingsButtonClicked(ActionEvent event) {
        System.out.println("settingsButtonClicked");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/settings.fxml"));
            Parent topView = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(topView));

            //CSS Stylesheet
            topView.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());

            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }


    }


}
