package com.event.dao;

import com.event.util.DatabaseConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class UserDAO {
    
    public boolean validateLogin(String username, String password) {
    // We check if both the username and password match a row in the database
    String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
    
    try (Connection conn = DatabaseConfig.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, username);
        pstmt.setString(2, password);
        
        ResultSet rs = pstmt.executeQuery();
        return rs.next(); // If this is true, the user exists and credentials are correct
        
    } catch (SQLException e) {
        System.out.println("Login Error: " + e.getMessage());
        return false;
    }
}
    // This method saves a new user to your database
    public boolean registerUser(String username, String password, String email) {
        String sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password); // For your assignment, plain text is fine, but in real life we hash it!
            pstmt.setString(3, email);
            
            int rows = pstmt.executeUpdate();
            return rows > 0; // Returns true if the user was saved successfully
        } catch (SQLException e) {
            System.out.println("Error saving user: " + e.getMessage());
            return false;
        }
    }
}
