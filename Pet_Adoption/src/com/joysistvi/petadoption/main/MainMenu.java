package com.joysistvi.petadoption.main;

import java.util.Scanner;

public class MainMenu {
    public static void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Furever Friends Finder Main Menu ---");
            System.out.println("1. Adopter Dashboard");
            System.out.println("2. Pet Dashboard");
            System.out.println("3. Adoption Dashboard");
            System.out.println("4. Adoption Request Dashboard");
            System.out.println("5. Pet Media Dashboard");
            System.out.println("6. Pet Owner Dashboard");
            System.out.println("7. Pet Type Dashboard");
            System.out.println("8. User Dashboard");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1: new AdopterDashboard().showMenu(scanner); break;
                case 2: new PetDashboard().showMenu(scanner); break;
                case 3: new AdoptionDashboard().showMenu(scanner); break;
                case 4: new AdoptionRequestDashboard().showMenu(scanner); break;
                case 5: new PetMediaDashboard().showMenu(scanner); break;
                case 6: new PetOwnerDashboard().showMenu(scanner); break;
                case 7: new PetTypeDashboard().showMenu(scanner); break;
                case 8: new UserDashboard().showMenu(scanner); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}