package com.softwarecoursework;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.ObstacleList;
import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.Model.RunwayCalculator;
import com.softwarecoursework.Model.RunwayList;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TableColumn.SortType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;

import javax.swing.*;


public class TopViewController implements Initializable {

  private final ObstacleList obstacleList = ObstacleList.getInstance();
  private final RunwayList runwayList = RunwayList.getInstance();

  //Parameter Dropdown
  @FXML
  private MenuButton parameterDropdown;
  @FXML
  private MenuItem todaMI;
  @FXML
  private MenuItem toraMI;
  @FXML
  private MenuItem ldaMI;
  @FXML
  private MenuItem asdaMI;
  @FXML
  private TextArea breakdownTA;

  //Calculator Dropdown Selection
  @FXML
  private MenuButton airportDropdown;
  @FXML
  private MenuButton runwayDropdown;
  @FXML
  private MenuButton obstacleDropdown;
  @FXML


  private ImageView runwayImageView;
  @FXML
  private VBox rootContainer;
  @FXML
  private VBox dropdownBox;
  @FXML
  private VBox dropdownBox2;
  @FXML
  private VBox breakdownBox;
  @FXML
  private VBox topRightBox;
  @FXML
  private VBox buttonsContainer;

  //Original Values Table
  @FXML
  private TableView<DirectedRunway> originalValuesTable;
  @FXML
  private TableColumn<DirectedRunway, String> colRunwayDesignator;
  @FXML
  private TableColumn<DirectedRunway, String> colTORA;
  @FXML
  private TableColumn<DirectedRunway, String> colTODA;
  @FXML
  private TableColumn<DirectedRunway, String> colASDA;
  @FXML
  private TableColumn<DirectedRunway, String> colLDA;
  @FXML
  private TableColumn<DirectedRunway, String> colDisplacedThreshold;

  //Recalculated Values Table
  @FXML
  private TableView<DirectedRunway> recalcValuesTable;
  @FXML
  private TableColumn<DirectedRunway, String> rColRunwayDesignator;
  @FXML
  private TableColumn<DirectedRunway, String> rColTORA;
  @FXML
  private TableColumn<DirectedRunway, String> rColTODA;
  @FXML
  private TableColumn<DirectedRunway, String> rColASDA;
  @FXML
  private TableColumn<DirectedRunway, String> rColLDA;
  @FXML
  private TableColumn<DirectedRunway, String> rColDisplacedThreshold;

  //change view dropdown box
  @FXML
  private MenuButton viewDropdown;

  private final String topView ="/Images/fullRunway.png";
  private final String sideView ="/Images/fullSideView.jpeg";

  private RunwayCalculator calculator;
  private Runway selectedRunway = null; //Selected runway from dropdown
  private Obstacle selectedObstacle = null; //Selected runway from dropdown

