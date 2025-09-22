package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PetTypeRepository {
    public boolean createPetType(PetType type) {
        String sql = "INSERT INTO tbl_pet_type (pet_type_name) VALUES (?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, type.getPetTypeName());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<PetType> getAllPetTypes() {
        List<PetType> types = new ArrayList<>();
        String sql = "SELECT * FROM tbl_pet_type";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                PetType type = new PetType();
                type.setPetTypeId(rs.getInt("pet_type_id"));
                type.setPetTypeName(rs.getString("pet_type_name"));
                types.add(type);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return types;
    }

    public boolean updatePetTypeName(int typeId, String newName) {
        String sql = "UPDATE tbl_pet_type SET pet_type_name = ? WHERE pet_type_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newName);
            stmt.setInt(2, typeId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deletePetType(int typeId) {
        String sql = "DELETE FROM tbl_pet_type WHERE pet_type_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, typeId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
