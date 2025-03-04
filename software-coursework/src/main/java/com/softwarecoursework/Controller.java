package com.softwarecoursework;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.Model.RunwayCalculator;
import java.io.IOException;
import java.util.Objects;

public class Controller {

  private final RunwayCalculator model;
  private final View1 view;

  public Controller(RunwayCalculator model, View1 view) {
    this.model = model;
    this.view = view;
  }

  //Runs the program
  public void run() {
    while (true) { //Continue looping until 'break' for while loop
      String input = view.prompt("\n Enter command or type 'exit' to quit: "); //Sends prompt to view to print and expects result
      if (input == null || input.equalsIgnoreCase("exit")) { //When user is terminating program when it recieves 'exit'
        System.out.println("Exiting...");
        break;
      }

      String[] parts = input.split(" "); //Splits the command
      if (!Objects.equals(parts[0], "Calculate") && !Objects.equals(parts[0], "Runway")
          && !Objects.equals(parts[0], "Obstacle")) { //Checks that it's one of 3 possible commands
        System.out.println("Invalid command 1. Use: Calculate, Runway, Obstacle");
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
        default:
          System.out.println("Invalid command 2. Use: Calculate, Runway, Obstacle");
      }
    }
  }

  //Methods to handle each command
  private void handleCalculateCommand(String[] parts) {
    if (parts.length != 3) { //When provided incorrect format
      System.out.println("Invalid command. Use: Calculate <obstacleName> <runwayName>");
      return;
    }

    try {
      String obstacleName = parts[1];
      String runwayName = parts[2];
      Obstacle obstacle = model.getObstacles().getObstacle(obstacleName);
      Runway runway = model.getRunways().getRunway(runwayName);

      model.recalculateValues(runway, obstacle);

    } catch (Exception e) { //If inputs are not correct
      System.out.println(e.getMessage());
    }
  }

  private void addObstacle(String[] parts) {
    if (parts.length != 5) { //When provided incorrect format
      System.out.println(
          "Invalid command. Use: Obstacle <obstacleName> <height> <leftThresholdDist> <rightThresholdDist>");
      return;
    }

    try {
      String obstacleName = parts[1];
      int height = Integer.parseInt(parts[2]);
      int leftThresholdDist = Integer.parseInt(parts[3]);
      int rightThresholdDist = Integer.parseInt(parts[4]);
      model.getObstacles()
          .addObstacle(new Obstacle(obstacleName, height, leftThresholdDist, rightThresholdDist));
      System.out.println("Added obstacle " + obstacleName);
    } catch (IOException e) { //If inputs are not correct
      System.out.println("Error 404 : " + e.getMessage());
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  private void addRunway(String[] parts) {
    if (parts.length != 21) { //When provided incorrect format
      System.out.println(
          "Invalid command. Use: Runway <runwayName> <runwayNum> <runwayLetter> <TORA> <TODA> <ASDA> <LDA> <displaceThreshold> <Stopway> <Clearway> ; <runwayNum2> <runwayLetter2> <TORA2> <TODA2> <ASDA2> <LDA2> <displaceThreshold2> <Stopway2> <Clearway2>");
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

      

      // Ensure left and right runway are in correct way
      if (runwayLetter.equals("L"))
      {
        model.getRunways().addRunway(new Runway(runwayName,
          new DirectedRunway(runwayNum, runwayLetter, tora1, toda1, asda1, lda1, displaceThreshold1,
              stopwayNum1, clearway1),
          new DirectedRunway(runwayNum2, runwayLetter2, tora2, toda2, asda2, lda2,
              displaceThreshold2, stopwayNum2, clearway2)));
      }
      else
      {
        model.getRunways().addRunway(new Runway(runwayName,
          new DirectedRunway(runwayNum2, runwayLetter2, tora2, toda2, asda2, lda2,
              displaceThreshold2, stopwayNum2, clearway2),
          new DirectedRunway(runwayNum, runwayLetter, tora1, toda1, asda1, lda1, displaceThreshold1,
          stopwayNum1, clearway1)));
      }

      System.out.println("Added runway " + runwayName);
    } catch (Exception e) { //If inputs are not correct
      System.out.println(e.getMessage());
    }

    //NOTE: Must edit the catch
  }

}
