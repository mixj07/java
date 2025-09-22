package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PetRepository {
    public boolean createPet(Pet pet) {
        String sql = "INSERT INTO tbl_pet (pet_owner_id, pet_name, pet_type_id, description, age, gender, health_status, upload_health_history, vaccination_status, proof_of_vaccination, adoption_status, date_registered) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, pet.getPetOwnerId());
            stmt.setString(2, pet.getPetName());
            stmt.setInt(3, pet.getPetTypeId());
            stmt.setString(4, pet.getDescription());
            stmt.setInt(5, pet.getAge());
            stmt.setString(6, pet.getGender());
            stmt.setString(7, pet.getHealthStatus());
            stmt.setString(8, pet.getUploadHealthHistory());
            stmt.setString(9, pet.getVaccinationStatus());
            stmt.setString(10, pet.getProofOfVaccination());
            stmt.setString(11, pet.getAdoptionStatus());
            stmt.setDate(12, pet.getDateRegistered());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Pet> getAllPets() {
        List<Pet> pets = new ArrayList<>();
        String sql = "SELECT * FROM tbl_pet";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Pet pet = new Pet();
                pet.setPetId(rs.getInt("pet_id"));
                pet.setPetOwnerId(rs.getInt("pet_owner_id"));
                pet.setPetName(rs.getString("pet_name"));
                pet.setPetTypeId(rs.getInt("pet_type_id"));
                pet.setDescription(rs.getString("description"));
                pet.setAge(rs.getInt("age"));
                pet.setGender(rs.getString("gender"));
                pet.setHealthStatus(rs.getString("health_status"));
                pet.setUploadHealthHistory(rs.getString("upload_health_history"));
                pet.setVaccinationStatus(rs.getString("vaccination_status"));
                pet.setProofOfVaccination(rs.getString("proof_of_vaccination"));
                pet.setAdoptionStatus(rs.getString("adoption_status"));
                pet.setDateRegistered(rs.getDate("date_registered"));
                pets.add(pet);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pets;
    }

    public boolean updatePetName(int petId, String newName) {
        String sql = "UPDATE tbl_pet SET pet_name = ? WHERE pet_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newName);
            stmt.setInt(2, petId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deletePet(int petId) {
        String sql = "DELETE FROM tbl_pet WHERE pet_id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, petId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}