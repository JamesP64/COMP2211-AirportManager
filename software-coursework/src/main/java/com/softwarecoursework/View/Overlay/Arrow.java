package com.softwarecoursework.View.Overlay;

import com.softwarecoursework.View.TopView;
import javafx.scene.Group;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class Arrow extends Group {

    private Line arrowLine;
    private Polygon arrowHead;
    private Text arrowLabel;

    private final TopView topView;
    private final Pane pane;


    private double yPos;
    private boolean isRight; // Is the arrow pointing left or right
    private Color colour;
    private double value;
    private double length;
    private double labelPos;
    private double arrowSize;

    // Constructor for the arrow
    public Arrow(TopView topView, Pane pane, double yPos, boolean isRight, Color colour, String label, double value, double length, double labelPos) {
        this.topView = topView;
        this.pane = pane;
        this.yPos = yPos;
        this.isRight = isRight;
        this.colour = colour;
        this.value = value;
        this.length = length;
        this.labelPos = labelPos;

        initArrow(label);
    }

    // Initialise the arrow
    private void initArrow(String label) {

        // Initialise shapes
        arrowLine = new Line();
        arrowHead = new Polygon();
        arrowLabel = new Text(label + ": " + value);

        // Set line properties
        arrowLine.setStroke(colour);
        arrowLine.setStrokeWidth(2);

        // Set colour of label
        arrowLabel.setFill(Color.WHITE);

        arrowHead.setFill(colour);


        this.getChildren().addAll(arrowHead, arrowLine, arrowLabel);

        setArrowLayout();

        pane.layoutBoundsProperty().addListener((obs, oldBounds, newBounds) -> setArrowLayout());
    }

    // Set arrow layout
    private void setArrowLayout() {

        // Pane dimensions
        double paneWidth = pane.getLayoutBounds().getWidth();
        double paneHeight = pane.getLayoutBounds().getHeight();

        // Start and end positions
        double startX = topView.getStartRunway();
        double endX = topView.getEndRunway();

        //double midY = imageViewHeight / 2 + yPos;

        // Arrow size relative to image
        arrowSize = paneHeight * 0.05;

        // Set line position
        if (isRight) {
           endX += (length - 1) * (topView.getEndRunway() - topView.getStartRunway());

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
            startX += (length - 1) * (topView.getStartRunway() - topView.getEndRunway());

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
        double yPosToUse = (yPos >= 0) ? topView.getTopRunway() - yPos * topView.getTopRunway() : topView.getBottomRunway() - yPos * topView.getTopRunway();

        // Set line y pos
        arrowLine.setStartY(yPosToUse);
        arrowLine.setEndY(yPosToUse);

        // Set arrow head y pos
        arrowHead.setLayoutY(yPosToUse);

        // Move the arrow to the end of the line
        //arrowLine.setTranslateY(yPosToUse);

        // Position the lower next to arrow
        arrowLabel.setLayoutX(startX + (endX - startX) * labelPos);
        arrowLabel.setLayoutY(yPosToUse - 5);

        // Adjust font size
        arrowLabel.setFont(Font.font((paneWidth + paneHeight) / 100));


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
