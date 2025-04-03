package com.softwarecoursework.View;

import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.View.Overlay.RunwayStrip;
import javafx.application.Platform;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;

public class TopView {

    private final Pane pane;

    private Runway runway; // The reference to the runway that the view is based on

    private RunwayStrip runwayStrip;
    private Polygon gradedArea; // Area that has been smoothed and levelled for aircraft
    private Rectangle clearedArea; // Area that is free of obstacles surrounding runway

    // Height and width of the top view in metres (used to size things)
    private double height;
    private double width;

    // Strip end length as percentage of pane length
    private double stripEnd;
    private double gradedGainStart;
    private double gradedGainEnd;
    private double runwayWidth;
    private double cgEdgeNearHeight;
    private double cgEdgeFarHeight;
    private double clearedWidth;

    /* Constructor for top view, will initialise the view
    public TopView(Pane pane, double height, double width) {
        this.pane = pane;

        if (height < 300 || width < 720) throw new IllegalArgumentException("Height must be greater than 300 and width must be greater than 720");

        this.height = height;
        this.width = width;

        initView();
    }
    */

    // Constructor for top view without reference runway (initial view)
    public TopView(Pane pane) {
        this.pane = pane;

        // Set default value for height and width
        this.width = 1000;
        this.height = 400;

        initView();
    }

    // Initialise the view
    private void initView() {

        // Initialise various values based on there relative size to the arbitrary height and width in metres
        stripEnd = 60 / width; // strip end is 60m
        gradedGainStart = (60 + 150) / width; // graded area gets bigger 150m from either end of runway
        gradedGainEnd = (60 + 300) / width; // graded area stops getting bigger 300m from either end of runway
        runwayWidth = 50 / height; // runway width is 50m
        cgEdgeNearHeight = 75 / height; // distance from centre line to lowest edge of cleared and graded area is 75m
        cgEdgeFarHeight = 105 / height; // distance from centre line to highest edge of cleared and graded area is 105m
        clearedWidth = 300 / height; // distance from centre line to edge of cleared area is 150m so 300m total


        // Initialise shapes
        runwayStrip = new RunwayStrip(0.15, 0.85, 10);
        gradedArea = new Polygon();
        clearedArea = new Rectangle();

        gradedArea.setFill(Color.DARKBLUE);
        clearedArea.setFill(Color.PURPLE);

        pane.setStyle("-fx-background-color: green;");

        pane.getChildren().addAll(clearedArea, gradedArea, runwayStrip);

        setLayout();

        pane.layoutBoundsProperty().addListener((observable, oldValue, newValue) -> setLayout());
    }

    // Set the runway that the top view is displaying
    public void setRunway(Runway runway) {

        // If runway is different then change it
        if (this.runway != runway) {
            this.runway = runway;

            pane.getChildren().clear();

            width = runway.getLeftRunway().getTORA() + 2 * 60; // the length of runway + the 2 strip ends
            height = width / 16; // set height to 1/16 of width

            System.out.println("Set Runway with height of " + height + " and width of " + width);

            initView();
        }
    }

