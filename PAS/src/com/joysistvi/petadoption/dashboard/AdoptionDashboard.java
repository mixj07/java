package com.joysistvi.petadoption.dashboard;

import com.joysistvi.petadoption.repository.AdoptionRequestRepository;
import java.util.Scanner;

public class AdoptionDashboard {
    private AdoptionRequestRepository repo = new AdoptionRequestRepository();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n=== ADOPTION REQUEST DASHBOARD ===");
            System.out.println("1. Add Adoption Request");
            System.out.println("2. View Requests");
            System.out.println("3. Update Request Status");
            System.out.println("4. Delete Request");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = scanner.nextInt(); scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Pet ID: ");
                    int petId = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Adopter ID: ");
                    int adopterId = scanner.nextInt(); scanner.nextLine();
                    repo.createRequest(petId, adopterId);
                    break;
                case 2:
                    repo.readRequests();
                    break;
                case 3:
                    System.out.print("Request ID: ");
                    int rid = scanner.nextInt(); scanner.nextLine();
                    System.out.print("New Status (Pending/Accepted/Rejected): ");
                    String stat = scanner.nextLine();
                    repo.updateRequestStatus(rid, stat);
                    break;
                case 4:
                    System.out.print("Request ID to delete: ");
                    int delId = scanner.nextInt(); scanner.nextLine();
                    repo.deleteRequest(delId);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

