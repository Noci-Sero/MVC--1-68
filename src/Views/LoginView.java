package Views;

import javax.swing.*;

import Controllers.LoginController;

import java.awt.*;

public class LoginView extends JFrame {
    private JTextField studentIdField;
    private JTextField emailField;
    private JButton loginButton;
    private LoginController controller;
    
    public LoginView() {
        setTitle("Student Login - Course Registration System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null);
        
        initComponents();
        layoutComponents();
    }
    
    private void initComponents() {
        studentIdField = new JTextField(20);
        emailField = new JTextField(20);
        loginButton = new JButton("Login");
        
        loginButton.addActionListener(e -> {
            if (controller != null) {
                controller.handleLogin(studentIdField.getText(), emailField.getText());
            }
        });
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Title
        JLabel titleLabel = new JLabel("Student Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);
        
        // Student ID
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Student ID:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(studentIdField, gbc);
        
        // Email
        gbc.gridy = 2;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(emailField, gbc);
        
        // Login button
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        mainPanel.add(loginButton, gbc);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Info panel
        JPanel infoPanel = new JPanel();
        infoPanel.add(new JLabel("Use Student ID (69XXXXXX) and email to login"));
        add(infoPanel, BorderLayout.SOUTH);
    }
    
    public void setController(LoginController controller) {
        this.controller = controller;
    }
    
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    public void clearFields() {
        studentIdField.setText("");
        emailField.setText("");
    }
}