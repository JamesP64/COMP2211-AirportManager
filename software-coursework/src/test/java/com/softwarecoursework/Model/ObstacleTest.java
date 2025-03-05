package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class ObstacleTest {
    @Test
    //obstacle with valid input
    void obstacleValid() throws Exception {
        Obstacle obstacle = new Obstacle("aircraft",10000,-200,300);

        assertEquals("aircraft",obstacle.getName());
        assertEquals(10000,obstacle.getHeight());
        assertEquals(-200,obstacle.getLeftThresholdDistance());
        assertEquals(300,obstacle.getRightThresholdDistance());
    }

    @Test
    //obstacle with invalid height
    void obstacleInvalidHeight(){
        IOException exception = assertThrows(IOException.class, () -> {
            new Obstacle("aircraft", -10000, -200,300);
        });
        assertEquals("Negative Height", exception.getMessage());
    }

    @Test
    //obstacle with null name
    void obstacleInvalidNameNull(){
        IOException exception = assertThrows(IOException.class, () -> {
            new Obstacle(null,10000,-200,300);
        });
        assertEquals("Empty Name or Null",exception.getMessage());
    }

    @Test
    //obstacle with empty name
    void obstacleInvalidNameEmpty(){
        IOException exception = assertThrows(IOException.class, () -> {
            new Obstacle("",10000,-200,300);
        });
        assertEquals("Empty Name or Null",exception.getMessage());
    }
}