package com.softwarecoursework;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    // Reuse the existing URL, user, and password
    private static final String URL = "jdbc:mysql://grp38db.c1oq84coih42.eu-north-1.rds.amazonaws.com:3306/authentication";
    private static final String USER = "admin";
    private static final String PASSWORD = "ef1bg.7464[;[;";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}