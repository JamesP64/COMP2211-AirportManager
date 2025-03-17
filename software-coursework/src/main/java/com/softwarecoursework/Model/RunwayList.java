package com.softwarecoursework.Model;

import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

// This class stores the runways into a List so that users are able to select different runways
public class RunwayList {

  private static RunwayList instance;
  private final ObservableList<Runway> runwayList;

  public static RunwayList getInstance() {
    if (instance == null){
      try {
        instance = new RunwayList(new ArrayList<>(List.of(
            new Runway("Test",new DirectedRunway("test","9L",9,"L",123,123,123,123,123,123,123), new DirectedRunway("test","27R",27,"R",345,345,345,345,345,345,345))
        )));
      } catch (Exception e) {
        throw new RuntimeException(e);
      }
    }
    return instance;
  }

  public RunwayList(List<Runway> runwayList) {
    this.runwayList = FXCollections.observableArrayList(runwayList);
  }

  public void addRunway(Runway runway){
    runwayList.add(runway);
  }
  public List<Runway> getRunways() {
    return runwayList;
  }
  public Runway getRunway(String runwayName) {
    for (Runway runway : runwayList) {
      if (runway.getName().equals(runwayName)) {
        return runway;
      }
    }
    return null;
  }

  public boolean isEmpty() {
      return runwayList.isEmpty();
  }

  public void removeRunway(Runway runway) {
    runwayList.remove(runway);
  }

  public ArrayList<String> getAirportList() {
    ArrayList<String> airportList = new ArrayList<>();
    for (Runway runway : runwayList) {
      String airportName = (runway.getLeftRunway().getAirportName());
      if (!airportList.contains(airportName)) {
        airportList.add(airportName);
      }
    }
    return airportList;
  }
}
