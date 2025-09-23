package com.joysistvi.petadoption.dashboard;

import com.joysistvi.petadoption.repository.*;
import java.util.Scanner;

public class PetStatusDashboard {
    private PetStatusHistoryRepository repo = new PetStatusHistoryRepository();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n=== PET STATUS HISTORY DASHBOARD ===");
            System.out.println("1. Add Pet Status Update");
            System.out.println("2. View Status History");
            System.out.println("3. Update Status Record");
            System.out.println("4. Delete Status Record");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = scanner.nextInt(); 
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Pet ID: ");
                    int pid = scanner.nextInt(); 
                    scanner.nextLine();
                    System.out.print("Status Update: ");
                    String stat = scanner.nextLine();
                    System.out.print("Updated By (User ID): ");
                    int uid = scanner.nextInt(); 
                    scanner.nextLine();
                    repo.createHistory(pid, stat, uid);
                    break;

                case 2: 
                    repo.readHistory();
                    break;

                case 3:
                    System.out.print("History ID to update: ");
                    int hidUpdate = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New Status Update: ");
                    String newStatus = scanner.nextLine();
                    repo.updateHistory(hidUpdate, newStatus);
                    break;

                case 4:
                    System.out.print("History ID to delete: ");
                    int hid = scanner.nextInt(); 
                    scanner.nextLine();
                    repo.deleteHistory(hid);
                    break;

                case 5: 
                    return;

                default: 
                    System.out.println("Invalid choice!");
            }
        }
    }
}

