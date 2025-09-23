package com.joysistvi.petadoption.repository;

import com.joysistvi.util.dbconnection.DbConnection;
import java.sql.*;

public class PetRepository {

    public void createPet(int ownerId, String name, String species, String breed, int age, String gender, String description) {
        String sql = "INSERT INTO Pets (owner_id, name, species, breed, age, gender, description) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, ownerId);
            stmt.setString(2, name);
            stmt.setString(3, species);
            stmt.setString(4, breed);
            stmt.setInt(5, age);
            stmt.setString(6, gender);
            stmt.setString(7, description);
            stmt.executeUpdate();
            System.out.println("Pet created successfully!");
        } catch (SQLException e) {
            System.out.println("Error creating pet: " + e.getMessage());
        }
    }

    public void readPets() {
        String sql = "SELECT * FROM Pets";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("pet_id") + " - " +
                                   rs.getString("name") + " - " +
                                   rs.getString("species") + " - " +
                                   rs.getString("status"));
            }
        } catch (SQLException e) {
            System.out.println("Error reading pets: " + e.getMessage());
        }
    }

    public void updatePetStatus(int id, String status) {
        String sql = "UPDATE Pets SET status=? WHERE pet_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("Pet status updated successfully!");
        } catch (SQLException e) {
            System.out.println("Error updating pet: " + e.getMessage());
        }
    }

    public void deletePet(int id) {
        String sql = "DELETE FROM Pets WHERE pet_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Pet deleted successfully!");
        } catch (SQLException e) {
            System.out.println("Error deleting pet: " + e.getMessage());
        }
    }
    
    public void readAvailablePets() {
        String sql = "SELECT * FROM Pets WHERE status='Available'";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("pet_id") + " - " +
                                   rs.getString("name") + " (" +
                                   rs.getString("species") + ")");
            }
        } catch (SQLException e) {
            System.out.println("Error reading available pets: " + e.getMessage());
        }
    }


    public void updatePetDescription(int petId, String desc) {
        String sql = "UPDATE Pets SET description=? WHERE pet_id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, desc);
            stmt.setInt(2, petId);
            stmt.executeUpdate();
            System.out.println("Pet updated!");
        } catch (SQLException e) {
            System.out.println("Error updating pet: " + e.getMessage());
        }
    }

}
