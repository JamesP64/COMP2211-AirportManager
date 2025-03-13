package com.softwarecoursework.Model;

import java.util.ArrayList;
import java.util.List;

//Class to store a list of obstacles
public class ObstacleList {

  private static ObstacleList instance;
  private final List<Obstacle> obstacleList;

  //If users want no obstacles at instantiation
  private ObstacleList() {
    this.obstacleList = new ArrayList<Obstacle>();
  }

  public static ObstacleList getInstance() {
    if (instance == null) {
        try {
            instance = new ObstacleList(new ArrayList<>(List.of(
                    new Obstacle("o1", 12, -50, 3646),
                    new Obstacle("o2", 25, 500, 2853),
                    new Obstacle("o3", 15, 3203, 150),
                    new Obstacle("o4", 20, 3546, 50)
            )));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    return instance;
  }

  //If instantiated with a predefined list of obstacles
  public ObstacleList(List<Obstacle> obstacleList) {
    this.obstacleList = obstacleList;
  }

  public void addObstacle(Obstacle obstacle) {
    obstacleList.add(obstacle);
  }

  public void removeObstacle(Obstacle obstacle) {
    obstacleList.remove(obstacle);
  }

  public List<Obstacle> getObstacleList() {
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
