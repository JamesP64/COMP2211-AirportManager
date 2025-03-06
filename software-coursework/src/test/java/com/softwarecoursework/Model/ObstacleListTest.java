package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
class ObstacleListTest {

    @Test
    // adding objects to the list
    void addObject() throws Exception {
        Obstacle obstacle = new Obstacle("aircraft",10000,-200,50);
        ObstacleList obstacleList = new ObstacleList();

        obstacleList.addObstacle(obstacle);

        List<Obstacle> obstacles = obstacleList.getObstacleList();
        assertEquals(1,obstacles.size());
        assertEquals("aircraft",obstacles.get(0).getName());
        assertEquals(10000,obstacles.get(0).getHeight());
        assertEquals(-200,obstacles.get(0).getLeftThresholdDistance());
        assertEquals(50,obstacles.get(0).getRightThresholdDistance());
        assertEquals(500000,obstacles.get(0).getSlopCalc());
    }

    @Test
    //get obstacle from the list
    void getObstacle() throws Exception {
        Obstacle obstacle = new Obstacle("aircraft",10000,-200,50);
        ObstacleList obstacleList = new ObstacleList();

        obstacleList.addObstacle(obstacle);

        Obstacle gotObstacle = obstacleList.getObstacle("aircraft");
        assertNotNull(gotObstacle);
        assertEquals("aircraft", gotObstacle.getName());
        assertEquals(10000, gotObstacle.getHeight());
        assertEquals(-200, gotObstacle.getLeftThresholdDistance());
        assertEquals(50, gotObstacle.getRightThresholdDistance());
    }

    @Test
    // trying to get a Nonexistent obstacle
    void nonExistentObstacle() throws Exception {
        Obstacle obstacle = new Obstacle("aircraft",10000,-200,50);
        ObstacleList obstacleList = new ObstacleList();

        obstacleList.addObstacle(obstacle);

        Obstacle gotObstacle = obstacleList.getObstacle("blockade");
        assertNull(gotObstacle);
    }

    @Test
    //trying to get an Obstacle in an empty list
    void emptyObjectList() throws Exception {
        ObstacleList obstacleList = new ObstacleList();

        Obstacle gotObstacle = obstacleList.getObstacle("aircraft");
        assertNull(gotObstacle);
    }

}