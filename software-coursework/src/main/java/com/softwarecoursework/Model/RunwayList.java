package com.softwarecoursework.Model;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import com.softwarecoursework.DatabaseManager;

// This class stores the runways into a List so that users are able to select different runways
//TODO: Implement proper editing, updating and syncing. Only Add and remove works.
public class RunwayList {

    private static RunwayList instance;
    private final ObservableList<Runway> runwayList;

    public RunwayList(List<Runway> runwayList) {
        this.runwayList = FXCollections.observableArrayList(runwayList);
    }

    public static RunwayList getInstance() {
//        if (instance == null) {
//            try {
//                DirectedRunway runway1L = new DirectedRunway("Heathrow", 9, "L", 3902, 3902, 3902, 3595);
//                DirectedRunway runway1R = new DirectedRunway("Heathrow", 27, "R", 3884, 3962, 3884, 3884);
//                runway1L.setOtherRunway(runway1R);
//                runway1R.setOtherRunway(runway1L);
//
//                DirectedRunway runway2R = new DirectedRunway("Heathrow", 9, "R", 3660, 3660, 3660, 3353);
//                DirectedRunway runway2L = new DirectedRunway("Heathrow", 27, "L", 3660, 3660, 3660, 3660);
//                runway2R.setOtherRunway(runway2L);
//                runway2L.setOtherRunway(runway2R);
//
//
//                instance = new RunwayList(new ArrayList<>(List.of(
//                        new Runway(runway1L, runway1R),
//                        new Runway(runway2R, runway2L))));
//            } catch (Exception e) {
//                throw new RuntimeException(e);
//            }
//        }
        if (instance == null) {
            try {
                // Load from database instead of hardcoding
                instance = new RunwayList(loadRunwaysFromDatabase());
            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize runway list", e);
            }
        }

        return instance;
    }

    public void addRunway(Runway runway) throws IOException {
        // Check for duplicates in memory
        for (Runway rw : runwayList) {
            if (rw.getName().equals(runway.getName()) || rw.getReverseName().equals(runway.getName())) {
                throw new IOException("Runway already exists: " + runway.getName());
            }
        }

        try (Connection conn = DatabaseManager.getConnection()) {
            // Disable autocommit to use transactions
            conn.setAutoCommit(false);

            DirectedRunway left = runway.getLeftRunway();
            DirectedRunway right = runway.getRightRunway();

            // Insert left directed runway
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO directed_runways (airport_name, runway_number, designator, tora, toda, asda, lda) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, left.getAirportName());
                ps.setInt(2, left.getRunwayNumber());
                ps.setString(3, left.getDesignator());
                ps.setInt(4, left.getTORA());
                ps.setInt(5, left.getTODA());
                ps.setInt(6, left.getASDA());
                ps.setInt(7, left.getLDA());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) left.setId(rs.getInt(1));
                }
            }

            // Insert right directed runway
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO directed_runways (airport_name, runway_number, designator, tora, toda, asda, lda) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, right.getAirportName());
                ps.setInt(2, right.getRunwayNumber());
                ps.setString(3, right.getDesignator());
                ps.setInt(4, right.getTORA());
                ps.setInt(5, right.getTODA());
                ps.setInt(6, right.getASDA());
                ps.setInt(7, right.getLDA());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) right.setId(rs.getInt(1));
                }
            }

            // Update reciprocal other_directed_id references
            updateOtherDirectedId(conn, left.getId(), right.getId());
            updateOtherDirectedId(conn, right.getId(), left.getId());

            // Insert into runways table
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO runways (left_directed_id, right_directed_id) VALUES (?, ?)")) {
                ps.setInt(1, left.getId());
                ps.setInt(2, right.getId());
                ps.executeUpdate();
            }

            // Commit transaction
            conn.commit();

            // Add to in-memory list only after successful commit
            runwayList.add(runway);

        } catch (SQLException e) {
            try (Connection conn = DatabaseManager.getConnection()){
                // Rollback on failure
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                throw new IOException("Rollback failed: " + ex.getMessage());
            }
            throw new IOException("Database error: " + e.getMessage());
        }
    }

    // Helper method to update other_directed_id
    private void updateOtherDirectedId(Connection conn, int id, int otherId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE directed_runways SET other_directed_id = ? WHERE id = ?")) {
            ps.setInt(1, otherId);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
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
        } else if (!runwayList.contains(runway)) {
            throw new IllegalArgumentException("Runway does not exist");
        }

        try (Connection conn = DatabaseManager.getConnection()) {
            conn.setAutoCommit(false);

            DirectedRunway left = runway.getLeftRunway();
            DirectedRunway right = runway.getRightRunway();

            // 1. Break reciprocal links
            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE directed_runways SET other_directed_id = NULL WHERE id IN (?, ?)")) {
                ps.setInt(1, left.getId());
                ps.setInt(2, right.getId());
                ps.executeUpdate();
            }

            // 2. Delete runway entry
            try (PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM runways WHERE left_directed_id = ? AND right_directed_id = ?")) {
                ps.setInt(1, left.getId());
                ps.setInt(2, right.getId());
                ps.executeUpdate();
            }

            // 3. Delete directed runways
            try (PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM directed_runways WHERE id IN (?, ?)")) {
                ps.setInt(1, left.getId());
                ps.setInt(2, right.getId());
                ps.executeUpdate();
            }

            conn.commit();
            runwayList.remove(runway); // Remove from memory

        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete runway: " + e.getMessage());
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

    private static List<Runway> loadRunwaysFromDatabase() {
        List<Runway> runways = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM runways");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int leftId = rs.getInt("left_directed_id");
                int rightId = rs.getInt("right_directed_id");

                DirectedRunway left = loadDirectedRunway(leftId);
                DirectedRunway right = loadDirectedRunway(rightId);

                assert left != null;
                left.setOtherRunway(right);
                assert right != null;
                right.setOtherRunway(left);

                runways.add(new Runway(left, right));
            }
        } catch (SQLException e) {
            System.err.println("Error loading runways: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return runways;
    }

    private static DirectedRunway loadDirectedRunway(int id) throws Exception {
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM directed_runways WHERE id = ?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                DirectedRunway dr = new DirectedRunway(
                        rs.getString("airport_name"),
                        rs.getInt("runway_number"),
                        rs.getString("designator"),
                        rs.getInt("tora"),
                        rs.getInt("toda"),
                        rs.getInt("asda"),
                        rs.getInt("lda")
                );
                dr.setId(rs.getInt("id")); // Ensure DirectedRunway has an `id` field
                return dr;
            }
        }
        return null;
    }

    public void clear() {
        runwayList.clear();
    }
}
