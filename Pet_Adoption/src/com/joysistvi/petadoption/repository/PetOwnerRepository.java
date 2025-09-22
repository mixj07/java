package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PetOwnerRepository {
    public boolean createPetOwner(PetOwner owner) {
        String sql = "INSERT INTO tbl_pet_owner (pet_owner_name, pet_owner_contact, pet_owner_email, pet_owner_address, pet_owner_profile, pet_owner_username, pet_owner_password) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, owner.getPetOwnerName());
            stmt.setString(2, owner.getPetOwnerContact());
            stmt.setString(3, owner.getPetOwnerEmail());
            stmt.setString(4, owner.getPetOwnerAddress());
            stmt.setString(5, owner.getPetOwnerProfile());
            stmt.setString(6, owner.getPetOwnerUsername());
            stmt.setString(7, owner.getPetOwnerPassword());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<PetOwner> getAllPetOwners() {
        List<PetOwner> owners = new ArrayList<>();
        String sql = "SELECT * FROM tbl_pet_owner";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                PetOwner owner = new PetOwner();
                owner.setPetOwnerId(rs.getInt("pet_owner_id"));
                owner.setPetOwnerName(rs.getString("pet_owner_name"));
                owner.setPetOwnerContact(rs.getString("pet_owner_contact"));
                owner.setPetOwnerEmail(rs.getString("pet_owner_email"));
                owner.setPetOwnerAddress(rs.getString("pet_owner_address"));
                owner.setPetOwnerProfile(rs.getString("pet_owner_profile"));
                owner.setPetOwnerUsername(rs.getString("pet_owner_username"));
                owner.setPetOwnerPassword(rs.getString("pet_owner_password"));
                owners.add(owner);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return owners;
    }

    public boolean updatePetOwnerName(int ownerId, String newName) {
        String sql = "UPDATE tbl_pet_owner SET pet_owner_name = ? WHERE pet_owner_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newName);
            stmt.setInt(2, ownerId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deletePetOwner(int ownerId) {
        String sql = "DELETE FROM tbl_pet_owner WHERE pet_owner_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, ownerId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
