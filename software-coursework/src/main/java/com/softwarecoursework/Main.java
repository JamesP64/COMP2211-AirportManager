package com.softwarecoursework;

import com.softwarecoursework.Model.*;

import com.softwarecoursework.View.Controllers.LoginController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application{

  public static void main(String[] args) {
    launch(args);

  }


  public void start(Stage primaryStage) throws Exception {

      FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/login.fxml"));
      Parent root = loader.load();

      primaryStage.setTitle("Runway Management System - Login");
      Scene scene = new Scene(root, 1100, 700);

      primaryStage.setScene(scene);
      primaryStage.setMinWidth(400);
      primaryStage.setMinHeight(300);
      primaryStage.setResizable(true);
      primaryStage.show();
  }
}