package com.softwarecoursework.View.Overlay;

import static java.lang.Math.abs;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.View.Controllers.Settings.SettingsController;
import com.softwarecoursework.View.TopView;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import com.softwarecoursework.View.SideView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;

// This class handles the overlay of the calculations on the view
public class CalculationOverlay {

  private final Pane pane;
  private TopView topView;
  private SideView sideView;

  private List<Arrow> arrowList;
  private Map<Double, Guideline> guidelineMapAbove;
  private Map<Double, Guideline> guidelineMapBelow;

  private ChangeListener<? super Object> layoutListener;

  // Runway currently being shown
  private Runway currentRunway;

  // Length of the current runway
  private double currentLength;

  // Obstacle being displayed and associated text
  private Obstacle currentObstacle;
  private Line obstacleHeightLine;
  private Text obstacleHeightText;
  private Line alsSlopeLine;


  // Various obstacle related values
  private double obstacleHeight;
  private double obstacleLeftDist;
  private double obstacleRightDist;
  private double distFromCentreline;
  private double obstacleWidthMetres;

  private Rectangle visualObstacle;

  // Constructor for the calculation overlay for a top view
  public CalculationOverlay(Pane pane, TopView topView) {
    this.pane = pane;
    this.topView = topView;
  }

  // Constructor for the calculation overlay for a side view
  public CalculationOverlay(Pane pane, SideView sideView) {
    this.pane = pane;
    this.sideView = sideView;
  }

  // Add overlay for a runway
  public void addOverlay(Runway runway, Boolean hasObstacle) {

    // Clear previous visual elements
    pane.getChildren().removeIf(node -> node instanceof Arrow || node instanceof Guideline);

    // Draw base arrows and guidelines
    if (currentRunway != runway) {
      currentRunway = runway;
      currentLength = runway.getLeftRunway()
          .getTORA(); // Assume runway length is obtained from LeftRunway
    }

    DirectedRunway runwayTop; //Has the smaller runway Designator
    DirectedRunway runwayBottom;

    if (runway.getLeftRunway().getRunwayNum() <= runway.getRightRunway().getRunwayNum()) {
      runwayTop = runway.getLeftRunway();
      runwayBottom = runway.getRightRunway();
    } else {
      runwayTop = runway.getRightRunway();
      runwayBottom = runway.getLeftRunway();
    }

    arrowList = new ArrayList<>();
    createArrows(runwayTop, true, hasObstacle);
    createArrows(runwayBottom, false, hasObstacle);
    pane.getChildren().addAll(arrowList);

    Platform.runLater(() -> addGuidelines(calcRotateValue(runwayTop)));
  }

  private int calcRotateValue(DirectedRunway runway) {
    int runwayNo = runway.getRunwayNum();
    if (runwayNo > 18) {
      runwayNo = runwayNo - 18;
      return runwayNo * 10 - 90;
    } else {
      return runwayNo * 10 - 90;
    }

  }

