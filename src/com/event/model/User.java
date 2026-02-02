package com.event.model;

public class User {
    private final int userId;
    private final String username;
    private final String email;
    private final String role; // "ADMIN" or "ATTENDEE"

    // Constructor to create a new User object
    public User(int userId, String username, String email, String role) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.role = role;
    }

    // Getters - These allow other classes to access the data
    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
}