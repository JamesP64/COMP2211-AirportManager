package com.softwarecoursework;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class obstacleConfigController {

    @FXML
    void backButtonClicked(ActionEvent event) {
        System.out.println("back button clicked");

        // Try load the settings scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/settings.fxml"));
            Parent topView = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(topView));
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

}
