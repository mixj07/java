package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.repository.PetType;
import com.joysistvi.petadoption.repository.PetTypeRepository;
import java.util.List;
import java.util.Scanner;

public class PetTypeDashboard {
    private PetTypeRepository repo = new PetTypeRepository();

    public void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Pet Type Dashboard ---");
            System.out.println("1. List Pet Types");
            System.out.println("2. Add Pet Type");
            System.out.println("3. Update Type Name");
            System.out.println("4. Delete Pet Type");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: listTypes(); break;
                case 2: addType(scanner); break;
                case 3: updateTypeName(scanner); break;
                case 4: deleteType(scanner); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void listTypes() {
        List<PetType> types = repo.getAllPetTypes();
        for (PetType t : types) {
            System.out.println(t.getPetTypeId() + ": " + t.getPetTypeName());
        }
    }

    private void addType(Scanner scanner) {
        PetType t = new PetType();
        System.out.print("Type Name: "); t.setPetTypeName(scanner.nextLine());
        if (repo.createPetType(t)) System.out.println("Added!"); else System.out.println("Failed.");
    }

    private void updateTypeName(Scanner scanner) {
        System.out.print("Type ID: "); int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("New Name: "); String name = scanner.nextLine();
        if (repo.updatePetTypeName(id, name)) System.out.println("Updated!"); else System.out.println("Failed.");
    }

    private void deleteType(Scanner scanner) {
        System.out.print("Type ID: "); int id = scanner.nextInt(); scanner.nextLine();
        if (repo.deletePetType(id)) System.out.println("Deleted!"); else System.out.println("Failed.");
    }
}
