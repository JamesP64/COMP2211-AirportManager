package com.softwarecoursework.Controller;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.Model.RunwayCalculator;
import com.softwarecoursework.Utils.ImportExportUtils;  // New import added
import com.softwarecoursework.View1;

import java.io.File;  // New import added
import java.io.IOException;
import java.util.Objects;

public class Controller {

  private final RunwayCalculator model;
  private final View1 view;

  public Controller(RunwayCalculator model, View1 view) {
    this.model = model;
    this.view = view;
  }

  // Runs the program
  public void run() {
    while (true) { //Continue looping until 'break' for while loop
      String input = view.prompt("\nEnter command or type 'exit' to quit: ");//Sends prompt to view to print and expects result
      if (input == null || input.equalsIgnoreCase("exit")) {//When user is terminating program when it recieves 'exit'
        System.out.println("Exiting...");
        break;
      }

      String[] parts = input.split(" ");//Splits the command
      // Modified to allow "Import" and "Export" commands
      if (!Objects.equals(parts[0], "Calculate") && 
          !Objects.equals(parts[0], "Runway") &&
          !Objects.equals(parts[0], "Obstacle") && //Checks that it's one of 3 possible commands
          !Objects.equals(parts[0], "Import") &&
          !Objects.equals(parts[0], "Export") &&
      !Objects.equals(parts[0], "Comparison")) {
        System.out.println("Invalid command 1. Use: Calculate, Runway, Obstacle, Comparison");
        continue;
      }

      String command = parts[0];
      switch (command) {
        case "Calculate":
          handleCalculateCommand(parts);
          break;
        case "Obstacle":
          addObstacle(parts);
          break;
        case "Runway":
          addRunway(parts);
          break;
        case "Import":      // New command branch for Import
          handleImportCommand(parts);
          break;
        case "Export":      // New command branch for Export
          handleExportCommand(parts);
          break;
          case "Comparison":
            handleComparisonCommand(parts);
            break;
        default:
          System.out.println("Invalid command 2. Use: Calculate, Runway, Obstacle, Comparison");
      }
    }
  }

private void handleComparisonCommand(String[] parts) {
    if (parts.length != 3) {
      System.out.println("Invalid Command. Use: Comparison <obstacleName> <runwayName>");
      return;
    }

    try{
String runwayName = parts[2];
String obstacleName = parts[1];
Obstacle obstacle = model.getObstacles().getObstacle(obstacleName);
Runway runway = model.getRunways().getRunway(runwayName);

model.printComparison(runway,obstacle);
    }catch (Exception e){
      System.err.println(e.getMessage());
    }
}

  //Methods to handle each command
  private void handleCalculateCommand(String[] parts) {
    if (parts.length != 3) { // When provided incorrect format
      System.out.println("Invalid command. Use: Calculate <obstacleName> <runwayName>");
      return;
    }

    try {
      String obstacleName = parts[1];
      String runwayName = parts[2];
      Obstacle obstacle = model.getObstacles().getObstacle(obstacleName);
      Runway runway = model.getRunways().getRunway(runwayName);

      model.printBreakdown(runway, obstacle);
    } catch (Exception e) { // If inputs are not correct
      System.err.println(e.getMessage());
    }
  }

  private void addObstacle(String[] parts) {
    if (parts.length != 5) { // When provided incorrect format
      System.out.println("Invalid command. Use: Obstacle <obstacleName> <height> <leftThresholdDist> <rightThresholdDist>");
      return;
    }

    try {
      String obstacleName = parts[1];
      int height = Integer.parseInt(parts[2]);
      int leftThresholdDist = Integer.parseInt(parts[3]);
      int rightThresholdDist = Integer.parseInt(parts[4]);
      model.getObstacles().addObstacle(new Obstacle(obstacleName, height, leftThresholdDist, rightThresholdDist));
      System.out.println("Added obstacle " + obstacleName);
    } catch (IOException e) { // If inputs are not correct
      System.out.println("Error 404 : " + e.getMessage());
    } catch (Exception e) {
      System.err.println(e.getMessage());
    }
  }

