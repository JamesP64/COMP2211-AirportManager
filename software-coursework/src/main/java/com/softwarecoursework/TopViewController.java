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
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.SortType;
import javafx.scene.control.TableView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class TopViewController implements Initializable {

  private final ObstacleList obstacleList = ObstacleList.getInstance();
  private final RunwayList runwayList = RunwayList.getInstance();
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

  private RunwayCalculator calculator;


  @Override
  public void initialize(URL url, ResourceBundle resourceBundle) {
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
    breakdownBox.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.4));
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
    MenuItem leftitem = new MenuItem(
        runway.getLeftRunway().getAirportName() + " " + runway.getLeftRunway().getRunwayName());
    MenuItem rightitem = new MenuItem(
        runway.getRightRunway().getAirportName() + " " + runway.getRightRunway().getRunwayName());
    leftitem.setOnAction(event -> {
      System.out.println("Selected Runway: " + runway.getLeftRunway().getRunwayName());
      runwayDropdown.setText(runway.getLeftRunway().getRunwayName());
    });
    rightitem.setOnAction(event -> {
      System.out.println("Selected Runway: " + runway.getRightRunway().getRunwayName());
      runwayDropdown.setText(runway.getRightRunway().getRunwayName());
    });
    runwayDropdown.getItems().add(leftitem);
    runwayDropdown.getItems().add(rightitem);
  }


  private void loadObstacleDropdown() {
    obstacleDropdown.getItems().clear();

    MenuItem selectItem = new MenuItem("None");
    selectItem.setOnAction(event -> {
      obstacleDropdown.setText("None");
    });
    obstacleDropdown.getItems().add(selectItem);

    for (Obstacle obstacle : obstacleList.getObstacleList()) {
      MenuItem item = new MenuItem(obstacle.getName());
      item.setOnAction(event -> {
        System.out.println("Selected Obstacle: " + obstacle.getName());
        obstacleDropdown.setText(obstacle.getName());
      });
      obstacleDropdown.getItems().add(item);
    }
  }

  private void loadAllRunwayDropdown() {
    runwayDropdown.getItems().clear();

    MenuItem selectItem = new MenuItem("None");
    selectItem.setOnAction(event -> {
      runwayDropdown.setText("None");
    });
    runwayDropdown.getItems().add(selectItem);

    for (Runway runway : runwayList.getRunways()) {
      createRunwayMenuItems(runway);
    }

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


}
