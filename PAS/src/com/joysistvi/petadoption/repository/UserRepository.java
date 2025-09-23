package com.joysistvi.petadoption.repository;

import com.joysistvi.petadoption.main.User;
import com.joysistvi.util.dbconnection.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    // Save user to DB
    public static void saveUser(User user) {
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "INSERT INTO Users (username, password, full_name, email, phone, role, status) VALUES (?, ?, ?, ?, ?, ?, ?)"
             )) {
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getFullName());
            stmt.setString(4, user.getEmail());
            stmt.setString(5, user.getPhone());
            stmt.setString(6, user.getRole());
            stmt.setString(7, user.getStatus());
            stmt.executeUpdate();
            System.out.println("User saved successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Create user (calls saveUser)
    public void createUser(String username, String password, String fullName, String email, String role) {
        User user = new User(username, password, fullName, email, "", role, "Active");
        saveUser(user); // now works because saveUser is an instance method
    }

    // Read all users
    public static List<User> readUsers() {
        List<User> users = new ArrayList<>();
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Users")) {

            while (rs.next()) {
                User user = new User(
                    rs.getInt("user_id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("role"),
                    rs.getString("status")
                );
                users.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }

    // Update user email
    public void updateUser(int userId, String newEmail) {
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "UPDATE Users SET email=? WHERE user_id=?"
             )) {
            stmt.setString(1, newEmail);
            stmt.setInt(2, userId);
            stmt.executeUpdate();
            System.out.println("Email updated successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete user
    public void deleteUser(int userId) {
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "DELETE FROM Users WHERE user_id=?"
             )) {
            stmt.setInt(1, userId);
            stmt.executeUpdate();
            System.out.println("User deleted successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static User getUserByUsernameAndRole(String username, String role) {
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "SELECT * FROM Users WHERE username=? AND role=? AND status='Active'"
             )) {
            stmt.setString(1, username);
            stmt.setString(2, role);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new User(
                    rs.getInt("user_id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("role"),
                    rs.getString("status")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

}

