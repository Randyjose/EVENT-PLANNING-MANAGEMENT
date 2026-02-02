package com.event.dao;

import com.event.util.DatabaseConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {
    public java.util.List<String[]> getAllEvents() {
    java.util.List<String[]> eventList = new java.util.ArrayList<>();
    // Explicitly select columns to match your table: id, title, venue, date, price
    String sql = "SELECT event_id, title, venue, event_date, price FROM events";
    
    try (java.sql.Connection conn = com.event.util.DatabaseConfig.getConnection();
         java.sql.Statement stmt = conn.createStatement();
         java.sql.ResultSet rs = stmt.executeQuery(sql)) {
        
        while (rs.next()) {
            eventList.add(new String[]{
                String.valueOf(rs.getInt("event_id")),
                rs.getString("title"),      // MUST match your MySQL 'title' column
                rs.getString("venue"),      
                rs.getString("event_date"), 
                String.valueOf(rs.getDouble("price"))
            });
        }
    } catch (java.sql.SQLException e) {
        System.out.println("DAO Error: " + e.getMessage());
    }
    return eventList;
}
    // Logic for "Manage Events": Adding a new event
    public boolean addEvent(String title, String venue, String date, String desc, double price) {
        String sql = "INSERT INTO events (title, venue, event_date, description, price) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, title);
            pstmt.setString(2, venue);
            pstmt.setString(3, date); // Format: YYYY-MM-DD
            pstmt.setString(4, desc);
            pstmt.setDouble(5, price);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding event: " + e.getMessage());
            return false;
        }
    }
    public boolean deleteEvent(int eventId) {
    String sql = "DELETE FROM events WHERE event_id = ?";
    try (java.sql.Connection conn = com.event.util.DatabaseConfig.getConnection();
         java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setInt(1, eventId);
        return pstmt.executeUpdate() > 0;
        
    } catch (java.sql.SQLException e) {
        System.out.println("Delete Error: " + e.getMessage());
        return false;
    }
}
    public boolean updateEvent(int id, String title, String venue, String date, double price) {
    String sql = "UPDATE events SET title = ?, venue = ?, event_date = ?, price = ? WHERE event_id = ?";
    
    try (java.sql.Connection conn = com.event.util.DatabaseConfig.getConnection();
         java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, title);
        pstmt.setString(2, venue);
        pstmt.setString(3, date);
        pstmt.setDouble(4, price);
        pstmt.setInt(5, id);
        
        return pstmt.executeUpdate() > 0;
    } catch (java.sql.SQLException e) {
        System.out.println("Update Error: " + e.getMessage());
        return false;
    }
}
    public String getNotifications() {
    StringBuilder alerts = new StringBuilder();
    // 1. Check for events happening today
    String sqlDate = "SELECT title FROM events WHERE event_date = CURDATE()";
    // 2. Check for events with 0 capacity (assuming you have a capacity column)
    // String sqlCapacity = "SELECT title FROM events WHERE capacity <= 0";

    try (java.sql.Connection conn = com.event.util.DatabaseConfig.getConnection();
         java.sql.PreparedStatement pstmt = conn.prepareStatement(sqlDate);
         java.sql.ResultSet rs = pstmt.executeQuery()) {
        
        while (rs.next()) {
            alerts.append("• TODAY: ").append(rs.getString("title")).append("\n");
        }
        
    } catch (java.sql.SQLException e) {
        System.out.println("Notification Error: " + e.getLocalizedMessage());
    }
    
    return alerts.toString();
}
    

    // Logic for "Manage Events": Viewing all events
    public void printAllEvents() {
        String sql = "SELECT * FROM events";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            System.out.println("\n--- Current Event List ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("event_id") + 
                                   " | Title: " + rs.getString("title") + 
                                   " | Venue: " + rs.getString("venue") + 
                                   " | Price: KES " + rs.getDouble("price"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching events: " + e.getMessage());
        }
    }
}