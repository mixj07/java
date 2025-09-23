package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;

public class ReportRepository {

    public void createReport(int reporterId, Integer petId, String description) {
        String sql = "INSERT INTO Reports (reporter_id, pet_id, description) VALUES (?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, reporterId);
            if (petId != null) stmt.setInt(2, petId);
            else stmt.setNull(2, java.sql.Types.INTEGER);
            stmt.setString(3, description);
            stmt.executeUpdate();
            System.out.println("Report submitted!");
        } catch (SQLException e) {
            System.out.println("Error creating report: " + e.getMessage());
        }
    }

    public void readReports() {
        String sql = "SELECT * FROM Reports";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("report_id") + " - Reporter: " +
                                   rs.getInt("reporter_id") + " - Description: " +
                                   rs.getString("description"));
            }
        } catch (SQLException e) {
            System.out.println("Error reading reports: " + e.getMessage());
        }
    }

    public void updateReport(int id, String newDesc) {
        String sql = "UPDATE Reports SET description=? WHERE report_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newDesc);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("Report updated!");
        } catch (SQLException e) {
            System.out.println("Error updating report: " + e.getMessage());
        }
    }

    public void deleteReport(int id) {
        String sql = "DELETE FROM Reports WHERE report_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Report deleted!");
        } catch (SQLException e) {
            System.out.println("Error deleting report: " + e.getMessage());
        }
    }

}
