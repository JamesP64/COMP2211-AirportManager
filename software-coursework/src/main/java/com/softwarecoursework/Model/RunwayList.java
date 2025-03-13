package com.softwarecoursework.Model;

import java.util.ArrayList;
import java.util.List;

// This class stores the runways into a List so that users are able to select different runways
public class RunwayList {
  private final List<Runway> runways;

  public RunwayList(){
    runways = new ArrayList<Runway>();
  }

  public void addRunway(Runway runway){
    runways.add(runway);
  }
  public List<Runway> getRunways() {
    return runways;
  }
  public Runway getRunway(String runwayName) {
    for (Runway runway : runways) {
      if (runway.getName().equals(runwayName)) {
        return runway;
      }
    }
    return null;
  }

  public boolean isEmpty() {
      return runways.isEmpty();
  }

}
