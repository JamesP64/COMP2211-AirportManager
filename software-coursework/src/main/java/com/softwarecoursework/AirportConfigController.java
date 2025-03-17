package com.softwarecoursework;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.Model.RunwayList;
import java.net.URL;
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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AirportConfigController implements Initializable {


  // Flatten the data
  ObservableList<DirectedRunway> flattenedData = FXCollections.observableArrayList();
  //For the Table
  @FXML
  private TableView<DirectedRunway> airportTV;
  @FXML
  private TableColumn<DirectedRunway, String> airportTC;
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
  //For the UI Design
  @FXML
  private VBox rootContainer;
  @FXML
  private Text title;
  @FXML
  private VBox backButton;
  @FXML
  private VBox addRunwayButton;
  private final RunwayList runwayLst = RunwayList.getInstance();

  @Override
  public void initialize(URL url, ResourceBundle resourceBundle) {
    System.out.println("Airport Configuration Settings Initialized");

    // Initialize the columns
    airportTC.setCellValueFactory(cellData -> cellData.getValue().airportNameProperty());
    airportTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

    runwayNameTC.setCellValueFactory(cellData -> cellData.getValue().runwayNameProperty());
    runwayNameTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

    runwayNoTC.setCellValueFactory(cellData -> cellData.getValue().runwayNumProperty().asObject());
    runwayNoTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

    runwayLetterTC.setCellValueFactory(cellData -> cellData.getValue().runwayLetProperty());
    runwayNameTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

    toraTC.setCellValueFactory(cellData -> cellData.getValue().toraProperty().asObject());
    toraTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

    todaTC.setCellValueFactory(cellData -> cellData.getValue().todaProperty().asObject());
    todaTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

    asdaTC.setCellValueFactory(cellData -> cellData.getValue().asdaProperty().asObject());
    asdaTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

    ldaTC.setCellValueFactory(cellData -> cellData.getValue().ldaProperty().asObject());
    ldaTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

    displacedThreshTC.setCellValueFactory(
        cellData -> cellData.getValue().displaceThreshProperty().asObject());
    displacedThreshTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

    stopwayTC.setCellValueFactory(cellData -> cellData.getValue().stopwayProperty().asObject());
    stopwayTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

    clearwayTC.setCellValueFactory(cellData -> cellData.getValue().clearwayProperty().asObject());
    clearwayTC.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.092));

    //UI Design
    title.styleProperty().bind(
        Bindings.concat("-fx-font-size: ", rootContainer.widthProperty().divide(23).asString(),
            ";"));

    backButton.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.15));
    backButton.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.15));

    addRunwayButton.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.85));
    addRunwayButton.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.15));

    loadRunwayData();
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

  private void loadRunwayData() {
    System.out.println("Loading runway data");
    flattenedData.clear();
    for (Runway runway : runwayLst.getRunways()) {
      // Add left runway
      DirectedRunway left = runway.getLeftRunway();
      left.setRunwayName(runway.getLeftRunway().getRunwayNum() + runway.getLeftRunway().getRunwayLet());
      flattenedData.add(left);

      // Add right runway
      DirectedRunway right = runway.getRightRunway();
      right.setRunwayName(runway.getRightRunway().getRunwayNum() + runway.getRightRunway().getRunwayLet());
      flattenedData.add(right);
    }
    // Populate the table with the flattened data
    airportTV.setItems(flattenedData);
  }

  public void addRunway(Runway runway) {
    runwayLst.addRunway(runway);
    // add left runway to list of all runways
    DirectedRunway left = runway.getLeftRunway();
    left.setRunwayName(runway.getLeftRunway().getRunwayNum() + runway.getLeftRunway().getRunwayLet());
    flattenedData.add(left);
    // Add right runway to list of all runways
    DirectedRunway right = runway.getRightRunway();
    right.setRunwayName(runway.getRightRunway().getRunwayNum() + runway.getRightRunway().getRunwayLet());
    flattenedData.add(right);
    // display runways
    airportTV.setItems(flattenedData);

  }

  public void removeRunway(Runway runway) {
    runwayLst.removeRunway(runway);
    flattenedData.remove(runway.getLeftRunway());
    flattenedData.remove(runway.getRightRunway());
    airportTV.setItems(flattenedData);
  }
}
