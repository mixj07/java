package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdopterRepository {
    public boolean createAdopter(Adopter adopter) {
        String sql = "INSERT INTO tbl_adopter (adopter_name, adopter_contact, adopter_email, adopter_address, adopter_profile, adopter_username, adopter_password) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, adopter.getAdopterName());
            stmt.setString(2, adopter.getAdopterContact());
            stmt.setString(3, adopter.getAdopterEmail());
            stmt.setString(4, adopter.getAdopterAddress());
            stmt.setString(5, adopter.getAdopterProfile());
            stmt.setString(6, adopter.getAdopterUsername());
            stmt.setString(7, adopter.getAdopterPassword());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Adopter> getAllAdopters() {
        List<Adopter> adopters = new ArrayList<>();
        String sql = "SELECT * FROM tbl_adopter";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Adopter adopter = new Adopter();
                adopter.setAdopterId(rs.getInt("adopter_id"));
                adopter.setAdopterName(rs.getString("adopter_name"));
                adopter.setAdopterContact(rs.getString("adopter_contact"));
                adopter.setAdopterEmail(rs.getString("adopter_email"));
                adopter.setAdopterAddress(rs.getString("adopter_address"));
                adopter.setAdopterProfile(rs.getString("adopter_profile"));
                adopter.setAdopterUsername(rs.getString("adopter_username"));
                adopter.setAdopterPassword(rs.getString("adopter_password"));
                adopters.add(adopter);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return adopters;
    }

    public boolean updateAdopterName(int adopterId, String newName) {
        String sql = "UPDATE tbl_adopter SET adopter_name = ? WHERE adopter_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newName);
            stmt.setInt(2, adopterId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteAdopter(int adopterId) {
        String sql = "DELETE FROM tbl_adopter WHERE adopter_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, adopterId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
