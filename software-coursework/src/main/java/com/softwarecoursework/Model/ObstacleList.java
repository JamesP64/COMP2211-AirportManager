package com.softwarecoursework.Model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//Class to store a list of obstacles
public class ObstacleList {

    private static ObstacleList instance;
    private final ObservableList<Obstacle> obstacleList;
    private static final RunwayList runwayList = RunwayList.getInstance();

    //If instantiated with a predefined list of obstacles
    public ObstacleList(List<Obstacle> obstacleList) {
        this.obstacleList = FXCollections.observableList(obstacleList);
    }

    public static ObstacleList getInstance() {
        if (instance == null) {
            try {
                instance = new ObstacleList(new ArrayList<>(List.of(
                        new Obstacle("o1", 12, -50, 3646, 0, runwayList.getRunway("Heathrow 9L / 27R")),
                        new Obstacle("o2", 25, 500, 2853, -20, runwayList.getRunway("Heathrow 9R / 27L")),
                        new Obstacle("o3", 15, 3203, 150, 60, runwayList.getRunway("Heathrow 9R / 27L")),
                        new Obstacle("o4", 20, 3546, 50, 20, runwayList.getRunway("Heathrow 9L / 27R")))));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return instance;
    }

    public void addObstacle(Obstacle obstacle) throws IOException {
        if (obstacle == null) {
            throw new NullPointerException("Error: Obstacle is Null");
        }
        for (Obstacle ob : obstacleList) {
            if (ob.getName().equals(obstacle.getName())) {
                throw new IOException("Error: Obstacle already exists: " + obstacle.getName());
            }
        }
        obstacleList.add(obstacle);
    }

    public void removeObstacle(Obstacle obstacle) throws Exception {
        if (obstacleList.isEmpty()) {
            throw new Exception("Error: Obstacle List is empty");
        } else if (obstacle == null) {
            throw new NullPointerException("Error: Obstacle is null");
        }
        for (Obstacle ob : obstacleList) {
            if (ob == obstacle) {
                obstacleList.remove(obstacle);
                return;
            }
        }
        throw new Exception("Error: Obstacle does not exist");
    }

    public void removeAll() {
        obstacleList.clear();
    }

    public ObservableList<Obstacle> getObstacleList() {
        return obstacleList;
    }

    public Obstacle getObstacle(String obstacleName) {
        for (Obstacle obstacle : obstacleList) {
            if (obstacle.getName().equals(obstacleName)) {
                return obstacle;
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return obstacleList.isEmpty();
    }
}
