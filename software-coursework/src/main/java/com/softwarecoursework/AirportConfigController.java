package com.softwarecoursework;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AirportConfigController implements Initializable {

  @Override
  public void initialize(URL url, ResourceBundle resourceBundle) {

  }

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
  void addRunwayButtonClicked(ActionEvent event) {
    System.out.println("add runway button clicked");

    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/addRunway.fxml"));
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
