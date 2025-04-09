package com.softwarecoursework.View;

import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.View.Overlay.RunwayStrip;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;

public class SideView {

    private final Pane pane;

    private Runway runway; // The reference to the runway that the view is based on
    private double runwayLength; // The length of the current runway

    private Rectangle runwayStrip;
    private Rectangle ground; // The ground below the runway
    private Rectangle sky; // The sky above the runway

    // Height and width of the top view in metres (used to size things)
    private double height;
    private double width;

    private double padding;

    // Strip end length as percentage of pane length
    private double stripEnd;
    private double gradedGainStart;
    private double gradedGainEnd;
    private double runwayHeight;
    private double cgEdgeNearHeight;
    private double cgEdgeFarHeight;
    private double clearedWidth;
    private double runwayAndAreaLen;

    private final double defaultWidth = 1000;
    private final double defaultHeight = 300;

    // Constructor for side view without reference runway (initial view)
    public SideView(Pane pane, double padding) {
        this.pane = pane;
        this.padding = padding;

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
        gradedGainEnd = (60 + 300) / width; // graded area stops getting bigger 300m from either end of runway
        runwayHeight = 25 / height; // runway height is 25m for this (random but good for visuals)
        cgEdgeNearHeight = 75 / height; // distance from centre line to lowest edge of cleared and graded area is 75m
        cgEdgeFarHeight = 105 / height; // distance from centre line to highest edge of cleared and graded area is 105m
        clearedWidth = 300 / height; // distance from centre line to edge of cleared area is 150m so 300m total
        runwayAndAreaLen = (runwayLength + 2 * 60) / width; // The length of the whole runway and area


        // Initialise shapes
        runwayStrip = new Rectangle();
        ground = new Rectangle();
        sky = new Rectangle();

        runwayStrip.setFill(Color.GREY);
        ground.setFill(Color.GREEN);
        sky.setFill(Color.BLUE);

        pane.setStyle("-fx-background-color: green;");

        pane.getChildren().addAll(ground, sky, runwayStrip);

        setLayout();

        pane.layoutBoundsProperty().addListener((observable, oldValue, newValue) -> setLayout());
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

            showRunway();
            initView();
        }

    }

    // Set the layout of the top view
    private void setLayout() {

        double paneWidth = pane.getWidth();
        double paneHeight = pane.getHeight();

        double actualRunwayWidth = runwayAndAreaLen * paneWidth;
        double xOffset = (paneWidth - actualRunwayWidth) / 2;

        // Sky
        sky.setWidth(paneWidth);
        sky.setHeight(paneHeight / 2);
        sky.setX(0);
        sky.setY(0);

        // Ground
        ground.setWidth(paneWidth);
        ground.setHeight(paneHeight / 2);
        ground.setX(0);
        ground.setY(paneHeight / 2);

        // Runway strip
        runwayStrip.setWidth(actualRunwayWidth - 2 * stripEnd * actualRunwayWidth);
        runwayStrip.setHeight(runwayHeight * paneHeight);
        runwayStrip.setX(xOffset + stripEnd * actualRunwayWidth);
        runwayStrip.setY((paneHeight - (runwayHeight * paneHeight)) / 2 + (runwayHeight * paneHeight) / 2);
    }

    // Get y pos of top of runway
    public double getTopRunway() { return runwayStrip.getLayoutY(); }

    // Get y pos of bottom of runway
    //public double getBottomRunway() { return runwayStrip.getLayoutY() + runwayStrip.getPrefHeight(); }

    // Get y pos of centre of runway
    //public double getCentreRunway() { return runwayStrip.getLayoutY() + runwayStrip.getPrefHeight() / 2; }

    // Get x pos of start of runway
    public double getStartRunway() { return runwayStrip.getLayoutX(); }

    // Get x pos of end of runway
    //public double getEndRunway() { return runwayStrip.getLayoutX() + runwayStrip.getPrefWidth(); }

    // Get the runway which the view is constructed from
    public Runway getRunway() { return runway; }

    // Change the padding of the top view (for zooming purposes)
    public void setPadding(double padding) {
        if (padding >= 0 && padding <= 0.5) {
            this.padding = padding;
            showRunway();
            initView();
        }
        else throw new IllegalArgumentException("Padding must be between 0 and 0.5!");
    }
}
