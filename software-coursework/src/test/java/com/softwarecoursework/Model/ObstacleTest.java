package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ObstacleTest {
    @Test
    //obstacle with valid input
    void obstacleValid(){
        Obstacle obstacle = new Obstacle("aircraft",10000,-200,300);

        assertEquals("aircraft",obstacle.getName());
        assertEquals(10000,obstacle.getHeight());
        assertEquals(-200,obstacle.getLeftThresholdDistance());
        assertEquals(300,obstacle.getRightThresholdDistance());
    }

    @Test
    //obstacle with invalid height
    void obstacleInvalidHeight(){
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Obstacle("aircraft", -10000, -200,300);
        });
        assertEquals("height is invalid as it is -10000 and should be greater than 0", exception.getMessage());
    }

    @Test
    //obstacle with null name
    void obstacleInvalidNameNull(){
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Obstacle(null,10000,-200,300);
        });
        assertEquals("name is invalid as it is null or empty",exception.getMessage());
    }

    @Test
    //obstacle with empty name
    void obstacleInvalidNameEmpty(){
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Obstacle("",10000,-200,300);
        });
        assertEquals("name is invalid as it is null or empty",exception.getMessage());
    }
}