package com.softwarecoursework.Model;

import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

// This class stores the runways into a List so that users are able to select different runways
public class RunwayList {

  private static RunwayList instance;
  private final ObservableList<Runway> runwayList;

  public RunwayList(List<Runway> runwayList) {
    this.runwayList = FXCollections.observableArrayList(runwayList);
  }

  public static RunwayList getInstance() {
    if (instance == null) {
      try {
        instance = new RunwayList(new ArrayList<>(List.of(
            new Runway("9L & 27R",
                new DirectedRunway("Heathrow", "9L", 9, "L", 3902, 3902, 3902, 3595, 306, 0, 0),
                new DirectedRunway("Heathrow", "27R", 27, "R", 3884, 3962, 3884, 3884, 0, 0, 0)),
            new Runway("9R & 27L",
                new DirectedRunway("Gatwick", "9R", 9, "R", 123, 123, 123, 123, 123, 123, 123),
                new DirectedRunway("Gatwick", "27L", 27, "L", 345, 345, 345, 345, 345, 345, 345)),
            new Runway("9C & 27C",
                new DirectedRunway("Gatwick", "9C", 9, "C", 123, 123, 123, 123, 123, 123, 123),
                new DirectedRunway("Gatwick", "27C", 27, "C", 345, 345, 345, 345, 345, 345, 345)))));
      } catch (Exception e) {
        throw new RuntimeException(e);
      }
    }
    return instance;
  }

  //Runway r1 9 L 3902 3902 3902 3595 306 0 0 ; 27 R 3884 3962 3884 3884 0 0 0

  public void addRunway(Runway runway) {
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
