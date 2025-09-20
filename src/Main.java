// File: Main.java
import javax.swing.*;

import Controllers.LoginController;
import Models.Database;
import Utils.CSVManager;
import Views.LoginView;

public class Main {
    public static void main(String[] args) {
        // Set Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Initialize database
        Database.getInstance();
        
        // Start application
        SwingUtilities.invokeLater(() -> {
            LoginView loginView = new LoginView();
            LoginController loginController = new LoginController(loginView);
            loginView.setVisible(true);
            
            // Add shutdown hook to save data
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                CSVManager.exportAllData();
                System.out.println("Data saved to CSV files");
            }));
        });
    }
}