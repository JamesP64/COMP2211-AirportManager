package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class ObstacleTest {
    @Test
        //obstacle with valid input
    void obstacleValid() throws Exception {
        System.out.println("-----Starting obstacleValid test-----");

        System.out.println("Creating a new obstacle...");
        System.out.println("");
        Obstacle obstacle = new Obstacle("aircraft",10000,-200,300);

        System.out.println("Expected obstacle name: aircraft");
        assertEquals("aircraft",obstacle.getName());
        System.out.println("Obstacle name verified: " + obstacle.getName());
        System.out.println("");

        System.out.println("Expected obstacle height: 10000");
        assertEquals(10000,obstacle.getHeight());
        System.out.println("Obstacle height verified: " + obstacle.getHeight());
        System.out.println("");

        System.out.println("Expected obstacle left threshold distance: -200");
        assertEquals(-200,obstacle.getLeftThresholdDistance());
        System.out.println("Obstacle left threshold distance verified: " + obstacle.getLeftThresholdDistance());
        System.out.println("");

        System.out.println("Expected obstacle right threshold distance: 300");
        assertEquals(300,obstacle.getRightThresholdDistance());
        System.out.println("Obstacle right threshold distance verified: " + obstacle.getRightThresholdDistance());
        System.out.println("");
    }

    @Test
        //obstacle with invalid height
    void obstacleInvalidHeight(){
        System.out.println("");
        System.out.println("-----Starting obstacleInvalidHeight test-----");

        System.out.println("Creating an obstacle with negative height");
        IOException exception = assertThrows(IOException.class, () -> {
            new Obstacle("aircraft", -10000, -200,300);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("Negative Height", exception.getMessage());
    }

    @Test
        //obstacle with null name
    void obstacleInvalidNameNull(){
        System.out.println("");
        System.out.println("-----Starting obstacleInvalidNameNull test-----");

        System.out.println("Creating an obstacle with a null name");
        IOException exception = assertThrows(IOException.class, () -> {
            new Obstacle(null,10000,-200,300);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("Empty Name or Null",exception.getMessage());
    }

    @Test
        //obstacle with empty name
    void obstacleInvalidNameEmpty(){
        System.out.println("");
        System.out.println("-----Starting obstacleInvalidNameEmpty test-----");

        System.out.println("Creating an obstacle with an empty name");
        IOException exception = assertThrows(IOException.class, () -> {
            new Obstacle("",10000,-200,300);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("Empty Name or Null",exception.getMessage());
    }
}