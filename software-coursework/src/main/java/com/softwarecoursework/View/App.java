package com.softwarecoursework.View;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application
{
    @Override
    public void start(Stage primaryStage) throws IOException
    {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Login.fxml"));
        AnchorPane root = loader.load();

        Scene scene = new Scene(root, 600, 400);
        primaryStage.setTitle("Airport Runway Redeclaration");
        primaryStage.setScene(scene);

        primaryStage.show();
    }
}
