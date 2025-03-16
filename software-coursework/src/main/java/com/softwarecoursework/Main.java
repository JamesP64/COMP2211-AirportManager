package com.softwarecoursework;

import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import com.softwarecoursework.Model.*;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application{

  public static void main(String[] args) {
    launch(args);

    /*
    View1 view = new View1(new InputStreamReader(System.in)); //Create a new commandline view
    ObstacleList predefinedobstacleList = null;
    try {
      predefinedobstacleList = new ObstacleList();
      addpredefinedlist(predefinedobstacleList);
    } catch (Exception e) {
      System.err.println(e.getMessage());;
    }
    RunwayCalculator model = new RunwayCalculator(new RunwayList(),
        predefinedobstacleList); //Can have a predefined obstacle list. Will need to ask supervisor at meeting to get such list
    model.addObserver(view); //So that model can notify view to update or print prompts
    Controller controller = new Controller(model,
        view); //Binds the model and view with the controller as the mediator between the two
    //controller.run(); */

  }


  public void start(Stage primaryStage) throws Exception {

      // Directed runways based on example calculations at heathrow
      DirectedRunway R09 = new DirectedRunway(9, "R", 3660, 3660, 3660, 3353, 307, 0, 0);
      DirectedRunway L27 = new DirectedRunway(27, "L", 3660, 3660, 3660, 3660, 0, 0, 0);
      DirectedRunway L09 = new DirectedRunway(9, "L", 3902, 3902, 3902, 3595, 306, 0, 0);
      DirectedRunway R27 = new DirectedRunway(27, "R", 3884, 3962, 3884, 3884, 0, 0, 0);

      // Scenario 1
      Runway scenario1 = new Runway("L09/R27", L09, R27);
      Obstacle obstacle1 = new Obstacle("plane", 12, -50, 3646);

      List<Runway> scenario1RunwayList = new ArrayList<>();
      scenario1RunwayList.add(scenario1);
      RunwayList scenario1List = new RunwayList(scenario1RunwayList);

      List<Obstacle> obstacle1ObstacleList = new ArrayList<>();
      obstacle1ObstacleList.add(obstacle1);
      ObstacleList obstacle1List = new ObstacleList(obstacle1ObstacleList);

      RunwayCalculator runwayCalculator = new RunwayCalculator(scenario1List,obstacle1List);

      runwayCalculator.recalculateValues(scenario1, obstacle1);

      CalculationBreakdown awayBreakdown = runwayCalculator.getAwayBreakdown();
      CalculationBreakdown towardsBreakdown = runwayCalculator.getTowardsBreakdown();

      FXMLLoader loader = new FXMLLoader(getClass().getResource("/login.fxml"));
      Parent root = loader.load();

      LoginController loginController = loader.getController();
      loginController.setAwayBreakdown(awayBreakdown);
      loginController.setTowardsBreakdown(towardsBreakdown);

      primaryStage.setTitle("Runway Management System - Login");
      Scene scene = new Scene(root, 1100, 700);

      primaryStage.setScene(scene);
      primaryStage.setMinWidth(400);
      primaryStage.setMinHeight(300);
      primaryStage.setResizable(true);
      primaryStage.show();
  }
}
/*
private static void addpredefinedlist(ObstacleList predefinedobstacleList) throws Exception {
  predefinedobstacleList.addObstacle(new Obstacle("o1", 12, -50, 3646));
  predefinedobstacleList.addObstacle(new Obstacle("o2", 25, 500, 2853));
  predefinedobstacleList.addObstacle(new Obstacle("o3", 15, 3203, 150));
  predefinedobstacleList.addObstacle(new Obstacle("o4", 20, 3546, 50));
}
*/


//      RunwayCalculator runwayCalculator = new RunwayCalculator();
//
//      // Directed runways based on example calculations at heathrow
//      DirectedRunway R09 = new DirectedRunway(9, "R", 3660, 3660, 3660, 3353, 307, 0, 0);
//      DirectedRunway L27 = new DirectedRunway(27, "L", 3660, 3660, 3660, 3660, 0, 0, 0);
//      DirectedRunway L09 = new DirectedRunway(9, "L", 3902, 3902, 3902, 3595, 306, 0, 0);
//      DirectedRunway R27 = new DirectedRunway(27, "R", 3884, 3962, 3884, 3884, 0, 0, 0);
//
//      // Scenario 1
//      Runway scenario1 = new Runway(L09, R27);
//      Obstacle obstacle1 = new Obstacle("plane", 12, -50, 3646);
//      runwayCalculator.recalculateValues(scenario1, obstacle1);
//
//      CalculationBreakdown awayBreakdown = runwayCalculator.getAwayBreakdown();
//      CalculationBreakdown towardsBreakdown = runwayCalculator.getTowardsBreakdown();
//
//      System.out.println(awayBreakdown.getTORACalculation().get() + "\n" + awayBreakdown.getASDACalculation().get() + "\n" + awayBreakdown.getTODACalculation().get() + "\n" + awayBreakdown.getLDACalculation().get());
//      System.out.println("\n\n\n");
//      System.out.println(towardsBreakdown.getTODACalculation().get() + "\n" + towardsBreakdown.getASDACalculation().get() + "\n" + towardsBreakdown.getTODACalculation().get() + "\n" + towardsBreakdown.getLDACalculation().get());
//
//      App.launch(App.class, args);

