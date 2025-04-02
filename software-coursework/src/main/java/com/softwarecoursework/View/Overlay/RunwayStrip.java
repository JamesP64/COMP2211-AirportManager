package com.softwarecoursework.View.Overlay;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class RunwayStrip extends Pane {

    private double startCentrelines;
    private double endCentrelines;
    private int numCentrelines;

    private List<Rectangle> centrelines;

    // Runway strip constructor
    public RunwayStrip(double startCentrelines, double endCentrelines, int numCentrelines) {
        this.startCentrelines = startCentrelines;
        this.endCentrelines = endCentrelines;
        this.numCentrelines = numCentrelines;

        centrelines = new ArrayList<>();
        this.setStyle("-fx-background-color: grey;");

        addCentrelines();
    }

    // Add the centre lines to the runway strip
    private void addCentrelines() {

        // Create n centre lines and add them to list
        for (int i = 0; i < numCentrelines; i++) {
            Rectangle centreline = new Rectangle();
            centreline.setFill(Color.WHITE);
            this.getChildren().add(centreline);
            centrelines.add(centreline);
        }

        updateCentrelines();

        this.layoutBoundsProperty().addListener((observable, oldValue, newValue) -> updateCentrelines());
    }

    // Update the position and size of the centrelines
    private void updateCentrelines() {

        /*
        double paneWidth = this.getWidth();
        double paneHeight = this.getHeight();

        double startPos = getX() + startCentrelines * getWidth();
        double endPos = getX() + endCentrelines * getWidth();

        double availableLength = endPos - startPos;
        double lineLength = (3 * availableLength) / (4 * numCentrelines - 1);
        double gapLength = lineLength / 3;

        System.out.println("Available length: " + availableLength + " Line length: " + lineLength + " Gap length: " + gapLength);

        double currentX = startPos;

        for (Rectangle centreline : centrelines) {
            centreline.setWidth(lineLength);
            centreline.setHeight(lineLength / 5);
            centreline.setX(currentX);
            centreline.setY(getHeight() / 2);
            currentX += lineLength + gapLength;
        }

         */

        double paneWidth = this.getWidth();
        double paneHeight = this.getHeight();

        double startPos = startCentrelines * paneWidth;
        double endPos = endCentrelines * paneWidth;

        double availableLength = endPos - startPos;
        double lineLength = (3 * availableLength) / (4 * numCentrelines - 1);
        double gapLength = lineLength / 3;

        System.out.println("Available length: " + availableLength + " Line length: " + lineLength + " Gap length: " + gapLength);

        double currentX = startPos;

        for (Rectangle centreline : centrelines) {
            centreline.setWidth(lineLength);
            centreline.setHeight(paneHeight / 10);
            centreline.setLayoutX(currentX);
            centreline.setLayoutY((paneHeight / 2) - (centreline.getHeight() / 2));

            currentX += lineLength + gapLength;
        }
    }

}