  // Do the overlay for one of the directed runways
  private void createArrows(DirectedRunway runway, boolean isTop, boolean hasObstacle) {

    int rotateValue = calcRotateValue(runway);
    double toda = runway.getReducedToda();
    double asda = runway.getReducedAsda();
    double tora = runway.getReducedTora();
    double lda = runway.getReducedLda();

    if (currentLength == 0) {
      currentLength = tora;
    }

    double topMult = isTop ? 1 : -1;

    Arrow todaArrow, asdaArrow, toraArrow, ldaArrow;

    // Top View is being used
    if (topView != null) {

      // Top view if TOTLT
      if (runway.isTOTLT() && hasObstacle) {
        double als = Math.max(240, currentObstacle.getSlopCalc());

        // Taking off towards the obstacle
        todaArrow = new Arrow(topView, pane, topMult * 0.4, isTop, Color.WHITE, "TODA", toda, 0,
            toda / currentLength, 0.1, 1, rotateValue);
        asdaArrow = new Arrow(topView, pane, topMult * 0.3, isTop, Color.WHITE, "ASDA", asda, 0,
            asda / currentLength, 0.2, 1, rotateValue);
        toraArrow = new Arrow(topView, pane, topMult * 0.2, isTop, Color.WHITE, "TORA", tora, 0,
            tora / currentLength, 0.3, 1, rotateValue);
        Arrow stripArrow2 = new Arrow(topView, pane, topMult * 0.4, isTop, Color.WHITE, null, 60,
            toda / currentLength, 60 / currentLength, 0.1, 0.5, rotateValue);
        Arrow alsArrow = new Arrow(topView, pane, topMult * 0.4, isTop, Color.WHITE, "h x 50", als,
            (toda + 60) / currentLength, als / currentLength, 0.1, 0.8, rotateValue);

        // Landing towards the obstacle
        ldaArrow = new Arrow(topView, pane, topMult * 0.1, isTop, Color.WHITE, "LDA", lda,
            runway.getDisplacedThreshold() / currentLength, lda / currentLength, 0.4, 1,
            rotateValue);
        Arrow stripArrow = new Arrow(topView, pane, topMult * 0.055, isTop, Color.WHITE, null, 60,
            (runway.getDisplacedThreshold() + lda) / currentLength, 60 / currentLength, 0.1, 0.5,
            rotateValue);
        Arrow resaArrow = new Arrow(topView, pane, topMult * 0.01, isTop, Color.WHITE, "RESA", 240,
            (runway.getDisplacedThreshold() + lda + 60) / currentLength, 240 / currentLength, 0.1,
            0.5, rotateValue);

        arrowList.add(stripArrow2);
        arrowList.add(alsArrow);
        arrowList.add(stripArrow);
        arrowList.add(resaArrow);
      }
      // Top view if TOALO
      else if (!runway.isTOTLT() && hasObstacle) {
        double distFromNearEdge = Math.min(obstacleRightDist, obstacleLeftDist);
        double als = Math.max(240, currentObstacle.getSlopCalc());
        double startObstacle = distFromNearEdge + runway.getDisplacedThreshold();
        double endObstacle = startObstacle + obstacleWidthMetres;

        // Taking off away from the obstacle
        Arrow blastArrow = new Arrow(topView, pane, topMult * 0.4, isTop, Color.WHITE,
            "Blast Protection", 300, startObstacle / currentLength, 300 / currentLength, 0.1, 0.6,
            rotateValue);
        todaArrow = new Arrow(topView, pane, topMult * 0.6, isTop, Color.WHITE, "TODA", toda,
            (startObstacle + 300) / currentLength, toda / currentLength, 0.1, 1, rotateValue);
        asdaArrow = new Arrow(topView, pane, topMult * 0.5, isTop, Color.WHITE, "ASDA", asda,
            (startObstacle + 300) / currentLength, asda / currentLength, 0.2, 1, rotateValue);
        toraArrow = new Arrow(topView, pane, topMult * 0.4, isTop, Color.WHITE, "TORA", tora,
            (startObstacle + 300) / currentLength, tora / currentLength, 0.3, 1, rotateValue);

        // Landing over the obstacle
        Arrow alsArrow = new Arrow(topView, pane, topMult * 0.2, isTop, Color.WHITE, "h x 50", als,
            startObstacle / currentLength, als / currentLength, 0.1, 0.8, rotateValue);
        Arrow resaArrow = new Arrow(topView, pane, topMult * 0.1, isTop, Color.WHITE, "RESA",
            als - obstacleWidthMetres, endObstacle / currentLength,
            (als - obstacleWidthMetres) / currentLength, 0.1, 0.5, rotateValue);
        Arrow stripArrow = new Arrow(topView, pane, topMult * 0.2, isTop, Color.WHITE, null, 60,
            (startObstacle + als) / currentLength, 60 / currentLength, 0.1, 0.5, rotateValue);
        ldaArrow = new Arrow(topView, pane, topMult * 0.2, isTop, Color.WHITE, "LDA", lda,
            (startObstacle + als + 60) / currentLength, lda / currentLength, 0.4, 1, rotateValue);

        arrowList.add(blastArrow);
        arrowList.add(alsArrow);
        arrowList.add(resaArrow);
        arrowList.add(stripArrow);
      } else {
        todaArrow = new Arrow(topView, pane, topMult * 0.4, isTop, Color.WHITE, "TODA", toda, 0,
            toda / currentLength, 0.1, 1, rotateValue);
        asdaArrow = new Arrow(topView, pane, topMult * 0.3, isTop, Color.WHITE, "ASDA", asda, 0,
            asda / currentLength, 0.2, 1, rotateValue);
        toraArrow = new Arrow(topView, pane, topMult * 0.2, isTop, Color.WHITE, "TORA", tora, 0,
            tora / currentLength, 0.3, 1, rotateValue);
        ldaArrow = new Arrow(topView, pane, topMult * 0.1, isTop, Color.WHITE, "LDA", lda,
            runway.getDisplacedThreshold() / currentLength, lda / currentLength, 0.4, 1,
            rotateValue);
      }
    }
    // Side view is being used
    else {

      // Side view if TOTLT
      if (runway.isTOTLT() && hasObstacle) {
        double als = Math.max(240, currentObstacle.getSlopCalc());

        // Taking off towards the obstacle
        todaArrow = new Arrow(sideView, pane, topMult * 0.8, isTop, Color.WHITE, "TODA", toda, 0,
            toda / currentLength, 0.2, 1);
        asdaArrow = new Arrow(sideView, pane, topMult * 0.6, isTop, Color.WHITE, "ASDA", asda, 0,
            asda / currentLength, 0.4, 1);
        toraArrow = new Arrow(sideView, pane, topMult * 0.4, isTop, Color.WHITE, "TORA", tora, 0,
            tora / currentLength, 0.6, 1);
        Arrow stripArrow2 = new Arrow(sideView, pane, topMult * 0.4, isTop, Color.WHITE, null, 60,
            toda / currentLength, 60 / currentLength, 0.1, 0.5);
        Arrow alsArrow = new Arrow(sideView, pane, topMult * 0.4, isTop, Color.WHITE, "h x 50", als,
            (toda + 60) / currentLength, als / currentLength, 0.1, 0.8);

        // Landing towards the obstacle
        ldaArrow = new Arrow(sideView, pane, topMult * 0.2, isTop, Color.WHITE, "LDA", lda,
            runway.getDisplacedThreshold() / currentLength, lda / currentLength, 0.8, 1);
        Arrow stripArrow = new Arrow(sideView, pane, topMult * 0.2, isTop, Color.WHITE, null, 60,
            (runway.getDisplacedThreshold() + lda) / currentLength, 60 / currentLength, 0.1, 0.5);
        Arrow resaArrow = new Arrow(sideView, pane, topMult * 0.1, isTop, Color.WHITE, "RESA", 240,
            (runway.getDisplacedThreshold() + lda + 60) / currentLength, 240 / currentLength, 0.1,
            0.5);

        arrowList.add(stripArrow2);
        arrowList.add(alsArrow);
        arrowList.add(stripArrow);
        arrowList.add(resaArrow);
      }
      // Side view if TOALO
      else if (!runway.isTOTLT() && hasObstacle) {
        double distFromNearEdge = Math.min(obstacleRightDist, obstacleLeftDist);
        double als = Math.max(240, currentObstacle.getSlopCalc());
        double startObstacle = distFromNearEdge + runway.getDisplacedThreshold();
        double endObstacle = startObstacle + obstacleWidthMetres;

        // Taking off away from the obstacle
        Arrow blastArrow = new Arrow(sideView, pane, topMult * 0.4, isTop, Color.WHITE,
            "Blast Protection", 300, startObstacle / currentLength, 300 / currentLength, 0.1, 0.6);
        todaArrow = new Arrow(sideView, pane, topMult * 0.8, isTop, Color.WHITE, "TODA", toda,
            (startObstacle + 300) / currentLength, toda / currentLength, 0.2, 1);
        asdaArrow = new Arrow(sideView, pane, topMult * 0.6, isTop, Color.WHITE, "ASDA", asda,
            (startObstacle + 300) / currentLength, asda / currentLength, 0.4, 1);
        toraArrow = new Arrow(sideView, pane, topMult * 0.4, isTop, Color.WHITE, "TORA", tora,
            (startObstacle + 300) / currentLength, tora / currentLength, 0.6, 1);

        // Landing over the obstacle
        Arrow alsArrow = new Arrow(sideView, pane, topMult * 0.2, isTop, Color.WHITE, "h x 50", als,
            startObstacle / currentLength, als / currentLength, 0.1, 0.8);
        Arrow resaArrow = new Arrow(sideView, pane, topMult * 0.1, isTop, Color.WHITE, "RESA",
            als - obstacleWidthMetres, endObstacle / currentLength,
            (als - obstacleWidthMetres) / currentLength, 0.1, 0.5);
        Arrow stripArrow = new Arrow(sideView, pane, topMult * 0.2, isTop, Color.WHITE, null, 60,
            (startObstacle + als) / currentLength, 60 / currentLength, 0.1, 0.5);
        ldaArrow = new Arrow(sideView, pane, topMult * 0.2, isTop, Color.WHITE, "LDA", lda,
            (startObstacle + als + 60) / currentLength, lda / currentLength, 0.8, 1);

        arrowList.add(blastArrow);
        arrowList.add(alsArrow);
        arrowList.add(resaArrow);
        arrowList.add(stripArrow);
      } else {
        todaArrow = new Arrow(sideView, pane, topMult * 0.8, isTop, Color.WHITE, "TODA", toda, 0,
            toda / currentLength, 0.2, 1);
        asdaArrow = new Arrow(sideView, pane, topMult * 0.6, isTop, Color.WHITE, "ASDA", asda, 0,
            asda / currentLength, 0.4, 1);
        toraArrow = new Arrow(sideView, pane, topMult * 0.4, isTop, Color.WHITE, "TORA", tora, 0,
            tora / currentLength, 0.6, 1);
        ldaArrow = new Arrow(sideView, pane, topMult * 0.2, isTop, Color.WHITE, "LDA", lda,
            runway.getDisplacedThreshold() / currentLength, lda / currentLength, 0.8, 1);
      }


    }

    arrowList.add(todaArrow);
    arrowList.add(asdaArrow);
    arrowList.add(toraArrow);
    arrowList.add(ldaArrow);
  }

