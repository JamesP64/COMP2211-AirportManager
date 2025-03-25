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

    private static final String URL = "jdbc:mysql://127.0.0.1:3306/authentication?user=root";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public Boolean authenticate(String username, String password) throws SQLException {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement("SELECT password_hash FROM users WHERE username = ?")) {

            preparedStatement.setString(1, username);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String storedHash = resultSet.getString("password_hash");
                return verifyPassword(password, storedHash);
            } else {
                return false;
            }

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            throw e;
        }
    }

    private boolean verifyPassword(String password, String storedHash) {
        String hashedPassword = hashPassword(password);
        return hashedPassword != null && hashedPassword.equals(storedHash);
    }

    public boolean addUser(String username, String password, String userType) throws SQLException {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "INSERT INTO users (username, password_hash, user_type) VALUES (?, ?, ?)")) {

            String hashedPassword = hashPassword(password);

            preparedStatement.setString(1, username);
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

    private String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }
}
