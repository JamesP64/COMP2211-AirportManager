package com.softwarecoursework.Model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

// This class stores the runways into a List so that users are able to select different runways
public class RunwayList {

    private static RunwayList instance;
    private final ObservableList<Runway> runwayList;
    private static final AirportList airportList = AirportList.getInstance();

  public RunwayList(List<Runway> runwayList) {
    this.runwayList = FXCollections.observableArrayList(runwayList);
  }

  public static RunwayList getInstance() {
    if (instance == null) {
      try {
        DirectedRunway runway1L = new DirectedRunway(airportList.getAirport("Heathrow"), 9, "L", 3902, 3902, 3902, 3595);
        DirectedRunway runway1R = new DirectedRunway(airportList.getAirport("Heathrow"), 27, "R", 3884, 3962, 3884, 3884);
        runway1L.setOtherRunway(runway1R);
        runway1R.setOtherRunway(runway1L);

                DirectedRunway runway2R = new DirectedRunway(airportList.getAirport("Heathrow"), 9, "R", 3660, 3660, 3660, 3353);
                DirectedRunway runway2L = new DirectedRunway(airportList.getAirport("Heathrow"), 27, "L", 3660, 3660, 3660, 3660);
                runway2R.setOtherRunway(runway2L);
                runway2L.setOtherRunway(runway2R);

        DirectedRunway runway3R = new DirectedRunway(airportList.getAirport("Gatwick"), 4, "R", 3660, 3660, 3660, 3353);
        DirectedRunway runway3L = new DirectedRunway(airportList.getAirport("Gatwick"), 22, "L", 3660, 3660, 3660, 3660);
        runway3R.setOtherRunway(runway3L);
        runway3L.setOtherRunway(runway3R);

        DirectedRunway runway4R = new DirectedRunway(airportList.getAirport("Gatwick"), 18, "R", 3902, 3902, 3902, 3595);
        DirectedRunway runway4L = new DirectedRunway(airportList.getAirport("Gatwick"), 36, "L", 3660, 3660, 3660, 3660);
        runway4R.setOtherRunway(runway4L);
        runway4L.setOtherRunway(runway4R);

        instance = new RunwayList(new ArrayList<>(List.of(
            new Runway(runway1L, runway1R),
            new Runway(runway2R, runway2L),
            new Runway(runway3R, runway3L),
            new Runway(runway4R, runway4L))));
      } catch (Exception e) {
        throw new RuntimeException(e);
      }
    }
    return instance;
  }

  public void addRunway(Runway runway) throws IOException {
    for (Runway rw : runwayList) {
      System.out.println(rw.getName());
      if (rw.getName().equals(runway.getName()) || rw.getReverseName().equals(runway.getName())) {
        throw new IOException("Runway already exists: " + runway.getName());
      }
    }
    System.out.println(runway.getName());
    runwayList.add(runway);
  }

  public ObservableList<Runway> getRunways() {
    return runwayList;
  }

  public Runway getRunway(String runwayName) {
    for (Runway runway : runwayList) {
      if (runway.getName().equals(runwayName) || runway.getReverseName().equals(runwayName)) {
        return runway;
      }
    }
    return null;
  }

  public boolean isEmpty() {
    return runwayList.isEmpty();
  }

  public void removeRunway(Runway runway) {
    if (runwayList.isEmpty()) {
      throw new IllegalArgumentException("Runway list is empty");
    } else if (runwayList.contains(runway)) {
      System.out.println("Runway removed from list");
      runwayList.remove(runway);
    } else {
      throw new IllegalArgumentException("Runway does not exist");
    }
  }

  public void removeRunwayWithDirected(DirectedRunway dr) {
    if (dr == null) {
      throw new IllegalArgumentException("Directed runway is null");
    }
    Runway remove = null;
    for (Runway rw : runwayList) {
      if (rw.getRightRunway().equals(dr) || rw.getLeftRunway().equals(dr)) {
        remove = rw;
        break;
      }
    }
    if (remove != null) {
      removeRunway(remove);
    } else {
      throw new RuntimeException(
          "Directed Runway not found with Airport Runway: " + dr.getRunwayName());
    }
  }

  public ArrayList<String> getAirportList() {
    ArrayList<String> airportList = new ArrayList<>();
    for (Runway runway : runwayList) {
      String airportName = (runway.getLeftRunway().getAirport().getName());
      if (!airportList.contains(airportName)) {
        airportList.add(airportName);
      }
    }
    return airportList;
  }

  public void clear() {
    runwayList.clear();
  }
}
