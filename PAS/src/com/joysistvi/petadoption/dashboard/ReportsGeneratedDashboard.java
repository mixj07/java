package com.joysistvi.petadoption.dashboard;

import com.joysistvi.petadoption.repository.*;
import java.util.Scanner;

public class ReportsGeneratedDashboard {
	private ReportsGeneratedRepository repo = new ReportsGeneratedRepository();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n=== GENERATED REPORTS DASHBOARD ===");
            System.out.println("1. Add Generated Report");
            System.out.println("2. View Reports");
            System.out.println("3. Delete Report");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = scanner.nextInt(); scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Admin ID: ");
                    int aid = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Report Type: ");
                    String type = scanner.nextLine();
                    repo.createGeneratedReport(aid, type);
                    break;
                case 2: repo.readGeneratedReports(); break;
                case 3:
                    System.out.print("Generated Report ID to delete: ");
                    int rid = scanner.nextInt(); scanner.nextLine();
                    repo.deleteGeneratedReport(rid);
                    break;
                case 4: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
