package com.softwarecoursework;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.Model.RunwayList;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.property.StringProperty;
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
import javafx.stage.Stage;

public class AirportConfigController implements Initializable {



  @FXML
  private TableView<DirectedRunway> airportTV;
  @FXML
  private TableColumn<Runway, String> airportTC;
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

  private RunwayList runwayLst = RunwayList.getInstance();
  // Flatten the data
  ObservableList<DirectedRunway> flattenedData = FXCollections.observableArrayList();

  @Override
  public void initialize(URL url, ResourceBundle resourceBundle) {
    System.out.println("Airport Configuration Settings Initialized");

    // Initialize the columns
    runwayNameTC.setCellValueFactory(cellData -> cellData.getValue().runwayNameProperty());
    runwayNoTC.setCellValueFactory(cellData -> cellData.getValue().runwayNumProperty().asObject());
    runwayLetterTC.setCellValueFactory(cellData -> cellData.getValue().runwayLetProperty());
    toraTC.setCellValueFactory(cellData -> cellData.getValue().toraProperty().asObject());
    todaTC.setCellValueFactory(cellData -> cellData.getValue().todaProperty().asObject());
    asdaTC.setCellValueFactory(cellData -> cellData.getValue().asdaProperty().asObject());
    ldaTC.setCellValueFactory(cellData -> cellData.getValue().ldaProperty().asObject());
    displacedThreshTC.setCellValueFactory(cellData -> cellData.getValue().displaceThreshProperty().asObject());
    stopwayTC.setCellValueFactory(cellData -> cellData.getValue().stopwayProperty().asObject());
    clearwayTC.setCellValueFactory(cellData -> cellData.getValue().clearwayProperty().asObject());

    loadRunwayData();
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
      var addRunwayControl = (AddRunwayController) loader.getController();
      addRunwayControl.setAiportConfigController(this);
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

  private void loadRunwayData(){
    flattenedData.clear();
    for (Runway runway : runwayLst.getRunways()) {
      // Add left runway
      DirectedRunway left = runway.getLeftRunway();
      left.setRunwayName(runway.getName() + " (Left)");
      flattenedData.add(left);

      // Add right runway
      DirectedRunway right = runway.getRightRunway();
      right.setRunwayName(runway.getName() + " (Right)");
      flattenedData.add(right);
    }
    // Populate the table with the flattened data
    airportTV.setItems(flattenedData);
  }

  public void addRunway(Runway runway) {
    runwayLst.addRunway(runway);
    flattenedData.add(runway.getLeftRunway());
    flattenedData.add(runway.getRightRunway());
    airportTV.setItems(flattenedData);

  }

  public void removeRunway(Runway runway) {
    runwayLst.removeRunway(runway);
    flattenedData.remove(runway.getLeftRunway());
    flattenedData.remove(runway.getRightRunway());
    airportTV.setItems(flattenedData);
  }
}
