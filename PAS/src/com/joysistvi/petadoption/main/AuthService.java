package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.repository.UserRepository;

import java.util.Scanner;

public class AuthService {
    private Scanner scanner = new Scanner(System.in);
    private RegistrationService registrationService = new RegistrationService();

    public User login() {
        while (true) {
            System.out.println("Select Role:");
            System.out.println("1. Admin");
            System.out.println("2. Pet Owner");
            System.out.println("3. Adopter");
            System.out.println("4. Rescuer");
            System.out.println("5. Register (New User)"); // <-- new option
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 5) {
                // Call registration for normal users
                registrationService.selfRegister();
                continue; // back to login menu
            }

            String role = switch (choice) {
                case 1 -> "Admin";
                case 2 -> "PetOwner";
                case 3 -> "Adopter";
                case 4 -> "Rescuer";
                default -> "";
            };

            System.out.print("Username: ");
            String username = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (role.equals("Admin")) {
                User admin = UserRepository.getUserByUsernameAndRole(username, "Admin");
                if (admin != null && admin.getPassword().equals(password)) {
                    System.out.println("Admin login successful!");
                    return admin;
                } else {
                    System.out.println("Invalid admin credentials!");
                }
            } else {
                User user = UserRepository.getUserByUsernameAndRole(username, role);
                if (user != null) {
                    if (user.getPassword().equals(password)) {
                        System.out.println("Login successful!");
                        return user;
                    } else {
                        System.out.println("Incorrect password.");
                    }
                } else {
                    System.out.println("User not found. Do you want to register? (yes/no)");
                    String response = scanner.nextLine();
                    if (response.equalsIgnoreCase("yes")) {
                        registrationService.selfRegister();
                    }
                }
            }
        }
    }
}





