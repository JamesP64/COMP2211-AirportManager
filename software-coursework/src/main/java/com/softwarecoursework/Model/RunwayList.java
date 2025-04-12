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

    public RunwayList(List<Runway> runwayList) {
        this.runwayList = FXCollections.observableArrayList(runwayList);
    }

    public static RunwayList getInstance() {
        if (instance == null) {
            try {
                DirectedRunway runway1L = new DirectedRunway("Heathrow", 9, "L", 3902, 3902, 3902, 3595);
                DirectedRunway runway1R = new DirectedRunway("Heathrow", 27, "R", 3884, 3962, 3884, 3884);
                runway1L.setOtherRunway(runway1R);
                runway1R.setOtherRunway(runway1L);

                DirectedRunway runway2R = new DirectedRunway("Gatwick", 9, "R", 123, 123, 123, 123);
                DirectedRunway runway2L = new DirectedRunway("Gatwick", 27, "L", 345, 345, 345, 345);
                runway2R.setOtherRunway(runway2L);
                runway2L.setOtherRunway(runway2R);

                DirectedRunway runway3C1 = new DirectedRunway("Gatwick", 9, "C", 123, 123, 123, 123);
                DirectedRunway runway3C2 = new DirectedRunway("Gatwick", 27, "C", 345, 345, 345, 345);
                runway3C1.setOtherRunway(runway3C2);
                runway3C2.setOtherRunway(runway3C1);


                instance = new RunwayList(new ArrayList<>(List.of(
                        new Runway(runway1L, runway1R),
                        new Runway(runway2R, runway2L),
                        new Runway(runway3C1, runway3C2))));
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
        if (runwayList.isEmpty()){
            throw new IllegalArgumentException("Runway list is empty");
        } else if (runwayList.contains(runway)) {
            System.out.println("Runway removed from list");
            runwayList.remove(runway);
        } else {
            throw new IllegalArgumentException("Runway does not exist");
        }
    }

    public void removeRunwaywithDirected (DirectedRunway dr) {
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
        if (remove != null){
            removeRunway(remove);
        } else {
            throw new RuntimeException("Directed Runway not found with Airport Runway: " + dr.getRunwayName());
        }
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

    public void clear() {
        runwayList.clear();
    }
}
