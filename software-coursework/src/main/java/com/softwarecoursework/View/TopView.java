package com.softwarecoursework.View;

import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.View.Controllers.Settings.SettingsController;
import com.softwarecoursework.View.Overlay.RunwayStrip;
import javafx.application.Platform;
import javafx.scene.Group;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;

public class TopView {

    private final Pane pane;

    private Runway runway; // The reference to the runway that the view is based on
    private double runwayLength; // The length of the current runway
    private int leftNo = -1;
    private int rightNo = -1;

    private RunwayStrip runwayStrip;
    private Polygon gradedArea; // Area that has been smoothed and levelled for aircraft
    private Rectangle clearedArea; // Area that is free of obstacles surrounding runway

    // Height and width of the top view in metres (used to size things)
    private double height;
    private double width;

    private double padding;

    // Strip end length as percentage of pane length
    private double stripEnd;
    private double gradedGainStart;
    private double gradedGainEnd;
    private double runwayWidth;
    private double cgEdgeNearHeight;
    private double cgEdgeFarHeight;
    private double clearedWidth;
    private double runwayAndAreaLen;

    private final double defaultWidth = 1000;
    private final double defaultHeight = 300;

    // Constructor for top view without reference runway (initial view)
    public TopView(Pane pane, double defaultPadding) {
        this.pane = pane;
        this.padding = defaultPadding;

        runwayLength = defaultWidth;

        // Set default value for height and width
        this.width = runwayLength + 2 * 60 + runwayLength * padding;
        this.height = defaultHeight + defaultHeight * padding;

        initView();
    }

    // Initialise the view
    private void initView() {

        // Initialise various values based on there relative size to the arbitrary height and width in metres
        stripEnd = 60 / width; // strip end is 60m
        gradedGainStart = (60 + 150) / width; // graded area gets bigger 150m from either end of runway
        gradedGainEnd =
                (60 + 300) / width; // graded area stops getting bigger 300m from either end of runway
        runwayWidth = 50 / height; // runway width is 50m
        cgEdgeNearHeight = 75
                / height; // distance from centre line to the lowest edge of cleared and graded area is 75m
        cgEdgeFarHeight = 105
                / height; // distance from centre line to the highest edge of cleared and graded area is 105m
        clearedWidth =
                300 / height; // distance from centre line to edge of cleared area is 150m so 300m total
        runwayAndAreaLen = (runwayLength + 2 * 60) / width; // The length of the whole runway and area

        // Initialise shapes
        runwayStrip = new RunwayStrip(0.15, 0.85, 10, leftNo, rightNo);
        gradedArea = new Polygon();
        clearedArea = new Rectangle();

        gradedArea.setFill(Color.DARKBLUE);
        clearedArea.setFill(Color.PURPLE);

        pane.setStyle("-fx-background-color: green;");

        Group runwayGroup = new Group(clearedArea, gradedArea, runwayStrip);

        pane.getChildren().addAll(runwayGroup);

        //Clipping
        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(pane.widthProperty());
        clip.heightProperty().bind(pane.heightProperty());
        pane.setClip(clip);


        setLayout();
        if (SettingsController.getRotateBool()) {
            applyRotation(runwayGroup);
        }

        pane.layoutBoundsProperty().addListener((observable, oldValue, newValue) -> {
            setLayout();
            if (SettingsController.getRotateBool()) {
                applyRotation(runwayGroup);
            }
        });
    }

    private void applyRotation(Group runwayGroup) { //TODO rotation occurs here
        if (leftNo == -1 || rightNo == -1) {
            runwayGroup.setRotate(0);
        } else {
            runwayGroup.setRotate((leftNo * 10) - 90);
        }
    }

    // Show runway
    private void showRunway() {

        pane.getChildren().clear();

        // Adjust the width and height using the runway length and padding
        runwayLength = runway.getLeftRunway().getTORA();
        this.width = runwayLength + 2 * 60 + runwayLength * padding; // the length of runway + the 2 strip ends
        this.height = defaultHeight + defaultHeight * padding;
        //height = width / 16; // set height to 1/16 of width

        System.out.println("Set Runway with height of " + height + " and width of " + width);
    }

    // Set the runway that the top view is displaying
    public void setRunway(Runway runway) {

        // If runway is different then change it
        if (this.runway != runway) {
            this.runway = runway;
            leftNo = runway.getLeftRunway().getRunwayNum();
            rightNo = runway.getRightRunway().getRunwayNum();

            showRunway();
            initView();
        }

    }

