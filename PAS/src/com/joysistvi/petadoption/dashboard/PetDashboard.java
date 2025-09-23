package com.joysistvi.petadoption.dashboard;

import com.joysistvi.petadoption.repository.PetRepository;
import java.util.Scanner;

public class PetDashboard {
    private PetRepository repo = new PetRepository();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n=== PET DASHBOARD ===");
            System.out.println("1. Add Pet");
            System.out.println("2. View Pets");
            System.out.println("3. Update Pet Status");
            System.out.println("4. Delete Pet");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose: ");

            int choice = scanner.nextInt(); scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Owner ID: ");
                    int owner = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Species: ");
                    String species = scanner.nextLine();
                    System.out.print("Breed: ");
                    String breed = scanner.nextLine();
                    System.out.print("Age: ");
                    int age = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Gender (Male/Female): ");
                    String gender = scanner.nextLine();
                    System.out.print("Description: ");
                    String desc = scanner.nextLine();
                    repo.createPet(owner, name, species, breed, age, gender, desc);
                    break;

                case 2:
                    repo.readPets();
                    break;

                case 3:
                    System.out.print("Pet ID: ");
                    int pid = scanner.nextInt(); scanner.nextLine();
                    System.out.print("New Status: ");
                    String status = scanner.nextLine();
                    repo.updatePetStatus(pid, status);
                    break;

                case 4:
                    System.out.print("Pet ID to delete: ");
                    int delId = scanner.nextInt(); scanner.nextLine();
                    repo.deletePet(delId);
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

