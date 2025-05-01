package com.softwarecoursework.View.Overlay;

import com.softwarecoursework.View.Controllers.Settings.SettingsController;
import com.softwarecoursework.View.SideView;
import javafx.scene.Group;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import com.softwarecoursework.View.TopView;
import javafx.scene.transform.Rotate;


public class Arrow extends Group {

    private Line arrowLine;
    private Polygon arrowHead;
    private Text arrowLabel;

    private TopView topView;
    private SideView sideView;

    private final Pane pane;


    private double yPos;
    private boolean isRight; // Is the arrow pointing left or right
    private Color colour;
    private double value;
    private double xPos;
    private double length;
    private double labelPos;
    private double fontSize;
    private double arrowSize;
    private int rotateValue;

    // Constructor for the arrow given a top view
    public Arrow(TopView topView, Pane pane, double yPos, boolean isRight, Color colour, String label, double value, double xPos, double length, double labelPos, double fontSize, int rotateValue) {
        this.topView = topView;
        this.pane = pane;
        this.yPos = yPos;
        this.isRight = isRight;
        this.colour = colour;
        this.value = value;
        this.xPos = xPos;
        this.length = length;
        this.labelPos = labelPos;
        this.fontSize = fontSize;
        this.rotateValue = rotateValue;

        initArrow(label);
    }

    // Constructor for the arrow given a side view
    public Arrow(SideView sideView, Pane pane, double yPos, boolean isRight, Color colour, String label, double value, double xPos, double length, double labelPos, double fontSize) {
        this.sideView = sideView;
        this.pane = pane;
        this.yPos = yPos;
        this.isRight = isRight;
        this.colour = colour;
        this.value = value;
        this.xPos = xPos;
        this.length = length;
        this.labelPos = labelPos;
        this.fontSize = fontSize;

        initArrow(label);
    }

    // Initialise the arrow
    private void initArrow(String label) {

        // Initialise shapes
        arrowLine = new Line();
        arrowHead = new Polygon();

        if (label == null) arrowLabel = new Text(String.valueOf((int) value) + "m");
        else arrowLabel = new Text(label + ": " + (int) value + "m");

        // Set line properties
        arrowLine.setStroke(colour);
        arrowLine.setStrokeWidth(2);

        // Set colour of label
        arrowLabel.setFill(Color.WHITE);

        arrowHead.setFill(colour);
        Group arrowGroup = new Group(arrowLine, arrowHead,arrowLabel);

        if (topView != null && SettingsController.getRotateBool()) {
            Rotate rotate = new Rotate(rotateValue); //FIXME need to check toggleutton
            rotate.pivotXProperty().bind(pane.widthProperty().divide(2));
            rotate.pivotYProperty().bind(pane.heightProperty().divide(2));
            arrowGroup.getTransforms().add(rotate);
        }
        this.getChildren().addAll(arrowGroup);


        setArrowLayout();

        pane.layoutBoundsProperty().addListener((obs, oldBounds, newBounds) -> setArrowLayout());
    }

    // Set arrow layout
    private void setArrowLayout() {

        // Pane dimensions
        double paneWidth = pane.getLayoutBounds().getWidth();
        double paneHeight = pane.getLayoutBounds().getHeight();

        // Start and end positions
        double startX = topView != null ? topView.getStartRunway() : sideView.getStartRunway();
        double endX = topView != null ? topView.getEndRunway() : sideView.getEndRunway();

        // Get length of the runway in pixels
        double runLengthPix = topView != null ? topView.getEndRunway() - topView.getStartRunway() : sideView.getEndRunway() - sideView.getStartRunway();

        // Arrow size relative to image
        arrowSize = length > 0.05 ? paneHeight * 0.04 : paneHeight * 0.01;

        // Set line position
        if (isRight) {
            startX += xPos * runLengthPix;
            endX = startX + length * runLengthPix;

            // Set line x pos
            arrowLine.setStartX(startX);
            arrowLine.setEndX(endX - arrowSize);

            // Define the arrow shape
            arrowHead.getPoints().setAll(
                    0.0, 0.0,
                    -arrowSize, arrowSize / 4,
                    -arrowSize, -arrowSize / 4
            );

            // Move the arrow to the end of the line
            arrowHead.setLayoutX(endX);
        }
        else {
            endX += -xPos * runLengthPix;
            startX = endX - length * runLengthPix;

            // Set line x pos
            arrowLine.setStartX(startX + arrowSize);
            arrowLine.setEndX(endX);

            // Define the arrow shape
            arrowHead.getPoints().setAll(
                    0.0, 0.0,
                    arrowSize, arrowSize / 4,
                    arrowSize, -arrowSize / 4
            );

            // Move the arrow to the end of the line
            arrowHead.setLayoutX(startX);
        }

        // Position arrow vertically relative to runway
        double yPosToUse;

        if (topView != null) yPosToUse = (yPos >= 0) ? topView.getTopRunway() - yPos * topView.getTopRunway() : topView.getBottomRunway() - yPos * topView.getTopRunway();
        else yPosToUse = (yPos >= 0) ? sideView.getTopRunway() - yPos * sideView.getTopRunway() : sideView.getBottomRunway() - yPos * sideView.getTopRunway();

        // Set line y pos
        arrowLine.setStartY(yPosToUse);
        arrowLine.setEndY(yPosToUse);

        // Set arrow head y pos
        arrowHead.setLayoutY(yPosToUse);

        // Position the lower next to arrow
        arrowLabel.setLayoutX(startX + (endX - startX) * labelPos);
        arrowLabel.setLayoutY(yPosToUse - 5);

        // Adjust font size
        arrowLabel.setFont(Font.font(fontSize * (paneWidth + paneHeight) / 100));
        // Ensure arrow is visible
        arrowHead.toFront();
        arrowLabel.toFront(); // Position label to the left of the arrowhead
    }

    // Get the start x of the arrow
    public double getStartX() { return yPos >= 0 ? arrowLine.getStartX() : arrowLine.getStartX() - arrowSize ; }

    // Get the end x of the arrow
    public double getEndX() { return yPos >= 0 ? arrowLine.getEndX() + arrowSize : arrowLine.getEndX(); }

    // Get the start y of the arrow
    public double getStartY() { return arrowLine.getStartY(); }

    // Get y position of arrow
    public double getYPos() { return yPos; }

}
