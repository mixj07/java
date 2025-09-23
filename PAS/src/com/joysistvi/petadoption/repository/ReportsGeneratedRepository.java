package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;

public class ReportsGeneratedRepository {

    public void createGeneratedReport(int adminId, String type) {
        String sql = "INSERT INTO ReportsGenerated (admin_id, report_type) VALUES (?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, adminId);
            stmt.setString(2, type);
            stmt.executeUpdate();
            System.out.println("Generated report created!");
        } catch (SQLException e) {
            System.out.println("Error creating generated report: " + e.getMessage());
        }
    }

    public void readGeneratedReports() {
        String sql = "SELECT * FROM ReportsGenerated";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("report_id") + " - Admin: " +
                                   rs.getInt("admin_id") + " - Type: " +
                                   rs.getString("report_type"));
            }
        } catch (SQLException e) {
            System.out.println("Error reading generated reports: " + e.getMessage());
        }
    }

    public void updateGeneratedReport(int id, String newType) {
        String sql = "UPDATE ReportsGenerated SET report_type=? WHERE report_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newType);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("Generated report updated!");
        } catch (SQLException e) {
            System.out.println("Error updating generated report: " + e.getMessage());
        }
    }

    public void deleteGeneratedReport(int id) {
        String sql = "DELETE FROM ReportsGenerated WHERE report_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Generated report deleted!");
        } catch (SQLException e) {
            System.out.println("Error deleting generated report: " + e.getMessage());
        }
    }
}

