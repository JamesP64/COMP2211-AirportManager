package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
class ObstacleListTest {

    @Test
        // adding objects to the list
    void addObject() throws Exception {
        System.out.println("-----Starting addObject test-----");

        System.out.println("Creating a new obstacle...");
        System.out.println("");
        Obstacle obstacle = new Obstacle("aircraft",10000,-200,50);

        System.out.println("Creating a new obstacle list...");
        System.out.println("");
        ObstacleList obstacleList = ObstacleList.getInstance();
        obstacleList.addObstacle(obstacle);

        List<Obstacle> obstacles = obstacleList.getObstacleList();
        System.out.println("Testing obstacle is added to obstacle list");
        System.out.println("Expected obstacle list size: 1");
        assertEquals(1,obstacles.size());
        System.out.println("Obstacle list size verified: " + obstacles.size());
        System.out.println("");

        System.out.println("Expected obstacle name: aircraft");
        assertEquals("aircraft",obstacles.get(0).getName());
        System.out.println("Obstacle name verified: " + obstacles.get(0).getName());
        System.out.println("");

        System.out.println("Expected obstacle height: 10000");
        assertEquals(10000,obstacles.get(0).getHeight());
        System.out.println("Obstacle height verified: " + obstacles.get(0).getHeight());
        System.out.println("");

        System.out.println("Expected obstacle left threshold distance: -200");
        assertEquals(-200,obstacles.get(0).getLeftThresholdDistance());
        System.out.println("Obstacle left threshold distance verified: " + obstacles.get(0).getLeftThresholdDistance());
        System.out.println("");

        System.out.println("Expected obstacle right threshold distance: 50");
        assertEquals(50,obstacles.get(0).getRightThresholdDistance());
        System.out.println("Obstacle right threshold distance verified: " + obstacles.get(0).getRightThresholdDistance());
        System.out.println("");

        System.out.println("Expected obstacle slope calculation: 500000");
        assertEquals(500000,obstacles.get(0).getSlopCalc());
        System.out.println("Obstacle slope calculation: " + obstacles.get(0).getSlopCalc());
        System.out.println("");
    }

    @Test
        // trying to get a Nonexistent obstacle
    void nonExistentObstacle() throws Exception {
        System.out.println("-----Starting nonExistentObstacle test-----");

        System.out.println("Creating an aircraft obstacle...");
        Obstacle obstacle = new Obstacle("aircraft",10000,-200,50);
        ObstacleList obstacleList = ObstacleList.getInstance();
        obstacleList.addObstacle(obstacle);

        System.out.println("Retrieving an obstacle by the name 'blockade'");
        Obstacle retreivedObstacle = obstacleList.getObstacle("blockade");
        System.out.println("Expected value: null");
        assertNull(retreivedObstacle);
        System.out.println("Got value: " + retreivedObstacle);
        System.out.println("");
    }

    @Test
        //trying to get an Obstacle in an empty list
    void emptyObjectList() throws Exception {
        System.out.println("-----Starting emptyObjectList test-----");
        ObstacleList obstacleList = ObstacleList.getInstance();

        System.out.println("Retrieving an obstacle from an empty list");
        Obstacle gotObstacle = obstacleList.getObstacle("aircraft");
        System.out.println("Expected value: null");
        assertNull(gotObstacle);
        System.out.println("Got value: " + gotObstacle);
        System.out.println("");
    }

}