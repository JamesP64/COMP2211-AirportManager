package com.softwarecoursework.Model;

import com.softwarecoursework.DatabaseManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//Class to store a list of obstacles
public class ObstacleList {

    private static ObstacleList instance;
    private final ObservableList<Obstacle> obstacleList;

    //If instantiated with a predefined list of obstacles
    public ObstacleList(List<Obstacle> obstacleList) {
        this.obstacleList = FXCollections.observableList(obstacleList);
    }

    public static ObstacleList getInstance() {
        if (instance == null) {
            instance = new ObstacleList(loadObstaclesFromDatabase());
        }
        return instance;
    }

    private static List<Obstacle> loadObstaclesFromDatabase() {
        List<Obstacle> obstacles = new ArrayList<>();
        String query = "SELECT * FROM obstacles";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Obstacle obstacle = new Obstacle(
                        rs.getString("name"),
                        rs.getInt("height"),
                        rs.getInt("distance_from_threshold"),
                        rs.getInt("distance_from_centerline"),
                        rs.getInt("bearing")
                );
                obstacles.add(obstacle);
            }
        } catch (Exception e) {
            System.err.println("Error loading obstacles: " + e.getMessage());
        }
        return obstacles;
    }

    public void addObstacle(Obstacle obstacle) throws IOException {
        if (obstacle == null) {
            throw new NullPointerException("Error: Obstacle is Null");
        }

        String query = "INSERT INTO obstacles (name, height, distance_from_threshold, distance_from_centerline, bearing) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            // Check for existing obstacle
            if (getObstacle(obstacle.getName()) != null) {
                throw new IOException("Error: Obstacle already exists: " + obstacle.getName());
            }

            // Insert into database
            ps.setString(1, obstacle.getName());
            ps.setInt(2, obstacle.getHeight());
            ps.setInt(3, obstacle.getDistanceFromThreshold());
            ps.setInt(4, obstacle.getCentreLineDistance());
            ps.setInt(5, obstacle.getBearing());
            ps.executeUpdate();

            // Add to in-memory list
            obstacleList.add(obstacle);

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) { // Duplicate entry (MySQL error code)
                throw new IOException("Error: Obstacle already exists: " + obstacle.getName());
            }
            throw new IOException("Database error: " + e.getMessage());
        }
    }

    public void removeObstacle(Obstacle obstacle) throws Exception {
        if (obstacleList.isEmpty()) {
            throw new Exception("Error: Obstacle List is empty");
        } else if (obstacle == null) {
            throw new NullPointerException("Error: Obstacle is null");
        }

        String query = "DELETE FROM obstacles WHERE name = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, obstacle.getName());
            int rowsAffected = ps.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("Error: Obstacle does not exist in database");
            }

            // Remove from in-memory list
            obstacleList.remove(obstacle);

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage());
        }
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
