package com.joysistvi.petadoption.dashboard;

import com.joysistvi.petadoption.repository.*;
import java.util.Scanner;

public class ReportDashboard {
	private ReportRepository repo = new ReportRepository();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n=== REPORT DASHBOARD ===");
            System.out.println("1. Submit Report");
            System.out.println("2. View Reports");
            System.out.println("3. Delete Report");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = scanner.nextInt(); scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Reporter ID: ");
                    int reporter = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Pet ID (or 0 if none): ");
                    int petId = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Description: ");
                    String desc = scanner.nextLine();
                    repo.createReport(reporter, petId == 0 ? null : petId, desc);
                    break;
                case 2: repo.readReports(); break;
                case 3:
                    System.out.print("Report ID to delete: ");
                    int rid = scanner.nextInt(); scanner.nextLine();
                    repo.deleteReport(rid);
                    break;
                case 4: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
