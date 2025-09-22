package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.repository.AdoptionRequest;
import com.joysistvi.petadoption.repository.AdoptionRequestRepository;
import java.util.List;
import java.util.Scanner;

public class AdoptionRequestDashboard {
    private AdoptionRequestRepository repo = new AdoptionRequestRepository();

    public void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Adoption Request Dashboard ---");
            System.out.println("1. List Requests");
            System.out.println("2. Add Request");
            System.out.println("3. Update Request Status");
            System.out.println("4. Delete Request");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: listRequests(); break;
                case 2: addRequest(scanner); break;
                case 3: updateRequestStatus(scanner); break;
                case 4: deleteRequest(scanner); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void listRequests() {
        List<AdoptionRequest> requests = repo.getAllAdoptionRequests();
        for (AdoptionRequest r : requests) {
            System.out.println(r.getAdoptionRequestId() + ": Pet " + r.getPetId() + ", Adopter " + r.getAdopterId() + ", Status: " + r.getStatus());
        }
    }

    private void addRequest(Scanner scanner) {
        AdoptionRequest r = new AdoptionRequest();
        System.out.print("Pet ID: "); r.setPetId(scanner.nextInt()); scanner.nextLine();
        System.out.print("Adopter ID: "); r.setAdopterId(scanner.nextInt()); scanner.nextLine();
        System.out.print("Request Date (yyyy-mm-dd): "); r.setRequestDate(java.sql.Date.valueOf(scanner.nextLine()));
        System.out.print("Status: "); r.setStatus(scanner.nextLine());
        System.out.print("Approval Date (yyyy-mm-dd or blank): "); String approvalDateStr = scanner.nextLine();
        r.setApprovalDate(approvalDateStr.isEmpty() ? null : java.sql.Date.valueOf(approvalDateStr));
        System.out.print("Remarks: "); r.setRemarks(scanner.nextLine());
        System.out.print("User ID (or blank): "); String userIdStr = scanner.nextLine();
        r.setUserId(userIdStr.isEmpty() ? null : Integer.valueOf(userIdStr));
        if (repo.createAdoptionRequest(r)) System.out.println("Added!"); else System.out.println("Failed.");
    }

    private void updateRequestStatus(Scanner scanner) {
        System.out.print("Request ID: "); int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("New Status: "); String status = scanner.nextLine();
        if (repo.updateRequestStatus(id, status)) System.out.println("Updated!"); else System.out.println("Failed.");
    }

    private void deleteRequest(Scanner scanner) {
        System.out.print("Request ID: "); int id = scanner.nextInt(); scanner.nextLine();
        if (repo.deleteAdoptionRequest(id)) System.out.println("Deleted!"); else System.out.println("Failed.");
    }
}