  @Override
  public void initialize(URL url, ResourceBundle resourceBundle) {
    menuBoxSetup();
    loadAirportDropdown();
    loadObstacleDropdown();
    loadAllRunwayDropdown();


    runwayImageView.fitWidthProperty().bind(rootContainer.widthProperty().multiply(0.7));
    runwayImageView.fitHeightProperty().bind(rootContainer.heightProperty().multiply(0.65));

    topRightBox.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.4));
    topRightBox.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.65));

    buttonsContainer.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.2));
    buttonsContainer.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.2));

    dropdownBox.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.15));
    dropdownBox.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.35));

    dropdownBox2.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.15));
    dropdownBox2.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.35));

    breakdownBox.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.25));
    breakdownBox.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.5));
  }

  private void setupOriginalValuesTable() {
    colRunwayDesignator.setCellValueFactory(cellData -> new SimpleStringProperty(
        cellData.getValue().getRunwayNum() + cellData.getValue().getRunwayLet()));
    colTORA.setCellValueFactory(cellData -> cellData.getValue().toraProperty().asString());
    colTODA.setCellValueFactory(cellData -> cellData.getValue().todaProperty().asString());
    colASDA.setCellValueFactory(cellData -> cellData.getValue().asdaProperty().asString());
    colLDA.setCellValueFactory(cellData -> cellData.getValue().ldaProperty().asString());
    colDisplacedThreshold.setCellValueFactory(
        cellData -> cellData.getValue().displaceThreshProperty().asString());

    RunwayList runwayList = calculator.getRunways();
    List<Runway> runwayPrimitiveList = runwayList.getRunways();

    originalValuesTable.getItems().clear(); // Clear the table before adding new items

    for (Runway runway : runwayPrimitiveList) {
      originalValuesTable.getItems().addAll(runway.getLeftRunway(), runway.getRightRunway());
    }

    colRunwayDesignator.setSortType(SortType.ASCENDING);
    originalValuesTable.getSortOrder().add(colRunwayDesignator);
    originalValuesTable.sort();
  }

  private void setupRecalculatedValuesTable() {
    rColRunwayDesignator.setCellValueFactory(cellData -> new SimpleStringProperty(
        cellData.getValue().getRunwayNum() + cellData.getValue().getRunwayLet()));
    rColTORA.setCellValueFactory(cellData -> cellData.getValue().todaPropertyReduced().asString());
    rColTODA.setCellValueFactory(cellData -> cellData.getValue().todaPropertyReduced().asString());
    rColASDA.setCellValueFactory(cellData -> cellData.getValue().asdaPropertyReduced().asString());
    rColLDA.setCellValueFactory(cellData -> cellData.getValue().ldaPropertyReduced().asString());
    rColDisplacedThreshold.setCellValueFactory(
        cellData -> cellData.getValue().displaceThreshProperty().asString());

    Obstacle obstacle = calculator.getObstacles().getObstacleList().get(0);

    RunwayList runwayList = calculator.getRunways();
    List<Runway> runwayPrimitiveList = runwayList.getRunways();

    recalcValuesTable.getItems().clear(); // Clear the table before adding new items

    for (Runway runway : runwayPrimitiveList) {
      calculator.recalculateValues(runway, obstacle); // Recalculate before adding
      recalcValuesTable.getItems().addAll(calculator.getTowardsBreakdown().getRunway(),
          calculator.getAwayBreakdown().getRunway());
    }

    colRunwayDesignator.setSortType(SortType.ASCENDING);
    recalcValuesTable.getSortOrder().add(rColRunwayDesignator);
    recalcValuesTable.sort();
  }

  public void setCalculator(RunwayCalculator calculator) {
    this.calculator = calculator;
    setupRecalculatedValuesTable();
    setupOriginalValuesTable();
  }

  private void loadAirportDropdown() {
    airportDropdown.getItems().clear();

    MenuItem selectItem = new MenuItem("None");
    selectItem.setOnAction(event -> {
      airportDropdown.setText("None");
      loadAllRunwayDropdown();
    });
    airportDropdown.getItems().add(selectItem);

    for (String airport : runwayList.getAirportList()) {
      MenuItem airportDropdownItem = new MenuItem(airport);
      airportDropdownItem.setOnAction(event -> {
        System.out.println("Airport selected: " + airport);
        airportDropdown.setText(airport);
        loadAirportRunwaysDropdown(airport);
      });
      airportDropdown.getItems().add(airportDropdownItem);
    }
  }

  private void loadAirportRunwaysDropdown(String airport) {
    runwayDropdown.getItems().clear();

    for (Runway runway : runwayList.getRunways()) {
      if (runway.getLeftRunway().getAirportName().equals(airport)) {
        createRunwayMenuItems(runway);
      }
    }
  }

  private void createRunwayMenuItems(Runway runway) {
    //Create MenuItem for each left runway
    MenuItem runwayitem = new MenuItem(
        runway.getLeftRunway().getAirportName() + " " + runway.getName());
    runwayitem.setOnAction(event -> {
      System.out.println("Selected Runway: " + runway.getLeftRunway().getRunwayName());
      runwayDropdown.setText(
          runway.getLeftRunway().getAirportName() + " " + runway.getLeftRunway().getRunwayName());
      selectedRunway = runway;
    });

    runwayDropdown.getItems().add(runwayitem);
  }

  private void loadObstacleDropdown() {
    obstacleDropdown.getItems().clear();

    MenuItem selectItem = new MenuItem("None");
    selectItem.setOnAction(event -> {
      obstacleDropdown.setText("None");
      selectedObstacle = null; //TODO : Unsure if 'None' should reset it to null or have an predefined obstacle in list that has everything as 0,0,0,0 and can't be deleted or won't be shown...
    });
    obstacleDropdown.getItems().add(selectItem);

    for (Obstacle obstacle : obstacleList.getObstacleList()) {
      MenuItem item = new MenuItem(obstacle.getName());
      item.setOnAction(event -> {
        System.out.println("Selected Obstacle: " + obstacle.getName());
        obstacleDropdown.setText(obstacle.getName());
        selectedObstacle = obstacle;
      });
      obstacleDropdown.getItems().add(item);
    }
  }

  private void loadAllRunwayDropdown() {
    runwayDropdown.getItems().clear();

    for (Runway runway : runwayList.getRunways()) {
      createRunwayMenuItems(runway);
    }

  }

  @FXML
  void calculateButtonPressed(ActionEvent event) {
    System.out.println("calculate button pressed");

    if (selectedRunway != null && selectedObstacle != null) {
      System.out.println("Runway and Obstacle selected");
      calculator.recalculateValues(selectedRunway, selectedObstacle);
      displayBreakdown();
    } else if (selectedRunway != null) {
      System.out.println("No Obstacle selected");
      calculator.resetValues(selectedRunway);
      displayBreakdownTA("None");
    } else {
      System.out.println("No runway or obstacle selected");
      displayError(selectedRunway, selectedObstacle);
    }
  }

  @FXML
  void todaMIAction(ActionEvent event) {
    displayBreakdownTA("TODA");
  }
  @FXML
  void toraMIAction(ActionEvent event) {
    displayBreakdownTA("TORA");
  }
  @FXML
  void asdaMIAction(ActionEvent event) {
    displayBreakdownTA("ASDA");
  }
  @FXML
  void ldaMIAction(ActionEvent event) {
    displayBreakdownTA("LDA");
  }

  private void displayBreakdown() {
    breakdownTA.setText(
        "Select Parameter");
    displayBreakdownTA(parameterDropdown.getText());
  }

  private void displayBreakdownTA(String parameter) {
    switch (parameter) {
      case "TODA" -> breakdownTA.setText(
          calculator.getTowardsBreakdown().getRunwayName() + "\n"
              + calculator.getTowardsBreakdown().getTODACalculation().getValue() + "\n\n"
              + calculator.getAwayBreakdown().getRunwayName() + "\n"
              + calculator.getAwayBreakdown().getTODACalculation().getValue());
      case "TORA" -> breakdownTA.setText(
          calculator.getTowardsBreakdown().getRunwayName() + "\n"
              + calculator.getTowardsBreakdown().getTORACalculation().getValue() + "\n\n"
              + calculator.getAwayBreakdown().getRunwayName() + "\n"
              + calculator.getAwayBreakdown().getTORACalculation().getValue());
      case "ASDA" -> breakdownTA.setText(
          calculator.getTowardsBreakdown().getRunwayName() + "\n"
              + calculator.getTowardsBreakdown().getASDACalculation().getValue() + "\n\n"
              + calculator.getAwayBreakdown().getRunwayName() + "\n"
              + calculator.getAwayBreakdown().getASDACalculation().getValue());
      case "LDA" -> breakdownTA.setText(
          calculator.getTowardsBreakdown().getRunwayName() + "\n"
              + calculator.getTowardsBreakdown().getLDACalculation().getValue() + "\n\n"
              + calculator.getAwayBreakdown().getRunwayName() + "\n"
              + calculator.getAwayBreakdown().getLDACalculation().getValue());
      case "None" -> breakdownTA.setText("No Object Selected");
      default -> breakdownTA.setText("Select Parameter");
    }
  }

  //Display Alert Message when user presses 'Calculate' but hasn't filled in the dropdowns
  private void displayError(Runway runway, Obstacle obstacle) {
    System.out.println("Display error message");
    Alert alert = new Alert(AlertType.ERROR);
    alert.setTitle("Error");
    alert.setHeaderText(null);
    if (runway == null) {
      alert.setContentText("Input Error: Select an option for runway");

      alert.showAndWait();
    }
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
  //change runway view
  public void menuBoxSetup() {
    for(MenuItem item : viewDropdown.getItems()) {
      item.setOnAction(event -> handleViewSelection(item.getText()));
    }
    runwayImageView.setImage(new Image(getClass().getResource(topView).toString()));
  }
  @FXML
  void handleViewSelection(String selectedView) {
    switch (selectedView) {
      case "Top-Down View":
        runwayImageView.setImage(new Image(getClass().getResource(topView).toString()));
        break;
      case "Side View":
        runwayImageView.setImage(new Image(getClass().getResource(sideView).toString()));
        break;
    }
  }



}
