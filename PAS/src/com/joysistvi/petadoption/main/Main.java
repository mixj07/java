package com.joysistvi.petadoption.main;

import com.joysistvi.petadoption.dashboard.RoleBasedDashboard;

public class Main {
    public static void main(String[] args) {
        AuthService auth = new AuthService();
        RoleBasedDashboard dashboards = new RoleBasedDashboard();

        // login
        User loggedInUser = auth.login();

        if (loggedInUser != null) {
            // send user to the right dashboard
            dashboards.showDashboard(loggedInUser);
        } else {
            System.out.println("Exiting program...");
        }
    }
}
