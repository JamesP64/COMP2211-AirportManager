package com.softwarecoursework.View.Overlay;

import com.softwarecoursework.View.Overlay.Arrow;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;

// Guidelines for the overlay
public class Guideline extends Line {

    private final Arrow arrow;
    private final boolean isLeft;

    public Guideline(Arrow arrow, boolean isLeft) {
        this.arrow = arrow;
        this.isLeft = isLeft;

        this.setStroke(Color.WHITE);
        this.setStrokeWidth(1);
        this.getStrokeDashArray().addAll(5d, 5d);
    }

    // Get the arrow associated to the guideline
    public Arrow getArrow() { return arrow; }

    // Get the left or right of guideline
    public boolean isLeft() { return isLeft; }

}
