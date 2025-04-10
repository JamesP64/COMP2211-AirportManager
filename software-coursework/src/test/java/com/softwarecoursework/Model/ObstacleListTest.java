package com.softwarecoursework.Model;
//TODO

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
        Obstacle obstacle = new Obstacle("aircraft", 10000, -200, 50, 10);

        System.out.println("Creating a new obstacle list...");
        ObstacleList testObstacleList = new ObstacleList(new ArrayList<>());
        testObstacleList.addObstacle(obstacle);

        System.out.println("Expected Obstacle List Size: 1");
        assertEquals(1, testObstacleList.getObstacleList().size());
        System.out.println("Size Verified");

        System.out.println("Checking if Added Obstacle is unaffecting...");
        assertEquals(obstacle, testObstacleList.getObstacle("aircraft"));
        System.out.println("Obstacle Verified");

        System.out.println("Adding a null obstacle...");
        Obstacle nullob = null;
        Exception exception = assertThrows(Exception.class, () -> {
            testObstacleList.addObstacle(nullob);
        });
        System.out.println("Exception caught: " + exception.getMessage());
    }

    //Testing the getObstacle Method ------------------------------------------------------------------------------------------

    @Test
        // trying to get a Nonexistent obstacle
    void testGettingnonExistentObstacle() throws Exception {
        System.out.println("-----Starting GettingnonExistentObstacle test-----");

        System.out.println("Creating an aircraft obstacle...");
        Obstacle obstacle = new Obstacle("aircraft", 10000, -200, 50, 10);
        ObstacleList obstacleList = ObstacleList.getInstance();
        obstacleList.removeAll();
        obstacleList.addObstacle(obstacle);

        System.out.println("Retrieving an obstacle by the name 'blockade'");
        Obstacle retreivedObstacle = obstacleList.getObstacle("blockade");
        System.out.println("Expected value: null");
        assertNull(retreivedObstacle);
        System.out.println("Got value: " + retreivedObstacle + "\n");
    }

    @Test
        //trying to get an Obstacle in an empty list
    void testGettingemptyObjectList() throws Exception {
        System.out.println("-----Starting GettingemptyObjectList test-----");
        ObstacleList obstacleList = ObstacleList.getInstance();
        obstacleList.removeAll();

        System.out.println("Checking that Obstacle list is empty");
        if (obstacleList.isEmpty()) {
            System.out.println("Retrieving an obstacle from an empty list");
            Obstacle gotObstacle = obstacleList.getObstacle("aircraft");
            System.out.println("Expected value: null");
            assertNull(gotObstacle);
            System.out.println("Got value: " + gotObstacle + "\n");
        } else {
            throw new Exception("Test DNS: List is not empty");
        }
    }


    //Testing the removeObstacle Method --------------------------------------------------------------------------------------
    @Test
    void removeObstacleTest() throws Exception {
        System.out.println("-----Starting removeObstacle test-----");

        System.out.println("Creating new Obstacle List with one obstacle called \"aircraft\"");
        ObstacleList ol = new ObstacleList(new ArrayList<>());
        ol.addObstacle(new Obstacle("aircraft", 10000, -200, 50, 10));
        Obstacle blockade = new Obstacle("blockade", 10000, -200, 50, 10);

        System.out.println("TEST: Removing a non-existent obstacle (blockade)...");
        Exception exception = assertThrows(Exception.class, () -> {
            ol.removeObstacle(blockade);
        });
        System.out.println("Exception caught: " + exception.getMessage());

        System.out.println("TEST: Removing a null obstacle");
        Obstacle nullob = null;
        Exception exception1 = assertThrows(Exception.class, () -> {ol.removeObstacle(nullob);});
        System.out.println("Exception caught: " + exception1.getMessage());

        System.out.println("TEST: Removing from empty list");
        System.out.println("Checking list is empty");
        ol.removeAll();
        if (ol.isEmpty()) {
            Exception exception2 = assertThrows(Exception.class, () -> {
                ol.removeObstacle(blockade);
            });
            System.out.println("Exception caught: " + exception2.getMessage());
        } else{
            throw new Exception("Test DNS: List is not empty");
        }
    }

}