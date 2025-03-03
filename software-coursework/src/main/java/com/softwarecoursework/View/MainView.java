package com.softwarecoursework.View;

import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MainView extends VBox 
{
    public MainView() 
    {
        Label title = new Label("Runway Management System");
        Button startButton = new Button("Start");

        this.getChildren().addAll(title, startButton);
    }
}
