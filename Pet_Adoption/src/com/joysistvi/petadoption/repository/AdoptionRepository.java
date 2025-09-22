package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdoptionRepository {
    public boolean createAdoption(Adoption adoption) {
        String sql = "INSERT INTO tbl_adoption (pet_id, adopter_id, adoption_date, upload_adoption_document, remarks, user_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, adoption.getPetId());
            stmt.setInt(2, adoption.getAdopterId());
            stmt.setDate(3, adoption.getAdoptionDate());
            stmt.setString(4, adoption.getUploadAdoptionDocument());
            stmt.setString(5, adoption.getRemarks());
            if (adoption.getUserId() != null) stmt.setInt(6, adoption.getUserId()); else stmt.setNull(6, Types.INTEGER);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Adoption> getAllAdoptions() {
        List<Adoption> adoptions = new ArrayList<>();
        String sql = "SELECT * FROM tbl_adoption";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Adoption adoption = new Adoption();
                adoption.setAdoptionId(rs.getInt("adoption_id"));
                adoption.setPetId(rs.getInt("pet_id"));
                adoption.setAdopterId(rs.getInt("adopter_id"));
                adoption.setAdoptionDate(rs.getDate("adoption_date"));
                adoption.setUploadAdoptionDocument(rs.getString("upload_adoption_document"));
                adoption.setRemarks(rs.getString("remarks"));
                adoption.setUserId(rs.getObject("user_id") != null ? rs.getInt("user_id") : null);
                adoptions.add(adoption);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return adoptions;
    }

    public boolean updateAdoptionRemarks(int adoptionId, String newRemarks) {
        String sql = "UPDATE tbl_adoption SET remarks = ? WHERE adoption_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newRemarks);
            stmt.setInt(2, adoptionId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteAdoption(int adoptionId) {
        String sql = "DELETE FROM tbl_adoption WHERE adoption_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, adoptionId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}