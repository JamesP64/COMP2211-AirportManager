package com.softwarecoursework.View.Controllers;

import com.softwarecoursework.Model.*;
import com.softwarecoursework.View.Controllers.Settings.SettingsController;
import com.softwarecoursework.View.Overlay.CalculationOverlay;
import com.softwarecoursework.View.TopView;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.*;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import com.softwarecoursework.View.SideView;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TableColumn.SortType;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javax.imageio.ImageIO;
import static com.softwarecoursework.ReportPDF.generatePDF;
import javafx.scene.control.ScrollPane;


public class TopViewController implements Initializable {

    // Different views
    private TopView topView;
    private SideView sideView;

    // Different calculation overlays
    private CalculationOverlay topCalcOverlay;
    private CalculationOverlay sideCalcOverlay;

    private final ObstacleList obstacleList = ObstacleList.getInstance();
    private final RunwayList runwayList = RunwayList.getInstance();
    private final AirportList airportList = AirportList.getInstance();

    //Parameter Dropdown
    @FXML
    private MenuButton parameterDropdown;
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
    private MenuButton viewDropdown;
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
    @FXML
    private VBox oValsBox;
    @FXML
    private VBox reValsBox;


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

    private CalculationOverlay calcOverlay;
    private RunwayCalculator calculator = RunwayCalculator.getInstance();
    private Runway selectedRunway;
    private Obstacle selectedObstacle;
    private Airport selectedAirport;

    @FXML private Rectangle runwayAreaKey;
    @FXML private Rectangle clearedAreaKey;
    @FXML private Rectangle runwayKey;
    @FXML private Rectangle DTKey;
    @FXML private Rectangle obstacleKey;
    @FXML private HBox runwayAreaBox;
    @FXML private HBox skyBox;
    @FXML private ScrollPane rootPane;


    @FXML
    private HBox topHBox;

    @FXML
    private Pane runwayPane;
    @FXML
    private Pane topViewPane;
    @FXML
    private Pane sideViewPane;
    @FXML
    private Group overlayGroup;

    // 1 == TopView, 2 == SideView
    // Defaults to TopView
    private int selectedView = 1;

    String TORA;
    String TODA;
    String ASDA;
    String LDA;
    Boolean isObstacle = false;

    private double padCount = 0;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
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

        runwayPane.prefWidthProperty().bind(topHBox.widthProperty().multiply(0.55));
        topRightBox.prefWidthProperty().bind(topHBox.widthProperty().multiply(0.25));
        runwayPane.prefHeightProperty().bind(runwayPane.prefWidthProperty());

        topViewPane.prefWidthProperty().bind(runwayPane.widthProperty());
        topViewPane.prefHeightProperty().bind(runwayPane.heightProperty());

        sideViewPane.prefWidthProperty().bind(runwayPane.widthProperty());
        sideViewPane.prefHeightProperty().bind(runwayPane.heightProperty());

        // Hide side view pane to start
        sideViewPane.setVisible(false);

        // Instantiate views
        topView = new TopView(topViewPane, 1);
        sideView = new SideView(sideViewPane, 0.1);

        topCalcOverlay = new CalculationOverlay(topViewPane, topView);
        sideCalcOverlay = new CalculationOverlay(sideViewPane, sideView);

