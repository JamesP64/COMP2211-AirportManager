package com.softwarecoursework;

import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.ObstacleList;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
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

  private static ObservableList<Obstacle> obstacleData = FXCollections.observableArrayList();

  private static ObstacleList obstacleList;

  {
    try { //Predefined list of obstacles
      obstacleList = new ObstacleList(new ArrayList<>(List.of(
          new Obstacle("o1", 12, -50, 3646),
          new Obstacle("o2", 25, 500, 2853),
          new Obstacle("o3", 15, 3203, 150),
          new Obstacle("o4", 20, 3546, 50)
      )));
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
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
  void addObstacleButtonClicked(ActionEvent event) {
    System.out.println("add obstacle button clicked");

    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/addObstacle.fxml"));
      Parent root = loader.load();
      var addObstacleControl = (AddObstacleController) loader.getController();
      addObstacleControl.setObstacleConfigController(this);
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

  @Override
  public void initialize(URL url, ResourceBundle resourceBundle) {
    // Initialize the columns
    name.setCellValueFactory(new PropertyValueFactory<>("name"));
    height.setCellValueFactory(new PropertyValueFactory<>("height"));
    leftThresholdDist.setCellValueFactory(new PropertyValueFactory<>("leftThresholdDistance"));
    rightThresholdDist.setCellValueFactory(new PropertyValueFactory<>("rightThresholdDistance"));

    try {
      // Load the obstacle data
      loadObstacleData();
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  private void loadObstacleData() throws Exception {
    ObstacleList obstacleList = getObstacleList();
    obstacleData.clear();
    obstacleData.addAll(obstacleList.getObstacleList());
    obstacleTable.setItems(obstacleData);
  }

  private ObstacleList getObstacleList() throws Exception {
    return obstacleList;
  }

  public void addObstacle(Obstacle obstacle) {
    obstacleList.addObstacle(obstacle);
    obstacleData.add(obstacle);
    obstacleTable.setItems(obstacleData);
  }

  public void removeObstacle(Obstacle obstacle) {
    obstacleList.removeObstacle(obstacle);
    obstacleData.remove(obstacle);
    obstacleTable.setItems(obstacleData);
  }

}
