package com.joysistvi.petadoption.main;

public class User {
    private int userId; // maps to user_id in DB
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String phone;
    private String role;
    private String status;

    // Constructor for new users (no userId yet)
    public User(String username, String password, String fullName, String email, String phone, String role, String status) {
        this.userId = 0; // 0 means not yet assigned
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.status = status;
    }

    // Constructor for users fetched from DB (with userId)
    public User(int userId, String username, String password, String fullName, String email, String phone, String role, String status) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.status = status;
    }

    // Getters and setters
    public int getId() { return userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "User [ID=" + userId + ", Username=" + username + ", Name=" + fullName +
               ", Email=" + email + ", Phone=" + phone + ", Role=" + role + ", Status=" + status + "]";
    }
}