  private void addRunway(String[] parts) {
    if (parts.length != 21) { // When provided incorrect format
      System.out.println("Invalid command. Use: Runway <runwayName> <runwayNum> <runwayLetter> <TORA> <TODA> <ASDA> <LDA> <displaceThreshold> <Stopway> <Clearway> ; <runwayNum2> <runwayLetter2> <TORA2> <TODA2> <ASDA2> <LDA2> <displaceThreshold2> <Stopway2> <Clearway2>");
      return;
    }

    try {
      String runwayName = parts[1];

      int runwayNum = Integer.parseInt(parts[2]);
      String runwayLetter = parts[3];
      int tora1 = Integer.parseInt(parts[4]);
      int toda1 = Integer.parseInt(parts[5]);
      int asda1 = Integer.parseInt(parts[6]);
      int lda1 = Integer.parseInt(parts[7]);
      int displaceThreshold1 = Integer.parseInt(parts[8]);
      int stopwayNum1 = Integer.parseInt(parts[9]);
      int clearway1 = Integer.parseInt(parts[10]);

      int runwayNum2 = Integer.parseInt(parts[12]);
      String runwayLetter2 = parts[13];
      int tora2 = Integer.parseInt(parts[14]);
      int toda2 = Integer.parseInt(parts[15]);
      int asda2 = Integer.parseInt(parts[16]);
      int lda2 = Integer.parseInt(parts[17]);
      int displaceThreshold2 = Integer.parseInt(parts[18]);
      int stopwayNum2 = Integer.parseInt(parts[19]);
      int clearway2 = Integer.parseInt(parts[20]);

      // Ensure left and right runway are in correct order
      if (runwayLetter.equals("L")) {
        model.getRunways().addRunway(new Runway(runwayName,
            new DirectedRunway(runwayNum, runwayLetter, tora1, toda1, asda1, lda1, displaceThreshold1, stopwayNum1, clearway1),
            new DirectedRunway(runwayNum2, runwayLetter2, tora2, toda2, asda2, lda2, displaceThreshold2, stopwayNum2, clearway2)));
      } else {
        model.getRunways().addRunway(new Runway(runwayName,
            new DirectedRunway(runwayNum2, runwayLetter2, tora2, toda2, asda2, lda2, displaceThreshold2, stopwayNum2, clearway2),
            new DirectedRunway(runwayNum, runwayLetter, tora1, toda1, asda1, lda1, displaceThreshold1, stopwayNum1, clearway1)));
      }

      System.out.println("Added runway " + runwayName);
    } catch (Exception e) { // If inputs are not correct
      System.err.println(e.getMessage());

    }
  }

  // New method for "Import" command
  private void handleImportCommand(String[] parts) {
    if (true) { //parts.length != 2
//      System.out.println("Invalid command. Use: Import <filePath>");
      System.out.println("Feature is not available");
      return;
    }
    try {
      String filePath = parts[1];
      File xmlFile = new File(filePath);
      // Use the utility class to import data, passing standard List from model's collections
      ImportExportUtils.importObstaclesAndRunways(xmlFile, model.getObstacles().getObstacleList(), model.getRunways().getRunways());
      System.out.println("Imported data from " + filePath);
    } catch (Exception e) {
      System.err.println("Import failed: " + e.getMessage());
    }
  }

  // New method for "Export" command
  private void handleExportCommand(String[] parts) {
    if (true) { //parts.length != 2
//      System.out.println("Invalid command. Use: Export <filePath>");
      System.out.println("Feature is not available");
      return;
    }
    try {
      String filePath = parts[1];
      File outputFile = new File(filePath);
      // Use the utility class to export data, passing standard List from model's collections
      ImportExportUtils.exportObstaclesAndRunways(outputFile, model.getObstacles().getObstacleList(), model.getRunways().getRunways());
      System.out.println("Exported data to " + filePath);
    } catch (Exception e) {
      System.err.println("Export failed: " + e.getMessage());
    }
  }
}