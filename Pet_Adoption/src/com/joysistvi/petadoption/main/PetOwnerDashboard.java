package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.repository.PetOwner;
import com.joysistvi.petadoption.repository.PetOwnerRepository;
import java.util.List;
import java.util.Scanner;

public class PetOwnerDashboard {
    private PetOwnerRepository repo = new PetOwnerRepository();

    public void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Pet Owner Dashboard ---");
            System.out.println("1. List Pet Owners");
            System.out.println("2. Add Pet Owner");
            System.out.println("3. Update Owner Name");
            System.out.println("4. Delete Pet Owner");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: listOwners(); break;
                case 2: addOwner(scanner); break;
                case 3: updateOwnerName(scanner); break;
                case 4: deleteOwner(scanner); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void listOwners() {
        List<PetOwner> owners = repo.getAllPetOwners();
        for (PetOwner o : owners) {
            System.out.println(o.getPetOwnerId() + ": " + o.getPetOwnerName());
        }
    }

    private void addOwner(Scanner scanner) {
        PetOwner o = new PetOwner();
        System.out.print("Name: "); o.setPetOwnerName(scanner.nextLine());
        System.out.print("Contact: "); o.setPetOwnerContact(scanner.nextLine());
        System.out.print("Email: "); o.setPetOwnerEmail(scanner.nextLine());
        System.out.print("Address: "); o.setPetOwnerAddress(scanner.nextLine());
        System.out.print("Profile: "); o.setPetOwnerProfile(scanner.nextLine());
        System.out.print("Username: "); o.setPetOwnerUsername(scanner.nextLine());
        System.out.print("Password: "); o.setPetOwnerPassword(scanner.nextLine());
        if (repo.createPetOwner(o)) System.out.println("Added!"); else System.out.println("Failed.");
    }

    private void updateOwnerName(Scanner scanner) {
        System.out.print("Owner ID: "); int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("New Name: "); String name = scanner.nextLine();
        if (repo.updatePetOwnerName(id, name)) System.out.println("Updated!"); else System.out.println("Failed.");
    }

    private void deleteOwner(Scanner scanner) {
        System.out.print("Owner ID: "); int id = scanner.nextInt(); scanner.nextLine();
        if (repo.deletePetOwner(id)) System.out.println("Deleted!"); else System.out.println("Failed.");
    }
}
