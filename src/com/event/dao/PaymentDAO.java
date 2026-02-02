package com.event.dao;

import com.event.util.DatabaseConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PaymentDAO {

    // This method saves a payment record to the database
    public boolean processPayment(int eventId, double amount) {
        String sql = "INSERT INTO payments (event_id, amount_paid) VALUES (?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, eventId);
            pstmt.setDouble(2, amount);

            int rows = pstmt.executeUpdate();
            return rows > 0; // Returns true if the payment was recorded successfully

        } catch (SQLException e) {
            System.out.println("Payment Processing Error: " + e.getMessage());
            return false;
        }
    }
}