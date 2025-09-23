package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;

public class FacilityRepository {

    public void createFacility(String name, int capacity) {
        String sql = "INSERT INTO Facility (name, capacity) VALUES (?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setInt(2, capacity);
            stmt.executeUpdate();
            System.out.println("Facility created!");
        } catch (SQLException e) {
            System.out.println("Error creating facility: " + e.getMessage());
        }
    }

    public void readFacilities() {
        String sql = "SELECT * FROM Facility";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("facility_id") + " - " +
                                   rs.getString("name") + " - Capacity: " +
                                   rs.getInt("capacity") + " - Current: " +
                                   rs.getInt("current_count"));
            }
        } catch (SQLException e) {
            System.out.println("Error reading facilities: " + e.getMessage());
        }
    }

    public void updateFacilityCapacity(int id, int newCapacity) {
        String sql = "UPDATE Facility SET capacity=? WHERE facility_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, newCapacity);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("Facility updated!");
        } catch (SQLException e) {
            System.out.println("Error updating facility: " + e.getMessage());
        }
    }

    public void deleteFacility(int id) {
        String sql = "DELETE FROM Facility WHERE facility_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Facility deleted!");
        } catch (SQLException e) {
            System.out.println("Error deleting facility: " + e.getMessage());
        }
    }
}

