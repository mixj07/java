package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.repository.PetMedia;
import com.joysistvi.petadoption.repository.PetMediaRepository;
import java.util.List;
import java.util.Scanner;

public class PetMediaDashboard {
    private PetMediaRepository repo = new PetMediaRepository();

    public void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Pet Media Dashboard ---");
            System.out.println("1. List Pet Media");
            System.out.println("2. Add Pet Media");
            System.out.println("3. Update Media Name");
            System.out.println("4. Delete Pet Media");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: listMedia(); break;
                case 2: addMedia(scanner); break;
                case 3: updateMediaName(scanner); break;
                case 4: deleteMedia(scanner); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void listMedia() {
        List<PetMedia> mediaList = repo.getAllPetMedia();
        for (PetMedia m : mediaList) {
            System.out.println(m.getPetMediaId() + ": " + m.getPetMediaName() + " (" + m.getPetMediaUrl() + ")");
        }
    }

    private void addMedia(Scanner scanner) {
        PetMedia m = new PetMedia();
        System.out.print("Pet ID: "); m.setPetId(scanner.nextInt()); scanner.nextLine();
        System.out.print("Media Name: "); m.setPetMediaName(scanner.nextLine());
        System.out.print("Media URL: "); m.setPetMediaUrl(scanner.nextLine());
        if (repo.createPetMedia(m)) System.out.println("Added!"); else System.out.println("Failed.");
    }

    private void updateMediaName(Scanner scanner) {
        System.out.print("Media ID: "); int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("New Name: "); String name = scanner.nextLine();
        if (repo.updatePetMediaName(id, name)) System.out.println("Updated!"); else System.out.println("Failed.");
    }

    private void deleteMedia(Scanner scanner) {
        System.out.print("Media ID: "); int id = scanner.nextInt(); scanner.nextLine();
        if (repo.deletePetMedia(id)) System.out.println("Deleted!"); else System.out.println("Failed.");
    }
}
