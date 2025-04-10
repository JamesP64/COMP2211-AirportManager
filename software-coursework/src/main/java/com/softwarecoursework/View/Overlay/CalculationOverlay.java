package com.softwarecoursework.View.Overlay;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.Model.RunwayCalculator;
import com.softwarecoursework.View.TopView;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import com.softwarecoursework.View.SideView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// This class handles the overlay of the calculations on the view
public class CalculationOverlay {

    private final Pane pane;
    private final TopView topView;
    private SideView sideView;

    private List<Arrow> arrowList;
    private Map<Double, Guideline> guidelineMapAbove;
    private Map<Double, Guideline> guidelineMapBelow;

    private ChangeListener<? super Object> layoutListener;

    // Runway currently being shown
    private Runway currentRunway;

    // Length of the current runway
    private double currentLength;

    private Obstacle currentObstacle;

    // Constructor for the calculation overlay where you set the references where everything will be drawn
    public CalculationOverlay(Pane pane, TopView topView) {
        this.pane = pane;
        this.topView = topView;
    }

    // Add overlay for a runway
    public void addOverlay(Runway runway) {

        // Step 1: Clear previous visual elements
        pane.getChildren().removeIf(node -> node instanceof Arrow || node instanceof Guideline);

        /*
        pane.getChildren().removeIf(node -> {
            // Keep nodes with "background-" prefix (e.g., runway, grass, etc.)
            if (node.getId() != null && node.getId().startsWith("background-")) {
                return false;
            }
            // Only remove arrows, guidelines, RESA rectangles, and obstacle labels
            return node instanceof Arrow ||
                    node instanceof Guideline ||
                    node instanceof Rectangle ||
                    node instanceof Label;
        })
         */

        // Step 2: Draw base arrows and guidelines
        if (currentRunway != runway) {
            currentRunway = runway;
            currentLength = runway.getLeftRunway().getTORA(); // Assume runway length is obtained from LeftRunway
        }

        DirectedRunway runwayTop = runway.getLeftRunway();
        DirectedRunway runwayBottom = runway.getRightRunway();

        // Ensure correct runway orientation
        if (runwayBottom.getRunwayNum() < runwayTop.getRunwayNum()) {
            DirectedRunway temp = runwayTop;
            runwayTop = runwayBottom;
            runwayBottom = temp;
        }

        arrowList = new ArrayList<>();
        createArrows(runwayTop, true);
        createArrows(runwayBottom, false);
        pane.getChildren().addAll(arrowList);

        Platform.runLater(this::addGuidelines);

        /*
        // Step 3: Draw RESA area
        drawRESA(runway);

        // Step 4: Dynamically calculate and draw obstacle position
        if (currentObstacle != null) {
            // Calculate position based on obstacle properties
            double runwayLength = currentLength;
            double xPos = calculateObstacleX(currentObstacle, runwayLength);
            double yPos = calculateObstacleY(currentObstacle);

            // Create obstacle label
            Label obstacleLabel = new Label(
                    "Obstacle: " + currentObstacle.getName() +
                            "\nHeight: " + currentObstacle.getHeight() + "m"
            );
            obstacleLabel.setLayoutX(xPos);
            obstacleLabel.setLayoutY(yPos);
            obstacleLabel.getStyleClass().add("obstacle-label");
            Platform.runLater(() -> pane.getChildren().add(obstacleLabel));
        }
         */
    }

    // Do the overlay for one of the directed runways
    private void createArrows(DirectedRunway runway, boolean isTop) {

        double toda = runway.getReducedToda();
        double asda = runway.getReducedAsda();
        double tora = runway.getReducedTora();
        double lda = runway.getReducedLda();

        if (currentLength == 0) currentLength = tora;

        double topMult = isTop ? 1 : -1;

        Arrow todaArrow = new Arrow(topView, pane, topMult * 0.8, isTop, Color.LIGHTBLUE, "TODA", toda, toda / currentLength, 0.2);
        Arrow asdaArrow = new Arrow(topView, pane, topMult * 0.6, isTop, Color.ORANGE, "ASDA", asda, asda / currentLength, 0.4);
        Arrow toraArrow = new Arrow(topView, pane, topMult * 0.4, isTop, Color.GREEN, "TORA", tora, tora / currentLength, 0.6);
        Arrow ldaArrow = new Arrow(topView, pane, topMult * 0.2, isTop, Color.YELLOW, "LDA", lda, lda / currentLength, 0.8);

        arrowList.add(todaArrow);
        arrowList.add(asdaArrow);
        arrowList.add(toraArrow);
        arrowList.add(ldaArrow);
    }