// Scenario 1 Display Values
      /*
      System.out.println("\n\n\n Scenario 1:");
      System.out.println("09L (Take Off Away, Landing Over)");
      System.out.println("Reduced TORA is: " + L09.getReducedTora());
      System.out.println("Reduced ASDA is: " + L09.getReducedAsda());
      System.out.println("Reduced TODA is: " + L09.getReducedToda());
      System.out.println("Reduced LDA is: " + L09.getReducedLda());
      
      System.out.println("\n27R (Take Off Towards, Landing Towards)");
      System.out.println("Reduced TORA is: " + R27.getReducedTora());
      System.out.println("Reduced ASDA is: " + R27.getReducedAsda());
      System.out.println("Reduced TODA is: " + R27.getReducedToda());
      System.out.println("Reduced LDA is: " + R27.getReducedLda());

      // Scenario 2
      Runway scenario2 = new Runway(L27, R09);
      Obstacle obstacle2 = new Obstacle("plane", 25, 500, 2853);
      runwayCalculator.recalculateValues(scenario2, obstacle2);

      // Scenario 2 Display Values
      System.out.println("\n\n\n Scenario 2:");
      System.out.println("09R (Take Off Towards, Landing Towards)");
      System.out.println("Reduced TORA is: " + R09.getReducedTora());
      System.out.println("Reduced ASDA is: " + R09.getReducedAsda());
      System.out.println("Reduced TODA is: " + R09.getReducedToda());
      System.out.println("Reduced LDA is: " + R09.getReducedLda());
      
      System.out.println("\n27L (Take off Away, Landing Over)");
      System.out.println("Reduced TORA is: " + L27.getReducedTora());
      System.out.println("Reduced ASDA is: " + L27.getReducedAsda());
      System.out.println("Reduced TODA is: " + L27.getReducedToda());
      System.out.println("Reduced LDA is: " + L27.getReducedLda());

      // Scenario 3
      Runway scenario3 = new Runway(L27, R09);
      Obstacle obstacle3 = new Obstacle("plane", 15, 3203, 150);
      runwayCalculator.recalculateValues(scenario3, obstacle3);

      // Scenario 3 Display Values
      System.out.println("\n\n\n Scenario 3:");
      System.out.println("09R (Take Off Away, Landing Over)");
      System.out.println("Reduced TORA is: " + R09.getReducedTora());
      System.out.println("Reduced ASDA is: " + R09.getReducedAsda());
      System.out.println("Reduced TODA is: " + R09.getReducedToda());
      System.out.println("Reduced LDA is: " + R09.getReducedLda());
      
      System.out.println("\n27L (Take Off Towards, Landing Towards)");
      System.out.println("Reduced TORA is: " + L27.getReducedTora());
      System.out.println("Reduced ASDA is: " + L27.getReducedAsda());
      System.out.println("Reduced TODA is: " + L27.getReducedToda());
      System.out.println("Reduced LDA is: " + L27.getReducedLda());

      // Scenario 4
      Runway scenario4 = new Runway(L09, R27);
      Obstacle obstacle4 = new Obstacle("plane", 20, 3546, 50);
      runwayCalculator.recalculateValues(scenario4, obstacle4);

      // Scenario 4 Display Values
      System.out.println("\n\n\n Scenario 4:");
      System.out.println("09L (Take Off Towards, Landing Towards)");
      System.out.println("Reduced TORA is: " + L09.getReducedTora());
      System.out.println("Reduced ASDA is: " + L09.getReducedAsda());
      System.out.println("Reduced TODA is: " + L09.getReducedToda());
      System.out.println("Reduced LDA is: " + L09.getReducedLda());
      
      System.out.println("\n27R (Take off Away, Landing Over)");
      System.out.println("Reduced TORA is: " + R27.getReducedTora());
      System.out.println("Reduced ASDA is: " + R27.getReducedAsda());
      System.out.println("Reduced TODA is: " + R27.getReducedToda());
      System.out.println("Reduced LDA is: " + R27.getReducedLda());
      */

//launch(args);