    // Set the layout of the top view
    private void setLayout() {

        double paneWidth = pane.getWidth();
        double paneHeight = pane.getHeight();

        /* OLD cleared area
        clearedArea.setWidth(paneWidth);
        clearedArea.setHeight(paneHeight);
         */

            /* OLD graded area points
            gradedArea.getPoints().setAll(
                    0.0, paneHeight / 4,
                    paneWidth / 8, paneHeight / 4,
                    paneWidth / 8 + paneWidth / 16, paneHeight / 4 - paneHeight / 8,
                    paneWidth - paneWidth / 8 - paneWidth / 16, paneHeight / 4 - paneHeight / 8,
                    paneWidth - paneWidth / 8, paneHeight / 4,
                    paneWidth, paneHeight / 4,
                    paneWidth, paneHeight - paneHeight / 4,
                    paneWidth - paneWidth / 8, paneHeight - paneHeight / 4,
                    paneWidth - paneWidth / 8 - paneWidth / 16, paneHeight - paneHeight / 4 + paneHeight / 8,
                    paneWidth / 8 + paneWidth / 16, paneHeight - paneHeight / 4 + paneHeight / 8,
                    paneWidth / 8, paneHeight - paneHeight / 4,
                    0.0, paneHeight - paneHeight / 4
            );
             */

            /* OLD RUNWAY SIZE
            runway.setWidth(0.9 * paneWidth);
            runway.setHeight(paneHeight / 4);
            runway.setX(0.05 * paneWidth);
            runway.setY(0.375 * paneHeight);
             */

        clearedArea.setWidth(paneWidth);
        clearedArea.setHeight(clearedWidth * paneHeight);
        //clearedArea.setY()
        //clearedArea.setX(0);
        clearedArea.setY((paneHeight - (clearedWidth * paneHeight)) / 2);

        gradedArea.getPoints().setAll(
                0.0, paneHeight / 2 - cgEdgeNearHeight * paneHeight,
                gradedGainStart * paneWidth, paneHeight / 2 - cgEdgeNearHeight * paneHeight,
                gradedGainEnd * paneWidth, paneHeight / 2 - cgEdgeFarHeight * paneHeight,
                paneWidth - gradedGainEnd * paneWidth, paneHeight / 2 - cgEdgeFarHeight * paneHeight,
                paneWidth - gradedGainStart * paneWidth, paneHeight / 2 - cgEdgeNearHeight * paneHeight,
                paneWidth, paneHeight / 2 - cgEdgeNearHeight * paneHeight,
                paneWidth, paneHeight / 2 + cgEdgeNearHeight * paneHeight,
                paneWidth - gradedGainStart * paneWidth, paneHeight / 2 + cgEdgeNearHeight * paneHeight,
                paneWidth - gradedGainEnd * paneWidth, paneHeight / 2 + cgEdgeFarHeight * paneHeight,
                gradedGainEnd * paneWidth, paneHeight / 2 + cgEdgeFarHeight * paneHeight,
                gradedGainStart * paneWidth, paneHeight / 2 + cgEdgeNearHeight * paneHeight,
                0.0, paneHeight / 2 + cgEdgeNearHeight * paneHeight
        );

        /*
        runwayStrip.setWidth(paneWidth - 2 * stripEnd * paneWidth);
        runwayStrip.setHeight(runwayWidth * paneHeight);
        runwayStrip.setX(stripEnd * paneWidth);
        runwayStrip.setY((paneHeight - (runwayWidth * paneHeight)) / 2);
         */

        runwayStrip.setPrefWidth(paneWidth - 2 * stripEnd * paneWidth);
        runwayStrip.setPrefHeight(runwayWidth * paneHeight);
        runwayStrip.setLayoutX(stripEnd * paneWidth);
        runwayStrip.setLayoutY((paneHeight - (runwayWidth * paneHeight)) / 2);
    }

    /*
    // Get y pos of top of runway
    public double getTopRunway() { return runwayStrip.getY(); }

    // Get y pos of bottom of runway
    public double getBottomRunway() { return runwayStrip.getY() + runwayStrip.getHeight(); }

    // Get x pos of start of runway
    public double getStartRunway() { return runwayStrip.getX(); }

    // Get x pos of end of runway
    public double getEndRunway() { return runwayStrip.getX() + runwayStrip.getWidth(); }

     */

    // Get y pos of top of runway
    public double getTopRunway() { return runwayStrip.getLayoutY(); }

    // Get y pos of bottom of runway
    public double getBottomRunway() { return runwayStrip.getLayoutY() + runwayStrip.getPrefHeight(); }

    // Get y pos of centre of runway
    public double getCentreRunway() { return runwayStrip.getLayoutY() + runwayStrip.getPrefHeight() / 2; }

    // Get x pos of start of runway
    public double getStartRunway() { return runwayStrip.getLayoutX(); }

    // Get x pos of end of runway
    public double getEndRunway() { return runwayStrip.getLayoutX() + runwayStrip.getPrefWidth(); }

    // Get the runway which the view is constructed from
    public Runway getRunway() { return runway; }

}
