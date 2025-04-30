package com.softwarecoursework.View;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.softwarecoursework.Authenticator;

import org.bson.Document;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class AuditLogger {
    private static final String URL = "mongodb+srv://seg38:grp38pwd@cluster0.rrna06i.mongodb.net/sample_mflix?retryWrites=true&w=majority&appName=Cluster0";
    private static final String COLLECTION_NAME = "audit_logs";

    public void logAction(String username, String action, String details) {
        try (MongoClient mongoClient = MongoClients.create(URL)) {
            MongoDatabase database = mongoClient.getDatabase("sample_mflix");
            MongoCollection<org.bson.Document> collection = database.getCollection(COLLECTION_NAME);

            Document logEntry = new Document()
                    .append("username", username)
                    .append("action", action)
                    .append("timestamp", new Date())
                    .append("details", details);

            collection.insertOne((org.bson.Document) logEntry);
        } catch (Exception e) {
            System.err.println("Failed to log action: " + e.getMessage());
        }
    }

    public List<AuditLog> getAuditLogs(String requestingUsername, Authenticator authenticator) {
        Role UserRoles = null;
        if (!Role.ADMIN.equals(authenticator.getUserRole(requestingUsername))) {
            return Collections.emptyList();
        }

        try (MongoClient mongoClient = MongoClients.create(URL)) {
            MongoDatabase database = mongoClient.getDatabase("sample_mflix");
            MongoCollection<org.bson.Document> collection = database.getCollection(COLLECTION_NAME);

            List<AuditLog> logs = new ArrayList<>();
            for (org.bson.Document doc : collection.find().sort(new Document("timestamp", -1))) {
                AuditLog log = new AuditLog();
                log.setAction(doc.getString("action"));
                log.setUsername(doc.getString("username"));
                log.setTimestamp(doc.getDate("timestamp"));
                log.setDetails(doc.getString("details"));
                logs.add(log);
            }
            return logs;
        } catch (Exception e) {
            System.err.println("Failed to retrieve audit logs: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}
