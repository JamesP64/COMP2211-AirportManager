package com.softwarecoursework;

import com.softwarecoursework.View.MainView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class App extends Application
{
    @Override
    public void start(Stage primaryStage)
    {
        primaryStage.setTitle("Airport Runway Redeclaration");

        BorderPane root = new BorderPane();
        root.setCenter(new MainView());

        Scene scene = new Scene(root,800,600);

        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
