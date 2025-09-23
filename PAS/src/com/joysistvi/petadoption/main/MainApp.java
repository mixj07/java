package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.dashboard.RoleBasedDashboard;

public class MainApp {
    public static void main(String[] args) {
        AuthService authService = new AuthService();
        User loggedInUser = null;

        while (loggedInUser == null) {
            loggedInUser = authService.login();
        }

        // Redirect based on role
        switch (loggedInUser.getRole()) {
            case "Admin" -> RoleBasedDashboard.show(loggedInUser);
            default -> RoleBasedDashboard.show(loggedInUser);
        }
    }
}


