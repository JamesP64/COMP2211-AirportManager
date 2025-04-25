package com.softwarecoursework.View.Overlay;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.Font;

import java.util.ArrayList;
import java.util.List;

public class RunwayStrip extends Pane {

    private double startCentrelines;
    private double endCentrelines;
    private int numCentrelines;
    private int leftNo;
    private int rightNo;

    private List<Rectangle> centrelines;
    private Text leftText;
    private Text rightText;

    // Runway strip constructor
    public RunwayStrip(double startCentrelines, double endCentrelines, int numCentrelines, int leftNo, int rightNo) {
        this.startCentrelines = startCentrelines;
        this.endCentrelines = endCentrelines;
        this.numCentrelines = numCentrelines;
        this.leftNo = leftNo;
        this.rightNo = rightNo;

        centrelines = new ArrayList<>();
        this.setStyle("-fx-background-color: grey;");

        addCentrelines();
        addTextLabels();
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

    // Add text labels at the ends of the centrelines
    private void addTextLabels() {
      if (leftNo != -1 || rightNo != -1) {
        leftText = new Text(String.format("%02d", leftNo));
        rightText = new Text(String.format("%02d", rightNo));
      } else {
        leftText = new Text(String.format("%02d", 0));
        rightText = new Text(String.format("%02d", 0));
      }

      // Style the text to match runway numbering
        leftText.setFill(Color.WHITE);
        rightText.setFill(Color.WHITE);

        // Try to load a runway-appropriate font, fall back to system sans-serif
        try {
            Font runwayFont = Font.font("Eurostile", FontWeight.BOLD, 24);
            leftText.setFont(runwayFont);
            rightText.setFont(runwayFont);
        } catch (Exception e) {
            System.err.println("Not able to find Eurostile");
            //if Eurostile isn't available
            Font fallbackFont = Font.font(24);
            leftText.setFont(fallbackFont);
            rightText.setFont(fallbackFont);
        }

        // Add black background rectangle for better visibility (like real runways)
        Rectangle leftBackground = new Rectangle();
        Rectangle rightBackground = new Rectangle();
        leftBackground.setFill(Color.BLACK);
        rightBackground.setFill(Color.BLACK);

        // These will be sized in updateCentrelines()
        this.getChildren().addAll(leftBackground, rightBackground, leftText, rightText);
    }

    // Update the position and size of the centrelines and text labels
    private void updateCentrelines() {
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

        // Update text positions
        if (leftText != null && rightText != null) {
            // Position left text at the start of the first centreline
            leftText.setLayoutX(startPos - 90); // 30 is offset to place it before the line
            leftText.setLayoutY((paneHeight / 2) + (leftText.getLayoutBounds().getWidth() / 2));
            leftText.rotateProperty().setValue(90);

            // Position right text at the end of the last centreline
            double lastLineEndX = startPos + availableLength;
            rightText.setLayoutX(lastLineEndX + 70); // 10 is offset to place it after the line
            rightText.setLayoutY((paneHeight / 2) + (rightText.getLayoutBounds().getWidth() / 2));
            rightText.rotateProperty().setValue(270);
        }
    }
}