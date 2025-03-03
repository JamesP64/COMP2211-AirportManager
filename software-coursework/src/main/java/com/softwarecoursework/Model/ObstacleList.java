package com.softwarecoursework.Model;

import java.util.ArrayList;
import java.util.List;

public class ObstacleList {

  private final List<Obstacle> obstacleList;

  public ObstacleList() {
    this.obstacleList = new ArrayList<Obstacle>();
  }

  public void addObstacle(Obstacle obstacle) {
    obstacleList.add(obstacle);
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
}
