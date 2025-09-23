package com.joysistvi.petadoption.dashboard;

import com.joysistvi.petadoption.repository.*;
import java.util.Scanner;

// ========================= USER DASHBOARD =========================
public class UserDashboard {
    private UserRepository repo = new UserRepository();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n=== USER DASHBOARD ===");
            System.out.println("1. Add User");
            System.out.println("2. View Users");
            System.out.println("3. Update User Email");
            System.out.println("4. Delete User");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = scanner.nextInt(); scanner.nextLine();

        boolean running = true;
        while (running) {
            switch (choice) {
                case 1:
                    System.out.print("Username: ");
                    String uname = scanner.nextLine();
                    System.out.print("Password: ");
                    String pass = scanner.nextLine();
                    System.out.print("Full Name: ");
                    String fname = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Role (Adopter, PetOwner, Rescuer, Admin): ");
                    String role = scanner.nextLine();
                    repo.createUser(uname, pass, fname, email, role);
                    break;
                case 2: UserRepository.readUsers(); break;
                case 3:
                    System.out.print("User ID to update: ");
                    int uid = scanner.nextInt(); scanner.nextLine();
                    System.out.print("New Email: ");
                    String newEmail = scanner.nextLine();
                    repo.updateUser(uid, newEmail);
                    break;
                case 4:
                    System.out.print("User ID to delete: ");
                    int delId = scanner.nextInt(); scanner.nextLine();
                    repo.deleteUser(delId);
                    break;
                case 5:
                    running = false; // exit loop
                    break;
                default: System.out.println("Invalid choice!");
            }
        }
        }
    }
}

