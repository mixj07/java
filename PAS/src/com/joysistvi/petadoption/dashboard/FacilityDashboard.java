package com.joysistvi.petadoption.dashboard;

import com.joysistvi.petadoption.repository.*;
import java.util.Scanner;

public class FacilityDashboard {
	private FacilityRepository repo = new FacilityRepository();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n=== FACILITY DASHBOARD ===");
            System.out.println("1. Add Facility");
            System.out.println("2. View Facilities");
            System.out.println("3. Update Facility Count");
            System.out.println("4. Delete Facility");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = scanner.nextInt(); scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Facility Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Capacity: ");
                    int cap = scanner.nextInt(); scanner.nextLine();
                    repo.createFacility(name, cap);
                    break;
                case 2: repo.readFacilities(); break;
                case 3:
                    System.out.print("Facility ID: ");
                    int fid = scanner.nextInt(); scanner.nextLine();
                    System.out.print("New Count: ");
                    int count = scanner.nextInt(); scanner.nextLine();
                    repo.updateFacilityCapacity(fid, count);
                    break;
                case 4:
                    System.out.print("Facility ID to delete: ");
                    int delId = scanner.nextInt(); scanner.nextLine();
                    repo.deleteFacility(delId);
                    break;
                case 5: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
