package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;

public class PetStatusHistoryRepository {

    public void createHistory(int petId, String update, int updatedBy) {
        String sql = "INSERT INTO PetStatusHistory (pet_id, status_update, updated_by) VALUES (?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, petId);
            stmt.setString(2, update);
            stmt.setInt(3, updatedBy);
            stmt.executeUpdate();
            System.out.println("Pet status history added!");
        } catch (SQLException e) {
            System.out.println("Error creating pet status history: " + e.getMessage());
        }
    }

    public void readHistory() {
        String sql = "SELECT * FROM PetStatusHistory";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("history_id") + " - Pet: " +
                                   rs.getInt("pet_id") + " - Update: " +
                                   rs.getString("status_update"));
            }
        } catch (SQLException e) {
            System.out.println("Error reading pet status history: " + e.getMessage());
        }
    }

    public void updateHistory(int id, String update) {
        String sql = "UPDATE PetStatusHistory SET status_update=? WHERE history_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, update);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("History updated!");
        } catch (SQLException e) {
            System.out.println("Error updating history: " + e.getMessage());
        }
    }

    public void deleteHistory(int id) {
        String sql = "DELETE FROM PetStatusHistory WHERE history_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("History deleted!");
        } catch (SQLException e) {
            System.out.println("Error deleting history: " + e.getMessage());
        }
    }
}