        oValsBox.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.6));
        oValsBox.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.3));

        reValsBox.prefWidthProperty().bind(rootContainer.widthProperty().multiply(0.6));
        reValsBox.prefHeightProperty().bind(rootContainer.heightProperty().multiply(0.3));

        // Initial setup
        sideViewPane.setVisible(false);
        loadAirportDropdown();
        loadObstacleDropdown();
        loadAllRunwayDropdown();
        loadViewDropdown();
        setupRecalculatedValuesTableInitial();
        setupOriginalValuesTableInitial();

        // Initialize views
        topView = new TopView(topViewPane, 0.5);
        sideView = new SideView(sideViewPane, 0.1);
        topCalcOverlay = new CalculationOverlay(topViewPane, topView);
        sideCalcOverlay = new CalculationOverlay(sideViewPane, sideView);
    }

    //--------------------------------------------------------------------------------------------------------------
    // Tables

    private void setupOriginalValuesTableInitial() {

        // Initialise the columns
        int numColumns = originalValuesTable.getColumns().size();

        colRunwayDesignator.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getRunwayNum() + cellData.getValue().getRunwayLet()));
        colRunwayDesignator.prefWidthProperty().bind(originalValuesTable.widthProperty().multiply(1.0/numColumns));

        colTORA.setCellValueFactory(cellData -> cellData.getValue().toraProperty().asString());
        colTORA.prefWidthProperty().bind(originalValuesTable.widthProperty().multiply(1.0/numColumns));

        colTODA.setCellValueFactory(cellData -> cellData.getValue().todaProperty().asString());
        colTODA.prefWidthProperty().bind(originalValuesTable.widthProperty().multiply(1.0/numColumns));

        colASDA.setCellValueFactory(cellData -> cellData.getValue().asdaProperty().asString());
        colASDA.prefWidthProperty().bind(originalValuesTable.widthProperty().multiply(1.0/numColumns));

        colLDA.setCellValueFactory(cellData -> cellData.getValue().ldaProperty().asString());
        colLDA.prefWidthProperty().bind(originalValuesTable.widthProperty().multiply(1.0/numColumns));

        colDisplacedThreshold.setCellValueFactory(cellData -> cellData.getValue().displaceThreshProperty().asString());
        colDisplacedThreshold.prefWidthProperty().bind(originalValuesTable.widthProperty().multiply(1.0/numColumns));

        originalValuesTable.getItems().clear(); // Clear the table before adding new items

        for (Runway runway : runwayList.getRunwayList()) {
            originalValuesTable.getItems().addAll(runway.getLeftRunway(), runway.getRightRunway());
        }

        colRunwayDesignator.setSortType(SortType.ASCENDING);
        originalValuesTable.getSortOrder().add(colRunwayDesignator);
        originalValuesTable.sort();
    }

    private void setupRecalculatedValuesTableInitial() {

        // Initialise the columns
        int numColumns = recalcValuesTable.getColumns().size();

        rColRunwayDesignator.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getRunwayNum() + cellData.getValue().getRunwayLet()));
        rColRunwayDesignator.prefWidthProperty().bind(recalcValuesTable.widthProperty().multiply(1.0/numColumns));

        rColTORA.setCellValueFactory(cellData -> cellData.getValue().toraPropertyReduced().asString());
        rColTORA.prefWidthProperty().bind(recalcValuesTable.widthProperty().multiply(1.0/numColumns));

        rColTODA.setCellValueFactory(cellData -> cellData.getValue().todaPropertyReduced().asString());
        rColTODA.prefWidthProperty().bind(recalcValuesTable.widthProperty().multiply(1.0/numColumns));

        rColASDA.setCellValueFactory(cellData -> cellData.getValue().asdaPropertyReduced().asString());
        rColASDA.prefWidthProperty().bind(recalcValuesTable.widthProperty().multiply(1.0/numColumns));

        rColLDA.setCellValueFactory(cellData -> cellData.getValue().ldaPropertyReduced().asString());
        rColLDA.prefWidthProperty().bind(recalcValuesTable.widthProperty().multiply(1.0/numColumns));

        rColDisplacedThreshold.setCellValueFactory(cellData -> cellData.getValue().displaceThreshProperty().asString());
        rColDisplacedThreshold.prefWidthProperty().bind(recalcValuesTable.widthProperty().multiply(1.0/numColumns));

        recalcValuesTable.getItems().clear(); // Clear the table before adding new items

        colRunwayDesignator.setSortType(SortType.ASCENDING);
        recalcValuesTable.getSortOrder().add(rColRunwayDesignator);
        recalcValuesTable.sort();
    }

    private void setupOriginalValuesTableAirport() {
        System.out.println("Changing the Original Values for: " + selectedAirport);
        originalValuesTable.getItems().clear(); // Clear the table before adding new items

        for (Runway runway : runwayList.getRunwayList()) {
            if (runway.getLeftRunway().getAirport().equals(selectedAirport)) {
                originalValuesTable.getItems().addAll(runway.getLeftRunway(), runway.getRightRunway());
            }
        }
    }

    private void setupRecalculatedValuesTableAirport() {
        System.out.println("Changing the Recalculated Values for: " + selectedAirport);
        recalcValuesTable.getItems().clear(); // Clear the table before adding new items

        for (Runway runway : runwayList.getRunwayList()) {
            if (runway.getLeftRunway().getAirport().equals(selectedAirport)) {
                recalcValuesTable.getItems().addAll(runway.getLeftRunway(), runway.getRightRunway());
            }
        }
    }

    //--------------------------------------------------------------------------------------------------------------
    //Dropdowns

    private void loadAirportRunwaysDropdown(Airport airport) {
        runwayDropdown.getItems().clear();

        for (Runway runway : runwayList.getRunwayList()) {
            if (runway.getLeftRunway().getAirport().equals(airport)) {
                createRunwayMenuItems(runway);
            }
        }
    }

    private void createRunwayMenuItems(Runway runway) {
        //Create MenuItem for each left runway
        MenuItem runwayitem = new MenuItem(runway.getName());
        runwayitem.setOnAction(event -> {
            System.out.println("Selected Runway: " + runway.getName());
            runwayDropdown.setText(runway.getName());
            setSelectedRunway(runway);
            loadObstacleDropdown();
            calculate();
        });

        runwayDropdown.getItems().add(runwayitem);
    }

    private void loadViewDropdown() {
        viewDropdown.getItems().clear();

        MenuItem topDownItem = new MenuItem("Top-Down View");
        topDownItem.setOnAction(event -> {
            viewDropdown.setText("Top-Down View");
            //runwayImageView.setImage(new Image(getClass().getResourceAsStream("/Images/fullRunway.png")));
            selectedView = 1;

            changeKey(selectedView);

            System.out.println("Selected Top-Down View");
            topViewPane.setVisible(true);
            sideViewPane.setVisible(false);
        });
        viewDropdown.getItems().add(topDownItem);

        MenuItem sideViewItem = new MenuItem("Side View");
        sideViewItem.setOnAction(event -> {
            viewDropdown.setText("Side View");
            //runwayImageView.setImage(new Image(getClass().getResourceAsStream("/Images/sideView.png")));
            selectedView = 2;

            changeKey(selectedView);

            System.out.println("Selected Side View");
            topViewPane.setVisible(false);
            sideViewPane.setVisible(true);
        });
        viewDropdown.getItems().add(sideViewItem);
    }

    private void loadObstacleDropdown() {
        obstacleDropdown.getItems().clear();

        MenuItem selectItem = new MenuItem("None");
        selectItem.setOnAction(event -> {
            obstacleDropdown.setText("None");
            selectedObstacle = null;
            calculate(); // update calculation
        });
        obstacleDropdown.getItems().add(selectItem);

        for (Obstacle obstacle : obstacleList.getObstacleList()) {
            Runway runway = obstacle.getRunway();
            if (runway != null && runway.equals(selectedRunway)) {
                MenuItem item = new MenuItem(obstacle.getName());
                item.setOnAction(event -> {
                    System.out.println("Selected Obstacle: " + obstacle.getName());
                    obstacleDropdown.setText(obstacle.getName());
                    setSelectedObstacle(obstacle);
                    calculate(); // update calculation
                });
                obstacleDropdown.getItems().add(item);
            }
            else System.out.println(runway + " and " + selectedRunway);
        }

    }

    private void loadAllRunwayDropdown() {
        runwayDropdown.getItems().clear();

        for (Runway runway : runwayList.getRunwayList()) {
            createRunwayMenuItems(runway);
        }

    }

    private void loadAirportDropdown() {
        System.out.println(selectedAirport);
        if (selectedAirport != null) {
            airportDropdown.setText(selectedAirport.getName());
        }
        MenuItem selectItem = new MenuItem("None");
        selectItem.setOnAction(event -> {
            airportDropdown.setText("None");
            selectedAirport = null;
            loadAllRunwayDropdown();
            setupOriginalValuesTableInitial();
            setupRecalculatedValuesTableInitial();
        });
        airportDropdown.getItems().add(selectItem);

        for (Airport airport : airportList.getAirports()) {
            MenuItem airportDropdownItem = new MenuItem(airport.getName());
            airportDropdownItem.setOnAction(event -> {
                System.out.println("Airport selected: " + airport);
                airportDropdown.setText(airport.getName());
                setSelectedAirport(airport);
                loadAirportRunwaysDropdown(airport);
                setupOriginalValuesTableAirport();
                setupRecalculatedValuesTableAirport();
                calculate(); // update calculation
            });
            airportDropdown.getItems().add(airportDropdownItem);
        }
    }

    //--------------------------------------------------------------------------------------------------------------
    //Breakdown

    @FXML
    void todaMIAction(ActionEvent event) {
        displayBreakdownTA("TODA");
        parameterDropdown.setText("TODA");
    }

    @FXML
    void toraMIAction(ActionEvent event) {
        displayBreakdownTA("TORA");
        parameterDropdown.setText("TORA");
    }

    @FXML
    void asdaMIAction(ActionEvent event) {
        displayBreakdownTA("ASDA");
        parameterDropdown.setText("ASDA");
    }

    @FXML
    void ldaMIAction(ActionEvent event) {
        displayBreakdownTA("LDA");
        parameterDropdown.setText("LDA");
    }

    private void displayBreakdown() {
        breakdownTA.setText("Select Parameter");
        displayBreakdownTA(parameterDropdown.getText());
    }

    private void displayBreakdownTA(String parameter) {
        if (selectedObstacle != null) {
            switch (parameter) {
                case "TODA" -> breakdownTA.setText(calculator.getTowardsBreakdown().getRunwayName() + "\n"
                        + calculator.getTowardsBreakdown().getTODACalculation().getValue() + "\n\n"
                        + calculator.getAwayBreakdown().getRunwayName() + "\n" + calculator.getAwayBreakdown()
                        .getTODACalculation().getValue());
                case "TORA" -> breakdownTA.setText(calculator.getTowardsBreakdown().getRunwayName() + "\n"
                        + calculator.getTowardsBreakdown().getTORACalculation().getValue() + "\n\n"
                        + calculator.getAwayBreakdown().getRunwayName() + "\n" + calculator.getAwayBreakdown()
                        .getTORACalculation().getValue());
                case "ASDA" -> breakdownTA.setText(calculator.getTowardsBreakdown().getRunwayName() + "\n"
                        + calculator.getTowardsBreakdown().getASDACalculation().getValue() + "\n\n"
                        + calculator.getAwayBreakdown().getRunwayName() + "\n" + calculator.getAwayBreakdown()
                        .getASDACalculation().getValue());
                case "LDA" -> breakdownTA.setText(calculator.getTowardsBreakdown().getRunwayName() + "\n"
                        + calculator.getTowardsBreakdown().getLDACalculation().getValue() + "\n\n"
                        + calculator.getAwayBreakdown().getRunwayName() + "\n" + calculator.getAwayBreakdown()
                        .getLDACalculation().getValue());
                case "None" -> breakdownTA.setText("No Object Selected");
                default -> breakdownTA.setText("Select Parameter");
            }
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
    private void clearBreakdown() {
        breakdownTA.clear();
    }

    //--------------------------------------------------------------------------------------------------------------
    //Buttons

    @FXML
    void helpButtonClicked(ActionEvent event) throws IOException {
        System.out.println("helpButtonClicked");
        File helpdoc = new File("src/main/resources/helpDocumentation.pdf");
        Desktop.getDesktop().open(helpdoc);
    }

    @FXML
    void settingsButtonClicked(ActionEvent event) {
        System.out.println("settingsButtonClicked");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/settings.fxml"));
            Parent root = loader.load();

            // To remember what is in the dropdowns
            SettingsController settingsController = loader.getController();
            settingsController.setSelectedAirport(selectedAirport);
            settingsController.setSelectedObstacle(selectedObstacle);
            settingsController.setSelectedRunway(selectedRunway);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root);

            stage.setTitle("Runway Management System - Settings");
            stage.setScene(scene);
            stage.setMinWidth(400);
            stage.setMinHeight(300);
            stage.setResizable(true);
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    // Calculate given values
    private void calculate() {

        if (selectedRunway != null && selectedObstacle != null) { //If both runway and obstacle is selected
            System.out.println("Runway and Obstacle selected");
            calculator.recalculateValues(selectedRunway, selectedObstacle);
            displayBreakdown();
            setupOriginalValuesTableAirport();
            setupRecalculatedValuesTableAirport();
            showObstacle(selectedObstacle);
            showCalculation(selectedRunway, true);
        } else if (selectedRunway != null) { //If only the runway has been selected
            System.out.println("No Obstacle selected");
            calculator.resetValues(selectedRunway);
            displayBreakdownTA("None");
            clearBreakdown();
            setupOriginalValuesTableAirport();
            setupRecalculatedValuesTableAirport();
            showCalculation(selectedRunway, false);
            topCalcOverlay.removeObstacle();
            sideCalcOverlay.removeObstacle();
        } else {
            System.out.println("No runway or obstacle selected");
        }
    }

    // Display the obstacle on the top and side views
    private void showObstacle(Obstacle obstacle) {
        topCalcOverlay.addObstacle(obstacle);
        sideCalcOverlay.addObstacle(obstacle);
    }

    // Display the correct runway, obstacle and overlaid calculations
    private void showCalculation(Runway runway, Boolean hasObstacle) {

        // Set the view runway, if different from current, change it
        topView.setRunway(runway);
        sideView.setRunway(runway);

        topCalcOverlay.addOverlay(runway, hasObstacle);
        sideCalcOverlay.addOverlay(runway, hasObstacle);
    }

    @FXML
    void exportButtonClicked(ActionEvent event) {
        if (selectedAirport == null) {
            showAlert(AlertType.ERROR, "Error", null, "Input Error: Select an option for airport");
            return;
        }

        prepareCalculationResults();

        String selectedObstacleReport = (selectedObstacle != null) ? selectedObstacle.getName() : "None";
        String dateTimeString = getDateTimeString();

        List<String> choices = List.of("PDF", "PNG");

        ChoiceDialog<String> dialog = new ChoiceDialog<>("PDF", choices);
        dialog.setTitle("Export Options");
        dialog.setHeaderText("Choose Export Format");
        dialog.setContentText("Select an export format:");

        Optional<String> result = dialog.showAndWait();

        if (result.isEmpty()) {
            return;
        }

        String choice = result.get();
        if ("PDF".equals(choice)) {
            generatePDF(
                    dateTimeString,
                    TODA,
                    TORA,
                    ASDA,
                    LDA,
                    originalValuesTable,
                    recalcValuesTable,
                    selectedObstacleReport,
                    selectedAirport.getName(),
                    isObstacle
            );
        } else if ("PNG".equals(choice)) {
            exportToPNG(event);
        }
    }

    private void prepareCalculationResults() {
        if (selectedObstacle != null) {
            isObstacle = true;
            TODA = formatCalculation("TODA");
            TORA = formatCalculation("TORA");
            ASDA = formatCalculation("ASDA");
            LDA = formatCalculation("LDA");
        } else {
            isObstacle = false;
        }
    }

    private String formatCalculation(String type) {
        return calculator.getTowardsBreakdown().getRunwayName() + "\n" +
                getCalculationValue(type, calculator.getTowardsBreakdown()) + "\n\n" +
                calculator.getAwayBreakdown().getRunwayName() + "\n" +
                getCalculationValue(type, calculator.getAwayBreakdown());
    }

    private String getCalculationValue(String type, CalculationBreakdown breakdown) {
        return switch (type) {
            case "TODA" -> breakdown.getTODACalculation().getValue();
            case "TORA" -> breakdown.getTORACalculation().getValue();
            case "ASDA" -> breakdown.getASDACalculation().getValue();
            case "LDA"  -> breakdown.getLDACalculation().getValue();
            default     -> "";
        };
    }

    private void exportToPNG(ActionEvent event) {
        Pane targetPane = (selectedView == 1) ? topViewPane : sideViewPane;
        WritableImage snapshot = targetPane.snapshot(new SnapshotParameters(), null);

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save PNG");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG Files", "*.png"));
        File file = fileChooser.showSaveDialog(((Node) event.getSource()).getScene().getWindow());

        if (file != null) {
            try {
                String path = file.getAbsolutePath();
                if (!path.toLowerCase().endsWith(".png")) {
                    file = new File(path + ".png");
                }
                ImageIO.write(SwingFXUtils.fromFXImage(snapshot, null), "png", file);
            } catch (IOException e) {
                e.printStackTrace();
                showAlert(AlertType.ERROR, "Error", "Failed to save PNG", "An error occurred while saving the PNG file.");
            }
        }
    }

    private void showAlert(AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static String getDateTimeString() {
        LocalDateTime now = LocalDateTime.now();
        int day = now.getDayOfMonth();
        String suffix;
        if (day == 1 || day == 21 || day == 31) {
            suffix = "st";
        } else if (day == 2 || day == 22) {
            suffix = "nd";
        } else if (day == 3 || day == 23) {
            suffix = "rd";
        } else {
            suffix = "th";
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE d'" + suffix + "' MMMM yyyy h:mma", Locale.ENGLISH);
        return now.format(formatter);
    }

    //--------------------------------------------------------------------------------------------------------------
    // Setters


    public void setSelectedAirport(Airport _airport) {
        this.selectedAirport = _airport;
        if (airportDropdown != null && _airport != null) {
            airportDropdown.setText(_airport.getName());
        }
    }

    public void setSelectedRunway(Runway _runway) {
        this.selectedRunway = _runway;
        if (runwayDropdown != null && _runway != null) {
            runwayDropdown.setText(_runway.getLeftRunway().getAirport().getName() + " " + _runway.getLeftRunway().getRunwayName());
        }
    }

    public void setSelectedObstacle(Obstacle _obstacle) {
        this.selectedObstacle = _obstacle;
        if (obstacleDropdown != null) {
            if (_obstacle == null) {
                obstacleDropdown.setText("None");
            } else {
                obstacleDropdown.setText(_obstacle.getName());
            }
        }
    }

    public void changeKey (int _selectedView) {
        System.out.println(_selectedView);
        switch (_selectedView) {
            case 1:
                runwayAreaKey.setFill(Color.web("#870581"));
                clearedAreaKey.setFill(Color.web("#196523"));
                runwayKey.setFill(Color.web("#B7B7B7"));
                obstacleKey.setFill(Color.web("#ff0000"));
                runwayAreaBox.setVisible(true);
                runwayAreaBox.setManaged(true);
                skyBox.setVisible(false);
                skyBox.setManaged(false);
                break;
            case 2:
                runwayAreaBox.setVisible(false);
                runwayAreaBox.setManaged(false);
                skyBox.setVisible(true);
                skyBox.setManaged(true);
                break;
        }
    }

}

