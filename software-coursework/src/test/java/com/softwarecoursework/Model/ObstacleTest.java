package com.softwarecoursework.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import org.junit.jupiter.api.Test;

class ObstacleTest {

  @Test
    //obstacle with valid input
  void obstacleValid() throws Exception {
    System.out.println("-----Starting obstacleValid test-----");

    System.out.println("Creating a new obstacle...\n");

    Obstacle obstacle = new Obstacle("aircraft", 10000, -200, 300, 10);

    System.out.println("Expected obstacle name: aircraft");
    assertEquals("aircraft", obstacle.getName());
    System.out.println("Obstacle name verified: " + obstacle.getName() + "\n");

    System.out.println("Expected obstacle height: 10000");
    assertEquals(10000, obstacle.getHeight());
    System.out.println("Obstacle height verified: " + obstacle.getHeight() + "\n");

    System.out.println("Expected obstacle left threshold distance: -200");
    assertEquals(-200, obstacle.getLeftThresholdDistance());
    System.out.println(
        "Obstacle left threshold distance verified: " + obstacle.getLeftThresholdDistance() + "\n");

    System.out.println("Expected obstacle right threshold distance: 300");
    assertEquals(300, obstacle.getRightThresholdDistance());
    System.out.println(
        "Obstacle right threshold distance verified: " + obstacle.getRightThresholdDistance()
            + "\n");

    System.out.println("Expected obstacle centre line distance: 10");
    assertEquals(10, obstacle.getCentreLineDistance());
    System.out.println(
        "Obstacle centre line distance verified: " + obstacle.getCentreLineDistance() + "\n");

  }

  @Test
    //obstacle with invalid height
  void obstacleInvalidHeight() {

    System.out.println("\n-----Starting obstacleInvalidHeight test-----");

    System.out.println("Creating an obstacle with negative height");
    IOException exception = assertThrows(IOException.class, () -> {
      new Obstacle("aircraft", -10000, -200, 300, 10);
    });
    System.out.println("Caught exception: " + exception.getMessage());
    assertEquals("Negative Height", exception.getMessage());
  }

  @Test
    //obstacle with null name
  void obstacleInvalidNameNull() {
    System.out.println("\n-----Starting obstacleInvalidNameNull test-----");

    System.out.println("Creating an obstacle with a null name");
    IOException exception = assertThrows(IOException.class, () -> {
      new Obstacle(null, 10000, -200, 300, 19);
    });
    System.out.println("Caught exception: " + exception.getMessage());
    assertEquals("Empty Name or Null", exception.getMessage());
  }

  @Test
    //obstacle with empty name
  void obstacleInvalidNameEmpty() {
    System.out.println("\n-----Starting obstacleInvalidNameEmpty test-----");

    System.out.println("Creating an obstacle with an empty name");
    IOException exception = assertThrows(IOException.class, () -> {
      new Obstacle("", 10000, -200, 300, 10);
    });
    System.out.println("Caught exception: " + exception.getMessage());
    assertEquals("Empty Name or Null", exception.getMessage());
  }

}