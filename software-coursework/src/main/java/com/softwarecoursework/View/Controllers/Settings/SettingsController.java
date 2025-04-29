package com.softwarecoursework.View.Controllers.Settings;

import com.softwarecoursework.Model.Airport;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.View.Controllers.TopViewController;
import com.softwarecoursework.View.TopView;
import javafx.beans.binding.Bindings;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.text.Text;

import java.net.URL;

public class SettingsController {

    @FXML private VBox rootContainer;
    @FXML private Text compassTitle;
    @FXML private Text title;
    @FXML private Text compassDescription;
    @FXML private ImageView toggleImage;

    // To remember what is in the dropdowns
    private Runway selectedRunway;
    private Obstacle selectedObstacle;
    private Airport selectedAirport;

    private static boolean rotateBool = true;

    // 1 == pdf, 2 == docx
    private static int format = 1;

    public void initialize() {
        title.styleProperty().bind(
                Bindings.concat("-fx-font-size: ", rootContainer.widthProperty().divide(15).asString(), ";")
        );

        compassTitle.styleProperty().bind(
                Bindings.concat("-fx-font-size: ", rootContainer.widthProperty().divide(25).asString(), ";")
        );

        compassDescription.styleProperty().bind(
                Bindings.concat("-fx-font-size: ", rootContainer.widthProperty().divide(45).asString(), ";")
        );

        if (!rotateBool) {
          String path = "/Images/togglableFalse.png";
          URL imageUrl = getClass().getResource(path);
          if (imageUrl == null) {
            System.err.println("Could not load image: " + path);
            return;
          }
          toggleImage.setImage(new Image(imageUrl.toExternalForm()));
        }
        toggleImage.fitWidthProperty().bind(rootContainer.widthProperty().divide(5));
        toggleImage.fitHeightProperty().bind(rootContainer.heightProperty().divide(10));
    }

    // Back button is clicked so return to top view
    @FXML
    void backButtonClicked(ActionEvent event) {
        System.out.println("backButtonClicked");

        // Try load the top view scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/topView.fxml"));
            Parent root = loader.load();

            // To remember what is in the dropdowns
            TopViewController topViewController = loader.getController();
            topViewController.setSelectedAirport(selectedAirport);
            topViewController.setSelectedObstacle(selectedObstacle);
            topViewController.setSelectedRunway(selectedRunway);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root);

            stage.setTitle("Runway Management System");
            stage.setScene(scene);
            stage.setMinWidth(400);
            stage.setMinHeight(300);
            stage.setResizable(true);
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    // Runway settings button is clicked so open up runway settings
    @FXML
    void runwaySettingButtonClicked(ActionEvent event) {
        System.out.println("runwaySettingButtonClicked");

        // Try load the runway settings scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/runwayConfig.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root);

            stage.setTitle("Runway Management System - Runway Configuration");
            stage.setScene(scene);
            stage.setMinWidth(400);
            stage.setMinHeight(300);
            stage.setResizable(true);
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    // Airport settings button is clicked so open up airport settings
    @FXML
    void airportSettingButtonClicked(ActionEvent event) {
        System.out.println("airportSettingsButtonClicked");

        // Try load the airport settings scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/airportConfig.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root);

            stage.setTitle("Runway Management System - Airport Configuration");
            stage.setScene(scene);
            stage.setMinWidth(400);
            stage.setMinHeight(300);
            stage.setResizable(true);
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    // Obstacle settings button is clicked so open up obstacle settings
    @FXML
    void obstacleSettingButtonClicked(ActionEvent event) {
        System.out.println("obstacleSettingsButtonClicked");

        // Try load the obstacle settings scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/obstacleConfig.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root);

            stage.setTitle("Runway Management System - Obstacle Configuration");
            stage.setScene(scene);
            stage.setMinWidth(400);
            stage.setMinHeight(300);
            stage.setResizable(true);
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());

        }
    }

    public void setRotation (Boolean rotation) {
        this.rotateBool = rotation;
    }


  @FXML
  void rotateToggleClicked() {
    System.out.println("Toggle Clicked");
    System.out.println(toggleImage.getImage().getUrl());
    System.out.println(rotateBool);
    String path = rotateBool
        ? "/Images/togglableFalse.png"
        : "/Images/togglableTrue.png";
    rotateBool = !rotateBool;

    URL imageUrl = getClass().getResource(path);
    if (imageUrl == null) {
      System.err.println("Could not load image: " + path);
      return;
    }
    toggleImage.setImage(new Image(imageUrl.toExternalForm()));
    }

//    @FXML
//    void pdfAction(ActionEvent event) {
//        format = 1;
//    }
//
//    @FXML
//    void docxAction(ActionEvent event) {
//        format = 2;
//    }
//
//    public static int getFormat() {
//        return format;
//    }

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

    public static boolean getRotateBool() {
      return rotateBool;
    }

}
