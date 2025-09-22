package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.repository.Adoption;
import com.joysistvi.petadoption.repository.AdoptionRepository;
import java.util.List;
import java.util.Scanner;

public class AdoptionDashboard {
    private AdoptionRepository repo = new AdoptionRepository();

    public void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Adoption Dashboard ---");
            System.out.println("1. List Adoptions");
            System.out.println("2. Add Adoption");
            System.out.println("3. Update Adoption Remarks");
            System.out.println("4. Delete Adoption");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: listAdoptions(); break;
                case 2: addAdoption(scanner); break;
                case 3: updateAdoptionRemarks(scanner); break;
                case 4: deleteAdoption(scanner); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void listAdoptions() {
        List<Adoption> adoptions = repo.getAllAdoptions();
        for (Adoption a : adoptions) {
            System.out.println(a.getAdoptionId() + ": Pet " + a.getPetId() + ", Adopter " + a.getAdopterId());
        }
    }

    private void addAdoption(Scanner scanner) {
        Adoption a = new Adoption();
        System.out.print("Pet ID: "); a.setPetId(scanner.nextInt()); scanner.nextLine();
        System.out.print("Adopter ID: "); a.setAdopterId(scanner.nextInt()); scanner.nextLine();
        System.out.print("Adoption Date (yyyy-mm-dd): "); a.setAdoptionDate(java.sql.Date.valueOf(scanner.nextLine()));
        System.out.print("Upload Document: "); a.setUploadAdoptionDocument(scanner.nextLine());
        System.out.print("Remarks: "); a.setRemarks(scanner.nextLine());
        System.out.print("User ID (or blank): "); String userIdStr = scanner.nextLine();
        a.setUserId(userIdStr.isEmpty() ? null : Integer.valueOf(userIdStr));
        if (repo.createAdoption(a)) System.out.println("Added!"); else System.out.println("Failed.");
    }

    private void updateAdoptionRemarks(Scanner scanner) {
        System.out.print("Adoption ID: "); int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("New Remarks: "); String remarks = scanner.nextLine();
        if (repo.updateAdoptionRemarks(id, remarks)) System.out.println("Updated!"); else System.out.println("Failed.");
    }

    private void deleteAdoption(Scanner scanner) {
        System.out.print("Adoption ID: "); int id = scanner.nextInt(); scanner.nextLine();
        if (repo.deleteAdoption(id)) System.out.println("Deleted!"); else System.out.println("Failed.");
    }
}