  // Add the guidelines
  private void addGuidelines(int rotateValue) {

    // Store the guidelines based on their x position and positions of guidelines
    guidelineMapAbove = new HashMap<>();
    guidelineMapBelow = new HashMap<>();

    // Go through arrow list and add two guidelines for each one
    for (Arrow arrow : arrowList) {

      Guideline guideL = new Guideline(arrow, true);
      Guideline guideR = new Guideline(arrow, false);

      boolean isAbove = arrow.getYPos() >= 0;
      double centreY = topView != null ? topView.getCentreRunway() : sideView.getCentreRunway();

      attemptAddGuideline(arrow.getStartX(), arrow.getStartY(), centreY, guideL, isAbove,
          rotateValue);
      attemptAddGuideline(arrow.getEndX(), arrow.getStartY(), centreY, guideR, isAbove,
          rotateValue);
    }

    pane.layoutBoundsProperty().addListener((observable, oldValue, newValue) -> updateGuidelines());
  }

  // Try to add a guideline
  private void attemptAddGuideline(double x, double yStart, double yEnd, Guideline guideline,
      boolean isAbove, int rotateValue) {

    Map<Double, Guideline> guidelineMap = isAbove ? guidelineMapAbove : guidelineMapBelow;

    // Check if existing guideline exists with same x position
    if (guidelineMap.containsKey(x)) {

      Guideline currentGuideline = guidelineMap.get(x);

      Arrow currentGuideArrow = currentGuideline.getArrow();
      double currentYPos = currentGuideArrow.getYPos();

      Arrow newGuideArrow = guideline.getArrow();
      double newYPos = newGuideArrow.getYPos();

      // Compare magnitudes of y positions
      if (abs(newYPos) > abs(currentYPos)) {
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

    if (topView != null && SettingsController.getRotateBool()) {
      Rotate rotate = new Rotate(rotateValue); //FIXME put in rotateValue
      rotate.pivotXProperty().bind(pane.widthProperty().divide(2));
      rotate.pivotYProperty().bind(pane.heightProperty().divide(2));
      guideline.getTransforms().add(rotate);
    }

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
      double yEnd = topView != null ? topView.getCentreRunway() : sideView.getCentreRunway();

      guideline.setStartX(x);
      guideline.setEndX(x);
      guideline.setStartY(yStart);
      guideline.setEndY(yEnd);
    }
  }

  // Add obstacle to the overlay
  public void addObstacle(Obstacle obstacle) {

    // Check not the same as existing
    if (currentObstacle != obstacle) {

      removeObstacle(); // Remove the obstacle

      // Get values
      currentObstacle = obstacle;
      obstacleHeight = obstacle.getHeight();
      obstacleLeftDist = obstacle.getLeftThresholdDistance();
      obstacleRightDist = obstacle.getRightThresholdDistance();
      distFromCentreline = obstacle.getCentreLineDistance();

      // Initialise shapes
      visualObstacle = new Rectangle();
      visualObstacle.setFill(Color.RED);

      pane.getChildren().add(visualObstacle);

      if (sideView != null) {
        // only for side-view: create height line + label
        obstacleHeightLine = new Line();
        obstacleHeightLine.setStroke(Color.WHITE);
        obstacleHeightLine.getStrokeDashArray().setAll(4.0, 4.0);

        obstacleHeightText = new Text();
        obstacleHeightText.setFill(Color.WHITE);
        obstacleHeightText.setFont(Font.font(12));

        alsSlopeLine = new Line();
        alsSlopeLine.setStroke(Color.WHITE);
        alsSlopeLine.setOpacity(0.5);

        pane.getChildren().addAll(obstacleHeightLine, obstacleHeightText, alsSlopeLine);
      }

      setObstaclePosition();

      if (topView != null && SettingsController.getRotateBool()) {
        Rotate rotate = new Rotate(calcRotateValue(topView.getRunway().getLeftRunway()));
        rotate.pivotXProperty().bind(pane.widthProperty().divide(2));
        rotate.pivotYProperty().bind(pane.heightProperty().divide(2));
        visualObstacle.getTransforms().add(rotate);
      }

      pane.layoutBoundsProperty()
          .addListener((observable, oldValue, newValue) -> setObstaclePosition());
    }
  }

  // Remove the current object from the view
  public void removeObstacle() {
    pane.getChildren().remove(visualObstacle);
    if (sideView != null) {
      pane.getChildren().removeAll(obstacleHeightLine, obstacleHeightText, alsSlopeLine);
    }
    currentObstacle = null;
  }

  // Set the position of the obstacle on a pane
  private void setObstaclePosition() {

    // Current size of the pane
    double paneWidth = pane.getWidth();
    double paneHeight = pane.getHeight();

    // For the top view
    if (topView != null) {

      // Relevant runway and view values in metres and pixels
      double viewWidth = topView.getViewWidth(); // View width in metres
      double viewHeight = topView.getViewHeight(); // View height in metres
      double startRunway = topView.getStartRunway(); // Start of the runway in pixels
      double endRunway = topView.getEndRunway(); // End of the runway in pixels
      double centrelineY = topView.getCentreRunway(); // Centreline of the runway in pixels

      // Obstacle x position
      double leftDisplacedThreshold = currentRunway.getLeftRunway().getDisplacedThreshold();
      double rightDisplacedThreshold = currentRunway.getRightRunway().getDisplacedThreshold();
      double startX = startRunway + ((obstacleLeftDist + leftDisplacedThreshold) / viewWidth
          * paneWidth); // Get the start x position of the object
      double endX = endRunway - ((obstacleRightDist + rightDisplacedThreshold) / viewWidth
          * paneWidth); // Get end x position of the object

      // Obstacle size
      double obstacleWidth = (Math.abs(
          startX - endX)); // Calculate the obstacle width using two points
      obstacleWidthMetres = obstacleWidth * viewWidth
          / paneWidth; // Save the obstacle width in metres to be used elsewhere
      double obstacleHeightPixels =
          (25 / viewHeight) * paneHeight; // Convert the height of the obstacle to pixels

      // Obstacle y position
      double centrelineOffset =
          (distFromCentreline / viewHeight) * paneHeight; // Distance from centreline in pixels
      double yPosition = centrelineY - (obstacleHeightPixels / 2)
          - centrelineOffset; // Get the y position of the object

      // Set the values
      visualObstacle.setWidth(obstacleWidth);
      visualObstacle.setHeight(obstacleHeightPixels);
      visualObstacle.setX(startX);
      visualObstacle.setY(yPosition);
    }

    // For the side view
    else if (sideView != null) {

      // Relevant runway and view values in metres and pixels
      double viewWidth = sideView.getViewWidth(); // View width in metres
      double viewHeight = sideView.getViewHeight(); // View height in metres
      double startRunway = sideView.getStartRunway(); // Start of the runway in pixels
      double endRunway = sideView.getEndRunway(); // End of the runway in pixels
      double topRunway = sideView.getTopRunway(); // Centreline of the runway in pixels

      // Obstacle x position
      double leftDisplacedThreshold = currentRunway.getLeftRunway().getDisplacedThreshold();
      double rightDisplacedThreshold = currentRunway.getRightRunway().getDisplacedThreshold();
      double startX = startRunway + ((obstacleLeftDist + leftDisplacedThreshold) / viewWidth
          * paneWidth); // Get the start x position of the object
      double endX = endRunway - ((obstacleRightDist + rightDisplacedThreshold) / viewWidth
          * paneWidth); // Get end x position of the object

      // Obstacle size
      double obstacleWidth = (Math.abs(
          startX - endX)); // Calculate the obstacle width using two points
      double obstacleHeightPixels = (obstacleHeight / viewHeight)
          * paneHeight; // Convert the height of the obstacle to pixels

      // Obstacle y position
      double yPosition = topRunway - obstacleHeightPixels; // Get the y position of the object

      // Set the values
      visualObstacle.setWidth(obstacleWidth);
      visualObstacle.setHeight(obstacleHeightPixels);
      visualObstacle.setX(startX);
      visualObstacle.setY(yPosition);

      //Obstacle Label

      // Draw the line on
      boolean closerToLeft = obstacleLeftDist < obstacleRightDist;
      double margin = 5; // px gap from obstacle
      double lineX = closerToLeft
          ? startX - margin
          : startX + obstacleWidth + margin;
      double lineY1 = yPosition;
      double lineY2 = yPosition + obstacleHeightPixels;

      obstacleHeightLine.setStartX(lineX);
      obstacleHeightLine.setStartY(lineY1);
      obstacleHeightLine.setEndX(lineX);
      obstacleHeightLine.setEndY(lineY2);

      //Dynamically change the font size
      double rawFont = paneHeight * 0.02;
      double fontSize = Math.max(2, Math.min(32, rawFont));
      obstacleHeightText.setFont(Font.font(fontSize));
      obstacleHeightText.applyCss();  // ensure layoutBounds reflect the new font

      //Add Text
      String label = String.format("Height:\n%.1f m", obstacleHeight);
      obstacleHeightText.setText(label);

      double textWidth = obstacleHeightText.getLayoutBounds().getWidth();
      double textHeight = obstacleHeightText.getLayoutBounds().getHeight();
      double textX = closerToLeft
          ? lineX - margin - textWidth
          : lineX + margin;
      obstacleHeightText.setX(textX);

      //Centre text between line
      double textY = lineY1 + ((lineY2 - lineY1) - textHeight) * 2 + textHeight;
      obstacleHeightText.setY(textY);


      //ALS slope line
      double slopeHorizontal = currentObstacle.getSlopCalc();
      double resaPixels = (slopeHorizontal / viewWidth) * paneWidth;
      double extensionPx = 40;  // ← change this to taste;


      double slopeStartX = closerToLeft
          ? startX+ obstacleWidth
          : startX ;
      double slopeStartY = yPosition;

      // End on the runway surface, offset by RESA horizontally
      double slopeEndX = closerToLeft
          ? slopeStartX + resaPixels
          : slopeStartX - resaPixels;
      double slopeEndY = topRunway;

      double dx = slopeEndX - slopeStartX;
      double dy = slopeEndY - slopeStartY;
      double length = Math.hypot(dx, dy);
      double ux = dx / length;
      double uy = dy / length;

      alsSlopeLine.setStartX(slopeStartX - ux * extensionPx);
      alsSlopeLine.setStartY(slopeStartY - uy * extensionPx);
      alsSlopeLine.setEndX(slopeEndX);
      alsSlopeLine.setEndY(slopeEndY);



    }

  }

}
