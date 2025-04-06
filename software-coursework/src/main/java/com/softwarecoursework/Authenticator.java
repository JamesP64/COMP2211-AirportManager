package com.softwarecoursework;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import org.mindrot.jbcrypt.BCrypt;

public class Authenticator {

    private static final String URL = "jdbc:mysql://grp38db.c1oq84coih42.eu-north-1.rds.amazonaws.com:3306/authentication";
    private static final String USER = "admin";
    private static final String PASSWORD = "ef1bg.7464[;[;";

    public Boolean authenticate(String username, String password) throws SQLException {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement("SELECT password_hash FROM users WHERE username = ?")) {

            preparedStatement.setString(1, username);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String storedHash = resultSet.getString("password_hash");
                return BCrypt.checkpw(password, storedHash);
            } else {
                return false;
            }

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            throw e;
        }
    }

    public boolean addUser(String username, String password, String userType) throws SQLException {
        // Validate username
        if (username == null || username.trim().length() < 8) {
            System.err.println("Username must be at least 8 characters long.");
            return false;
        }

        // Validate password
        if (password == null || password.length() < 8) {
            System.err.println("Password must be at least 8 characters long.");
            return false;
        }

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "INSERT INTO users (username, password_hash, user_type) VALUES (?, ?, ?)")) {

            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

            preparedStatement.setString(1, username.trim()); // trimming to avoid leading/trailing spaces
            preparedStatement.setString(2, hashedPassword);
            preparedStatement.setString(3, userType);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.err.println("Username already exists.");
                return false;
            }

            System.err.println("Database error: " + e.getMessage());
            throw e;
        }
    }


}
