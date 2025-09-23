package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;

public class AdoptionRequestRepository {

    public void createRequest(int petId, int adopterId) {
        String sql = "INSERT INTO AdoptionRequests (pet_id, adopter_id) VALUES (?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, petId);
            stmt.setInt(2, adopterId);
            stmt.executeUpdate();
            System.out.println("Adoption request submitted!");
        } catch (SQLException e) {
            System.out.println("Error creating adoption request: " + e.getMessage());
        }
    }

    public void readRequests() {
        String sql = "SELECT request_id, pet_id, adopter_id, `status`, request_date, decision_date FROM AdoptionRequests";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(
                    rs.getInt("request_id") + " - Pet: " +
                    rs.getInt("pet_id") + " - Adopter: " +
                    rs.getInt("adopter_id") + " - Status: " +
                    rs.getString("status") + " - Requested: " +
                    rs.getTimestamp("request_date") + " - Decision: " +
                    rs.getTimestamp("decision_date")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error reading adoption requests: " + e.getMessage());
        }
    }

    public void updateRequestStatus(int id, String status) {
        String sql = "UPDATE AdoptionRequests SET `status` = ?, decision_date = NOW() WHERE request_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("Adoption request updated!");
        } catch (SQLException e) {
            System.out.println("Error updating adoption request: " + e.getMessage());
        }
    }

    public void deleteRequest(int id) {
        String sql = "DELETE FROM AdoptionRequests WHERE request_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Adoption request deleted!");
        } catch (SQLException e) {
            System.out.println("Error deleting adoption request: " + e.getMessage());
        }
    }
    
    public void readRequestsByAdopter(int adopterId) {
        String sql = "SELECT * FROM AdoptionRequests WHERE adopter_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, adopterId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println("Request " + rs.getInt("request_id") +
                                   " - Pet: " + rs.getInt("pet_id") +
                                   " - Status: " + rs.getString("status"));
            }
        } catch (SQLException e) {
            System.out.println("Error reading adopter requests: " + e.getMessage());
        }
    }

    public void readRequestsForOwner(int ownerId) {
        String sql = "SELECT ar.request_id, ar.pet_id, ar.adopter_id, ar.status " +
                     "FROM AdoptionRequests ar " +
                     "JOIN Pets p ON ar.pet_id=p.pet_id " +
                     "WHERE p.owner_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, ownerId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println("Request " + rs.getInt("request_id") +
                                   " - Pet: " + rs.getInt("pet_id") +
                                   " - Adopter: " + rs.getInt("adopter_id") +
                                   " - Status: " + rs.getString("status"));
            }
        } catch (SQLException e) {
            System.out.println("Error reading owner requests: " + e.getMessage());
        }
    }

}


