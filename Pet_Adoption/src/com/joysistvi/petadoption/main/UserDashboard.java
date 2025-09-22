package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.repository.User;
import com.joysistvi.petadoption.repository.UserRepository;
import java.util.List;
import java.util.Scanner;

public class UserDashboard {
    private UserRepository repo = new UserRepository();

    public void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- User Dashboard ---");
            System.out.println("1. List Users");
            System.out.println("2. Add User");
            System.out.println("3. Update User Email");
            System.out.println("4. Delete User");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: listUsers(); break;
                case 2: addUser(scanner); break;
                case 3: updateUserEmail(scanner); break;
                case 4: deleteUser(scanner); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void listUsers() {
        List<User> users = repo.getAllUsers();
        for (User u : users) {
            System.out.println(u.getId() + ": " + u.getUsername() + " (" + u.getEmail() + ")");
        }
    }

    private void addUser(Scanner scanner) {
        User u = new User();
        System.out.print("Username: "); u.setUsername(scanner.nextLine());
        System.out.print("Email: "); u.setEmail(scanner.nextLine());
        System.out.print("Password: "); u.setPassword(scanner.nextLine());
        System.out.print("Role: "); u.setRole(scanner.nextLine());
        if (repo.createUser(u)) System.out.println("Added!"); else System.out.println("Failed.");
    }

    private void updateUserEmail(Scanner scanner) {
        System.out.print("User ID: "); int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("New Email: "); String email = scanner.nextLine();
        if (repo.updateUserEmail(id, email)) System.out.println("Updated!"); else System.out.println("Failed.");
    }

    private void deleteUser(Scanner scanner) {
        System.out.print("User ID: "); int id = scanner.nextInt(); scanner.nextLine();
        if (repo.deleteUser(id)) System.out.println("Deleted!"); else System.out.println("Failed.");
    }
}
