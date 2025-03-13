package com.softwarecoursework.Model;

import java.util.ArrayList;
import java.util.List;

//Class to store a list of obstacles
public class ObstacleList {

  private final List<Obstacle> obstacleList;

  //If users want no obstacles at instantiation
  public ObstacleList() {
    this.obstacleList = new ArrayList<Obstacle>();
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
