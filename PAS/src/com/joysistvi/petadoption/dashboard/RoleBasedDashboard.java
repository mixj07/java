package com.joysistvi.petadoption.dashboard;

import com.joysistvi.petadoption.repository.*;
import com.joysistvi.petadoption.main.User;
import java.util.Scanner;

public class RoleBasedDashboard {
    private Scanner scanner = new Scanner(System.in);

    // Repositories
    private UserRepository userRepo = new UserRepository();
    private PetRepository petRepo = new PetRepository();
    private AdoptionRequestRepository adoptionRepo = new AdoptionRequestRepository();
    private ReportRepository reportRepo = new ReportRepository();
    public void showDashboard(User user) {
        while (true) {
            switch (user.getRole()) {
                case "Admin": showAdminMenu(); break;
                case "Adopter": showAdopterMenu(user); break;
                case "PetOwner": showPetOwnerMenu(user); break;
                case "Rescuer": showRescuerMenu(user); break;
                default: System.out.println("Unknown role."); return;
            }
        }
    }

    // ==================== ADMIN ====================
    private void showAdminMenu() {
        System.out.println("\n=== ADMIN DASHBOARD ===");
        System.out.println("1. Manage Users");
        System.out.println("2. Manage Pets");
        System.out.println("3. View Adoption Requests");
        System.out.println("4. View Reports");
        System.out.println("5. Back");
        System.out.print("Choose: ");
        int choice = scanner.nextInt(); scanner.nextLine();

        switch (choice) {
        	case 1:UserRepository.readUsers();
            case 2: petRepo.readPets(); break;
            case 3: adoptionRepo.readRequests(); break;
            case 4: reportRepo.readReports(); break;
            case 5: return;
            default: System.out.println("Invalid choice!");
        }
    }

    // ==================== ADOPTER ====================
    private void showAdopterMenu(User user) {
        System.out.println("\n=== ADOPTER DASHBOARD ===");
        System.out.println("1. Browse Available Pets");
        System.out.println("2. Submit Adoption Request");
        System.out.println("3. View My Requests");
        System.out.println("4. Back");
        System.out.print("Choose: ");
        int choice = scanner.nextInt(); scanner.nextLine();

        switch (choice) {
            case 1:
                petRepo.readAvailablePets();
                break;
            case 2:
                System.out.print("Enter Pet ID: ");
                int petId = scanner.nextInt(); scanner.nextLine();
                adoptionRepo.createRequest(petId, user.getId());
                break;
            case 3:
                adoptionRepo.readRequestsByAdopter(user.getId());
                break;
            case 4: return;
            default: System.out.println("Invalid choice!");
        }
    }

    // ==================== PET OWNER ====================
    private void showPetOwnerMenu(User user) {
        System.out.println("\n=== PET OWNER DASHBOARD ===");
        System.out.println("1. Register New Pet");
        System.out.println("2. Update My Pet Info");
        System.out.println("3. View Adoption Requests for My Pets");
        System.out.println("4. Back");
        System.out.print("Choose: ");
        int choice = scanner.nextInt(); scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Pet Name: ");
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
                petRepo.createPet(user.getId(), name, species, breed, age, gender, desc);
                break;
            case 2:
                System.out.print("Enter Pet ID to Update: ");
                int petId = scanner.nextInt(); scanner.nextLine();
                System.out.print("New Description: ");
                String newDesc = scanner.nextLine();
                petRepo.updatePetDescription(petId, newDesc);
                break;
            case 3:
                adoptionRepo.readRequestsForOwner(user.getId());
                break;
            case 4: return;
            default: System.out.println("Invalid choice!");
        }
    }

    // ==================== RESCUER ====================
    private void showRescuerMenu(User user) {
        System.out.println("\n=== RESCUER DASHBOARD ===");
        System.out.println("1. Report Stray/Rescued Pet");
        System.out.println("2. Transfer Pet to Facility");
        System.out.println("3. Back");
        System.out.print("Choose: ");
        int choice = scanner.nextInt(); scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Pet Description: ");
                String reportDesc = scanner.nextLine();
                reportRepo.createReport(user.getId(), null, reportDesc);
                break;
            case 2:
                System.out.print("Enter Pet ID: ");
                int petId = scanner.nextInt(); scanner.nextLine();
                System.out.print("Enter Facility ID: ");
                int facId = scanner.nextInt(); scanner.nextLine();
                // You can implement transfer logic (update facility count, mark pet unavailable)
                System.out.println("Pet " + petId + " transferred to Facility " + facId);
                break;
            case 3: return;
            default: System.out.println("Invalid choice!");
        }
    }

	public static void show(User loggedInUser) {
		
	}

	public UserRepository getUserRepo() {
		return userRepo;
	}

	public void setUserRepo(UserRepository userRepo) {
		this.userRepo = userRepo;
	}
}


