package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.dashboard.*;
import java.util.Scanner;

public class MainMenu {
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n=== FURR-EVER FRIENDS FINDER MAIN MENU ===");
            System.out.println("1. User Dashboard");
            System.out.println("2. Pet Dashboard");
            System.out.println("3. Adoption Request Dashboard");
            System.out.println("4. Report Dashboard");
            System.out.println("5. Facility Dashboard");
            System.out.println("6. Pet Status History Dashboard");
            System.out.println("7. Generated Reports Dashboard");
            System.out.println("8. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt(); scanner.nextLine();

            switch (choice) {
                case 1: new UserDashboard().showMenu(); break;
                case 2: new PetDashboard().showMenu(); break;
                case 3: new AdoptionDashboard().showMenu(); break;
                case 4: new ReportDashboard().showMenu(); break;
                case 5: new FacilityDashboard().showMenu(); break;
                case 6: new PetStatusDashboard().showMenu(); break;
                case 7: new ReportsGeneratedDashboard().showMenu(); break;
                case 8:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

