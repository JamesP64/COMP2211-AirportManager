package com.softwarecoursework.View;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;

public class TopView {

    private final Pane pane;

    private Rectangle runway;
    private Polygon clearedArea;
    private Rectangle grass;

    // Constructor for top view, will initialise the view
    public TopView(Pane pane) {
        this.pane = pane;
        initView();
    }

    // Initialise the view
    private void initView() {

        // Initialise shapes
        runway = new Rectangle();
        clearedArea = new Polygon();
        grass = new Rectangle();

        runway.setId("background-runway");
        grass.setId("background-grass");
        clearedArea.setId("background-cleared-area");

        runway.setFill(Color.GREY);
        clearedArea.setFill(Color.DARKBLUE);
        grass.setFill(Color.DARKGREEN);

        pane.getChildren().addAll(grass, clearedArea, runway);

        pane.layoutBoundsProperty().addListener((observable, oldValue, newValue) -> {

            double paneWidth = pane.getWidth();
            double paneHeight = pane.getHeight();

            grass.setWidth(paneWidth);
            grass.setHeight(paneHeight);

            clearedArea.getPoints().setAll(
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

            runway.setWidth(0.9 * paneWidth);
            runway.setHeight(paneHeight / 4);
            runway.setX(0.05 * paneWidth);
            runway.setY(0.375 * paneHeight);

        });
    }

    // Get y pos of top of runway
    public double getTopRunway() { return runway.getY(); }

    // Get y pos of bottom of runway
    public double getBottomRunway() { return runway.getY() + runway.getHeight(); }

    // Get x pos of start of runway
    public double getStartRunway() { return runway.getX(); }

    // Get x pos of end of runway
    public double getEndRunway() { return runway.getX() + runway.getWidth(); }


}