    // Set the layout of the top view
    private void setLayout() {

        double paneWidth = pane.getWidth();
        double paneHeight = pane.getHeight();

        double actualRunwayWidth = runwayAndAreaLen * paneWidth;
        double actualRunStripWidth = runwayLength / width * paneWidth;
        double runStripOffset = (paneWidth - actualRunStripWidth) / 2;
        double xOffset = (paneWidth - actualRunwayWidth) / 2;

        // Cleared area
        clearedArea.setWidth(actualRunwayWidth);
        clearedArea.setHeight(clearedWidth * paneHeight);
        clearedArea.setX(xOffset);
        clearedArea.setY((paneHeight - clearedArea.getHeight()) / 2);

        // Graded area
        gradedArea.getPoints().setAll(
                xOffset + 0.0, paneHeight / 2 - cgEdgeNearHeight * paneHeight,
                xOffset + gradedGainStart * actualRunwayWidth,
                paneHeight / 2 - cgEdgeNearHeight * paneHeight,
                xOffset + gradedGainEnd * actualRunwayWidth, paneHeight / 2 - cgEdgeFarHeight * paneHeight,
                xOffset + (1 - gradedGainEnd) * actualRunwayWidth,
                paneHeight / 2 - cgEdgeFarHeight * paneHeight,
                xOffset + (1 - gradedGainStart) * actualRunwayWidth,
                paneHeight / 2 - cgEdgeNearHeight * paneHeight,
                xOffset + actualRunwayWidth, paneHeight / 2 - cgEdgeNearHeight * paneHeight,
                xOffset + actualRunwayWidth, paneHeight / 2 + cgEdgeNearHeight * paneHeight,
                xOffset + (1 - gradedGainStart) * actualRunwayWidth,
                paneHeight / 2 + cgEdgeNearHeight * paneHeight,
                xOffset + (1 - gradedGainEnd) * actualRunwayWidth,
                paneHeight / 2 + cgEdgeFarHeight * paneHeight,
                xOffset + gradedGainEnd * actualRunwayWidth, paneHeight / 2 + cgEdgeFarHeight * paneHeight,
                xOffset + gradedGainStart * actualRunwayWidth,
                paneHeight / 2 + cgEdgeNearHeight * paneHeight,
                xOffset + 0.0, paneHeight / 2 + cgEdgeNearHeight * paneHeight
        );

        System.out.println("Top View Runway Length: " + runwayLength + " Actual Length: " + (actualRunStripWidth / paneWidth * width));

        // Runway strip
        runwayStrip.setPrefWidth(actualRunStripWidth);
        runwayStrip.setPrefHeight(runwayWidth * paneHeight);
        runwayStrip.setLayoutX(runStripOffset);
        runwayStrip.setLayoutY((paneHeight - (runwayWidth * paneHeight)) / 2);
    }

    // Get y pos of top of runway
    public double getTopRunway() {
        return runwayStrip.getLayoutY();
    }

    // Get y pos of bottom of runway
    public double getBottomRunway() {
        return runwayStrip.getLayoutY() + runwayStrip.getPrefHeight();
    }

    // Get y pos of centre of runway
    public double getCentreRunway() {
        return runwayStrip.getLayoutY() + runwayStrip.getPrefHeight() / 2;
    }

    // Get x pos of start of runway
    public double getStartRunway() {
        return runwayStrip.getLayoutX();
    }

    // Get x pos of end of runway
    public double getEndRunway() {
        return runwayStrip.getLayoutX() + runwayStrip.getPrefWidth();
    }

    // Get the runway which the view is constructed from
    public Runway getRunway() {
        return runway;
    }

    // Get the runway length in metres
    public double getRunwayLengthMetres() {
        return runwayLength;
    }

    // Get the runway length in pixels
    public double getRunwayLengthPixels() { return runwayLength / width * pane.getWidth(); }

    // Get the runway width
    public double getRunwayWidth() {
        return runwayWidth;
    }

    // Get the view width in metres
    public double getViewWidth() {
        return width;
    }

    // Get the view height in metres
    public double getViewHeight() {
        return height;
    }

    // Change the padding of the top view (for zooming purposes)
    public void setPadding(double padding) {
        if (padding >= 0 && padding <= 0.5) {
            this.padding = padding;
            showRunway();
            initView();
        } else {
            throw new IllegalArgumentException("Padding must be between 0 and 0.5!");
        }
    }

}
