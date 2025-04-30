package com.softwarecoursework;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;

import com.mongodb.client.result.UpdateResult;
import com.softwarecoursework.View.Role;
import org.bson.conversions.Bson;
import org.mindrot.jbcrypt.BCrypt;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class Authenticator {

    private static final String URL = "mongodb+srv://seg38:grp38pwd@cluster0.rrna06i.mongodb.net/sample_mflix?retryWrites=true&w=majority&appName=Cluster0";

    public Boolean authenticate(String username, String password) {
        try (MongoClient mongoClient = MongoClients.create(URL)) {
            MongoDatabase database = mongoClient.getDatabase("sample_mflix");
            MongoCollection<Document> collection = database.getCollection("users");

            Document user = collection.find(new Document("username", username)).first();

            if (user != null) {
                String storedHash = user.getString("password_hash");
                return BCrypt.checkpw(password, storedHash);
            } else {
                return false;
            }
        } catch (Exception e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public String getUserRole(String username) {
        try (MongoClient mongoClient = MongoClients.create(URL)) {
            MongoDatabase database = mongoClient.getDatabase("sample_mflix");
            MongoCollection<Document> collection = database.getCollection("users");

            Document user = collection.find(new Document("username", username)).first();
            return user != null ? user.getString("user_type") : null;
        } catch (Exception e) {
            System.err.println("Database error: " + e.getMessage());
            return null;
        }
    }

    public boolean changeUserRole(String adminUsername, String targetUsername, String newRole) {
        // Verify admin privileges first
        if (!Role.ADMIN.equals(getUserRole(adminUsername))) {
            System.err.println("Only admins can change user roles");
            return false;
        }

        if (!Role.USER.equals(newRole) && !Role.VIEWER.equals(newRole)) {
            System.err.println("Admins can only change users to 'user' or 'viewer'");
            return false;
        }

        try (MongoClient mongoClient = MongoClients.create(URL)) {
            MongoDatabase database = mongoClient.getDatabase("sample_mflix");
            MongoCollection<Document> collection = database.getCollection("users");

            Bson filter = new Document("username", targetUsername);
            Bson update = new Document("$set", new Document("user_type", newRole));
            UpdateResult result = collection.updateOne(filter, update);

            return result.getModifiedCount() > 0;
        } catch (Exception e) {
            System.err.println("Database error: " + e.getMessage());
            return false;
        }
    }

    public boolean addUser(String username, String password, String userType) {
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

        try (MongoClient mongoClient = MongoClients.create(URL)) {
            MongoDatabase database = mongoClient.getDatabase("sample_mflix");
            MongoCollection<Document> collection = database.getCollection("users");

            // Check if username already exists
            Document existingUser = collection.find(new Document("username", username)).first();
            if (existingUser != null) {
                System.err.println("Username already exists.");
                return false;
            }

            // Hash the password
            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

            // Create the new user document
            Document newUser = new Document()
                    .append("username", username.trim())
                    .append("password_hash", hashedPassword)
                    .append("user_type", userType);

            // Insert into collection
            collection.insertOne(newUser);

            return true;

        } catch (Exception e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }



}
