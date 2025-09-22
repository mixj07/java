package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.repository.Adopter;
import com.joysistvi.petadoption.repository.AdopterRepository;
import java.util.List;
import java.util.Scanner;

public class AdopterDashboard {
    private AdopterRepository repo = new AdopterRepository();

    public void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Adopter Dashboard ---");
            System.out.println("1. List Adopters");
            System.out.println("2. Add Adopter");
            System.out.println("3. Update Adopter Name");
            System.out.println("4. Delete Adopter");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: listAdopters(); break;
                case 2: addAdopter(scanner); break;
                case 3: updateAdopterName(scanner); break;
                case 4: deleteAdopter(scanner); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void listAdopters() {
        List<Adopter> adopters = repo.getAllAdopters();
        for (Adopter a : adopters) {
            System.out.println(a.getAdopterId() + ": " + a.getAdopterName());
        }
    }

    private void addAdopter(Scanner scanner) {
        Adopter a = new Adopter();
        System.out.print("Name: "); a.setAdopterName(scanner.nextLine());
        System.out.print("Contact: "); a.setAdopterContact(scanner.nextLine());
        System.out.print("Email: "); a.setAdopterEmail(scanner.nextLine());
        System.out.print("Address: "); a.setAdopterAddress(scanner.nextLine());
        System.out.print("Profile: "); a.setAdopterProfile(scanner.nextLine());
        System.out.print("Username: "); a.setAdopterUsername(scanner.nextLine());
        System.out.print("Password: "); a.setAdopterPassword(scanner.nextLine());
        if (repo.createAdopter(a)) System.out.println("Added!"); else System.out.println("Failed.");
    }

    private void updateAdopterName(Scanner scanner) {
        System.out.print("Adopter ID: "); int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("New Name: "); String name = scanner.nextLine();
        if (repo.updateAdopterName(id, name)) System.out.println("Updated!"); else System.out.println("Failed.");
    }

    private void deleteAdopter(Scanner scanner) {
        System.out.print("Adopter ID: "); int id = scanner.nextInt(); scanner.nextLine();
        if (repo.deleteAdopter(id)) System.out.println("Deleted!"); else System.out.println("Failed.");
    }
}
