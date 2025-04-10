package com.softwarecoursework.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;

import org.junit.jupiter.api.Test;

class ObstacleTest {


    //Obstacle Constructor Testing -------------------------------------------------------------------------------------------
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
        IOException exception = assertThrows(IOException.class, () -> new Obstacle("aircraft", -1, -200, 300, 10));
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //obstacle with null name
    void obstacleInvalidNameNull() {
        System.out.println("\n-----Starting obstacleInvalidNameNull test-----");

        System.out.println("Creating an obstacle with a null name");
        IOException exception = assertThrows(IOException.class, () -> new Obstacle(null, 10000, -200, 300, 19));
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //obstacle with empty name
    void obstacleInvalidNameEmpty() {
        System.out.println("\n-----Starting obstacleInvalidNameEmpty test-----");

        System.out.println("Creating an obstacle with an empty name");
        IOException exception = assertThrows(IOException.class, () -> new Obstacle("", 10000, -200, 300, 10));
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //obstacle with invalid centre line distance
    void obstacleInvalidCentreLineDistance() {
        System.out.println("\n-----Starting obstacleInvalidCentreLineDistance test-----");

        System.out.println("Creating an obstacle with a invalid centre line distance");
        IOException exception = assertThrows(IOException.class, () -> new Obstacle("aircraft", 10000, 200, 300, -76));
        System.out.println("Caught exception: " + exception.getMessage());
    }

    //Obstacle changeVal Testing -------------------------------------------------------------------------------------------
    @Test
    void testChangeVal() throws Exception {
        System.out.println("\n-----Starting ObstacleChangeVal test-----");

        System.out.println("Creating obstacles...");
        Obstacle ob = new Obstacle("ob", 10000, -200, 300, 10);
        Obstacle ob1 = new Obstacle("ob1", 1, 1, 1, 1);
        Obstacle nullob = null;

        System.out.println("Changing Values with valid obstacle");
        ob.changeVals(ob1);
        assertEquals("ob1", ob.getName());
        assertEquals(1, ob1.getHeight());
        assertEquals(1, ob1.getLeftThresholdDistance());
        assertEquals(1, ob1.getRightThresholdDistance());
        assertEquals(1, ob1.getCentreLineDistance());
        System.out.println("Obstacle Changed Successfully");

        System.out.println("Changing Values with null obstacle");
        Exception exception = assertThrows(Exception.class, () -> ob.changeVals(nullob));
        System.out.println("Caught exception: " + exception.getMessage());
    }


}