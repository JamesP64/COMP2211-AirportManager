package com.softwarecoursework.view;

import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MainView extends VBox
{
    public MainView()
    {
        Label title = new Label("Airport Runway Redeclaration");
        Button startButton = new Button("Start");

        this.getChildren().addAll(title, startButton);
    }
}
