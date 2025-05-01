package com.softwarecoursework.View;

import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.View.Overlay.RunwayStrip;
import javafx.geometry.Bounds;
import javafx.geometry.VPos;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class SideView {

  private final Pane pane;

  private Runway runway; // The reference to the runway that the view is based on
  private double runwayLength; // The length of the current runway

  private Rectangle runwayStrip;
  private Rectangle ground; // The ground below the runway
  private Rectangle sky; // The sky above the runway
  private Text leftLabel; //labels to hold the runway numbers
  private Text rightLabel;

  // Height and width of the top view in metres (used to size things)
  private double height;
  private double width;
  private double padding;

  // Strip end length as percentage of pane length
  private double stripEnd;
  private double runwayHeight;
  private double runwayAndAreaLen;
  private int leftNo = 0;
  private int rightNo = 0;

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
    runwayHeight = 25 / height; // runway height is 25m for this (random but good for visuals)
    runwayAndAreaLen = (runwayLength + 2 * 60) / width; // The length of the whole runway and area

    // Initialise shapes
    runwayStrip = new Rectangle();
    ground = new Rectangle();
    sky = new Rectangle();
    leftLabel = new Text();
    rightLabel = new Text();

    // Try to load a runway-appropriate font, fall back to system sans-serif
    try {
      Font runwayFont = Font.font("Eurostile", FontWeight.BOLD, 24);
      leftLabel.setFont(runwayFont);
      rightLabel.setFont(runwayFont);
      leftLabel.setTextOrigin(VPos.CENTER);
      rightLabel.setTextOrigin(VPos.CENTER);
      leftLabel.setFill(Color.WHITE);
      rightLabel.setFill(Color.WHITE);
    } catch (Exception e) {
      System.err.println("Not able to find Eurostile");
      //if Eurostile isn't available
      Font fallbackFont = Font.font(24);
      leftLabel.setFont(fallbackFont);
      rightLabel.setFont(fallbackFont);
    }

    runwayStrip.setFill(Color.GREY);
    ground.setFill(Color.GREEN);
    sky.setFill(Color.BLUE);

    pane.setStyle("-fx-background-color: green;");

    pane.getChildren().addAll(ground, sky, runwayStrip, leftLabel, rightLabel);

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

    System.out.println("Side View Runway Length: " + runwayLength + " Actual Length: " + (actualRunStripWidth / paneWidth * width));

    // Runway strip
    runwayStrip.setWidth(actualRunStripWidth);
    runwayStrip.setHeight(runwayHeight * paneHeight);
    runwayStrip.setX(runStripOffset);
    runwayStrip.setY((paneHeight - (runwayHeight * paneHeight)) / 2 + (runwayHeight * paneHeight) / 2);

    //Labels
    leftLabel.setText(String.format("%02d", leftNo));
    rightLabel.setText(String.format("%02d", rightNo));

    //Label Positioning
    Bounds rb = rightLabel.getLayoutBounds();
    double startX  = runwayStrip.getX();
    double endX    = startX + runwayStrip.getWidth();
    double stripY  = runwayStrip.getY();
    double textY   = stripY + 12;

    leftLabel .setX(startX + 5);
    leftLabel .setY(textY);

    rightLabel.setX(endX - rb.getWidth() - 5);
    rightLabel.setY(textY);
  }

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

  // Get y pos of top of runway
  public double getTopRunway() { return runwayStrip.getY(); }

  // Get y pos of bottom of runway
  public double getBottomRunway() { return runwayStrip.getY() + runwayStrip.getHeight(); }

  // Get x pos of start of runway
  public double getStartRunway() { return runwayStrip.getX(); }

  // Get x pos of end of runway
  public double getEndRunway() { return runwayStrip.getX() + runwayStrip.getWidth(); }

  // Get y pos of centre of runway
  public double getCentreRunway() { return runwayStrip.getY() + runwayStrip.getHeight() / 2; }

    // Get the runway length in metres
    public double getRunwayLengthMetres() { return runwayLength; }

    // Get the runway length in pixels
    public double getRunwayLengthPixels() { return runwayLength / width * pane.getWidth(); }

  // Get the view width in metres
  public double getViewWidth() { return width; }

  // Get the view height in metres
  public double getViewHeight() { return height; }
}