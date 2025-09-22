package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdoptionRequestRepository {
    public boolean createAdoptionRequest(AdoptionRequest request) {
        String sql = "INSERT INTO tbl_adoption_request (pet_id, adopter_id, request_date, status, approval_date, remarks, user_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, request.getPetId());
            stmt.setInt(2, request.getAdopterId());
            stmt.setDate(3, request.getRequestDate());
            stmt.setString(4, request.getStatus());
            stmt.setDate(5, request.getApprovalDate());
            stmt.setString(6, request.getRemarks());
            if (request.getUserId() != null) stmt.setInt(7, request.getUserId()); else stmt.setNull(7, Types.INTEGER);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<AdoptionRequest> getAllAdoptionRequests() {
        List<AdoptionRequest> requests = new ArrayList<>();
        String sql = "SELECT * FROM tbl_adoption_request";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                AdoptionRequest request = new AdoptionRequest();
                request.setAdoptionRequestId(rs.getInt("adoption_request_id"));
                request.setPetId(rs.getInt("pet_id"));
                request.setAdopterId(rs.getInt("adopter_id"));
                request.setRequestDate(rs.getDate("request_date"));
                request.setStatus(rs.getString("status"));
                request.setApprovalDate(rs.getDate("approval_date"));
                request.setRemarks(rs.getString("remarks"));
                request.setUserId(rs.getObject("user_id") != null ? rs.getInt("user_id") : null);
                requests.add(request);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return requests;
    }

    public boolean updateRequestStatus(int requestId, String newStatus) {
        String sql = "UPDATE tbl_adoption_request SET status = ? WHERE adoption_request_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newStatus);
            stmt.setInt(2, requestId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteAdoptionRequest(int requestId) {
        String sql = "DELETE FROM tbl_adoption_request WHERE adoption_request_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, requestId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
