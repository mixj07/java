package com.joysistvi.petadoption.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.joysistvi.util.dbconnection.DbConnection;

public class RegistrationService {
    private Scanner scanner = new Scanner(System.in);

    public void selfRegister() {
        System.out.println("=== User Registration ===");

        System.out.print("Full Name: ");
        String fullName = scanner.nextLine();

        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        // Role selection menu for normal users
        String role = "";
        while (true) {
            System.out.println("Select Role to Register:");
            System.out.println("1. Pet Owner");
            System.out.println("2. Adopter");
            System.out.println("3. Rescuer");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 1) {
                role = "PetOwner";
                break;
            } else if (choice == 2) {
                role = "Adopter";
                break;
            } else if (choice == 3) {
                role = "Rescuer";
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        // Insert user into database
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO Users (username, password, full_name, email, phone, role) VALUES (?, ?, ?, ?, ?, ?)")) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, fullName);
            stmt.setString(4, email);
            stmt.setString(5, phone);
            stmt.setString(6, role);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Registration successful! You can now log in as " + role + ".");
            }

        } catch (SQLException e) {
            System.out.println("Error during registration: " + e.getMessage());
        }
    }
}