    // Add the guidelines
    private void addGuidelines() {

        // Store the guidelines based on their x position and positions of guidelines
        guidelineMapAbove = new HashMap<>();
        guidelineMapBelow = new HashMap<>();

        // Go through arrow list and add two guidelines for each one
        for (Arrow arrow : arrowList) {

            Guideline guideL = new Guideline(arrow, true);
            Guideline guideR = new Guideline(arrow, false);

            boolean isAbove = arrow.getYPos() >= 0;
            //double yPos = isAbove ? topView.getTopRunway() : topView.getBottomRunway();
            double centreY = topView.getCentreRunway();

            attemptAddGuideline(arrow.getStartX(), arrow.getStartY(), centreY, guideL, isAbove);
            attemptAddGuideline(arrow.getEndX(), arrow.getStartY(), centreY, guideR, isAbove);
        }

        // Handle window resizing
        // Remove existing listener before adding a new one
        if (layoutListener != null) {
            pane.layoutBoundsProperty().removeListener(layoutListener);
        }

        // Store the listener reference and add it
        layoutListener = (observable, oldValue, newValue) -> updateGuidelines();
        pane.layoutBoundsProperty().addListener(layoutListener);

        //pane.layoutBoundsProperty().addListener((observable, oldValue, newValue) -> updateGuidelines());
    }

    // Try to add a guideline
    private void attemptAddGuideline(double x, double yStart, double yEnd, Guideline guideline, boolean isAbove) {

        //System.out.println("Attempt add guideline: " + x);

        Map<Double, Guideline> guidelineMap = isAbove ? guidelineMapAbove : guidelineMapBelow;

        // Check if existing guideline exists with same x position
        if (guidelineMap.containsKey(x)) {

            Guideline currentGuideline = guidelineMap.get(x);

            Arrow currentGuideArrow = currentGuideline.getArrow();
            double currentYPos = currentGuideArrow.getYPos();

            Arrow newGuideArrow = guideline.getArrow();
            double newYPos = newGuideArrow.getYPos();

            // Compare magnitudes of y positions
            if (Math.abs(newYPos) > Math.abs(currentYPos)) {
                pane.getChildren().remove(currentGuideline);
                pane.getChildren().add(guideline);
                guidelineMap.put(x, guideline);
            }
        } else {
            pane.getChildren().add(guideline);
            guidelineMap.put(x, guideline);
        }

        // Set position
        guideline.setStartX(x);
        guideline.setEndX(x);
        guideline.setStartY(yStart);
        guideline.setEndY(yEnd);
    }

    // Update the guidelines if the pane is resized
    private void updateGuidelines() {
        updateMapGuidelines(guidelineMapAbove, true);
        updateMapGuidelines(guidelineMapBelow, false);
    }

    // Update map guidelines
    private void updateMapGuidelines(Map<Double, Guideline> guidelineMap, boolean isAbove) {

        for (Map.Entry<Double, Guideline> entry : guidelineMap.entrySet()) {
            Guideline guideline = entry.getValue();
            Arrow arrow = guideline.getArrow();

            double x = guideline.isLeft() ? arrow.getStartX() : arrow.getEndX();

            double yStart = arrow.getStartY();
            //double yEnd = isAbove ? topView.getTopRunway() : topView.getBottomRunway();
            double yEnd = topView.getCentreRunway();

            guideline.setStartX(x);
            guideline.setEndX(x);
            guideline.setStartY(yStart);
            guideline.setEndY(yEnd);
        }
    }

    // Calculate the X coordinates of obstacles
    private double calculateObstacleX(Obstacle obstacle, double runwayLength) {
        // Select the threshold terminal that is closer
        if (obstacle.getLeftThresholdDistance() < obstacle.getRightThresholdDistance()) {
            return obstacle.getLeftThresholdDistance();
        } else {
            return runwayLength - obstacle.getRightThresholdDistance();
        }
    }

    // Calculate the Y coordinates of obstacles
    private double calculateObstacleY(Obstacle obstacle) {
        // The center line is in the middle of the view
        double runwayCenterY = topView.getTopRunway() + (topView.getBottomRunway() - topView.getTopRunway()) / 2;
        return runwayCenterY + obstacle.getCentreLineDistance();
    }

    private void drawRESA(Runway runway) {
        int resaValue = RunwayCalculator.getInstance().getRESA();
        DirectedRunway directedRunway = runway.getLeftRunway();

        // Calculate RESA region location
        double resaX = directedRunway.getDisplacedThreshold() + resaValue;
        double resaWidth = resaValue;
        double resaHeight = topView.getBottomRunway() - topView.getTopRunway();

        Rectangle resaRect = new Rectangle(resaX, topView.getTopRunway(), resaWidth, resaHeight);
        resaRect.setFill(Color.rgb(255, 0, 0, 0.3));
        resaRect.getStyleClass().add("resa-overlay");
        pane.getChildren().add(resaRect);
    }

    public void setCurrentObstacle(Obstacle obstacle) {
        this.currentObstacle = obstacle;
    }

}
