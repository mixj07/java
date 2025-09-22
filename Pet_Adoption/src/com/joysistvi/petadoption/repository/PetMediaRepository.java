package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PetMediaRepository {
    public boolean createPetMedia(PetMedia media) {
        String sql = "INSERT INTO tbl_pet_media (pet_id, pet_media_name, pet_media_url) VALUES (?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, media.getPetId());
            stmt.setString(2, media.getPetMediaName());
            stmt.setString(3, media.getPetMediaUrl());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<PetMedia> getAllPetMedia() {
        List<PetMedia> mediaList = new ArrayList<>();
        String sql = "SELECT * FROM tbl_pet_media";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                PetMedia media = new PetMedia();
                media.setPetMediaId(rs.getInt("pet_media_id"));
                media.setPetId(rs.getInt("pet_id"));
                media.setPetMediaName(rs.getString("pet_media_name"));
                media.setPetMediaUrl(rs.getString("pet_media_url"));
                mediaList.add(media);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mediaList;
    }

    public boolean updatePetMediaName(int mediaId, String newName) {
        String sql = "UPDATE tbl_pet_media SET pet_media_name = ? WHERE pet_media_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newName);
            stmt.setInt(2, mediaId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deletePetMedia(int mediaId) {
        String sql = "DELETE FROM tbl_pet_media WHERE pet_media_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, mediaId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
