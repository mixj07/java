package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.repository.Pet;
import com.joysistvi.petadoption.repository.PetRepository;
import java.util.List;
import java.util.Scanner;

public class PetDashboard {
    private PetRepository repo = new PetRepository();

    public void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Pet Dashboard ---");
            System.out.println("1. List Pets");
            System.out.println("2. Add Pet");
            System.out.println("3. Update Pet Name");
            System.out.println("4. Delete Pet");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: listPets(); break;
                case 2: addPet(scanner); break;
                case 3: updatePetName(scanner); break;
                case 4: deletePet(scanner); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void listPets() {
        List<Pet> pets = repo.getAllPets();
        for (Pet p : pets) {
            System.out.println(p.getPetId() + ": " + p.getPetName());
        }
    }

    private void addPet(Scanner scanner) {
        Pet p = new Pet();
        System.out.print("Owner ID: "); p.setPetOwnerId(scanner.nextInt()); scanner.nextLine();
        System.out.print("Name: "); p.setPetName(scanner.nextLine());
        System.out.print("Type ID: "); p.setPetTypeId(scanner.nextInt()); scanner.nextLine();
        System.out.print("Description: "); p.setDescription(scanner.nextLine());
        System.out.print("Age: "); p.setAge(scanner.nextInt()); scanner.nextLine();
        System.out.print("Gender: "); p.setGender(scanner.nextLine());
        System.out.print("Health Status: "); p.setHealthStatus(scanner.nextLine());
        System.out.print("Health History: "); p.setUploadHealthHistory(scanner.nextLine());
        System.out.print("Vaccination Status: "); p.setVaccinationStatus(scanner.nextLine());
        System.out.print("Proof of Vaccination: "); p.setProofOfVaccination(scanner.nextLine());
        System.out.print("Adoption Status: "); p.setAdoptionStatus(scanner.nextLine());
        System.out.print("Date Registered (yyyy-mm-dd): "); p.setDateRegistered(java.sql.Date.valueOf(scanner.nextLine()));
        if (repo.createPet(p)) System.out.println("Added!"); else System.out.println("Failed.");
    }

    private void updatePetName(Scanner scanner) {
        System.out.print("Pet ID: "); int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("New Name: "); String name = scanner.nextLine();
        if (repo.updatePetName(id, name)) System.out.println("Updated!"); else System.out.println("Failed.");
    }

    private void deletePet(Scanner scanner) {
        System.out.print("Pet ID: "); int id = scanner.nextInt(); scanner.nextLine();
        if (repo.deletePet(id)) System.out.println("Deleted!"); else System.out.println("Failed.");
    }
}
