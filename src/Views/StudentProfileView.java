package Views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import Models.Registration;
import Models.Subject;
import Controllers.StudentProfileController;

public class StudentProfileView extends JFrame {
    private JLabel studentNameLabel;
    private JLabel studentIdLabel;
    private JLabel emailLabel;
    private JLabel schoolLabel;
    private JLabel ageLabel;
    private JLabel totalCreditsLabel;
    private JLabel registeredCoursesLabel;
    private JTable registrationTable;
    private DefaultTableModel tableModel;
    private JButton backToRegistrationButton;
    private JButton refreshButton;
    private JButton logoutButton;
    private StudentProfileController controller;
    
    public StudentProfileView() {
        setTitle("Student Profile - Registration History");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        
        initComponents();
        layoutComponents();
    }
    
    private void initComponents() {
        // Labels for student info
        studentNameLabel = new JLabel("Name: ");
        studentIdLabel = new JLabel("Student ID: ");
        emailLabel = new JLabel("Email: ");
        schoolLabel = new JLabel("School: ");
        ageLabel = new JLabel("Age: ");
        totalCreditsLabel = new JLabel("Total Credits: 0");
        registeredCoursesLabel = new JLabel("Registered Courses: 0");
        
        // Table for registrations
        String[] columnNames = {"Subject Code", "Subject Name", "Credits", "Instructor", 
                               "Registration Time", "Status", "Grade"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        registrationTable = new JTable(tableModel);
        registrationTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        registrationTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        registrationTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        registrationTable.getColumnModel().getColumn(2).setPreferredWidth(60);
        registrationTable.getColumnModel().getColumn(3).setPreferredWidth(150);
        registrationTable.getColumnModel().getColumn(4).setPreferredWidth(150);
        registrationTable.getColumnModel().getColumn(5).setPreferredWidth(100);
        registrationTable.getColumnModel().getColumn(6).setPreferredWidth(60);
        
        // Buttons
        backToRegistrationButton = new JButton("Register New Course");
        refreshButton = new JButton("Refresh");
        logoutButton = new JButton("Logout");
        
        // Button actions
        backToRegistrationButton.addActionListener(e -> {
            if (controller != null) {
                controller.showRegistrationView();
            }
        });
        
        refreshButton.addActionListener(e -> {
            if (controller != null) {
                controller.refreshProfile();
            }
        });
        
        logoutButton.addActionListener(e -> {
            if (controller != null) {
                controller.handleLogout();
            }
        });
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        // Top Panel - Student Information
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Student info panel
        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Row 1
        gbc.gridx = 0;
        gbc.gridy = 0;
        infoPanel.add(studentNameLabel, gbc);
        
        gbc.gridx = 1;
        infoPanel.add(studentIdLabel, gbc);
        
        gbc.gridx = 2;
        infoPanel.add(emailLabel, gbc);
        
        // Row 2
        gbc.gridx = 0;
        gbc.gridy = 1;
        infoPanel.add(schoolLabel, gbc);
        
        gbc.gridx = 1;
        infoPanel.add(ageLabel, gbc);
        
        gbc.gridx = 2;
        infoPanel.add(new JLabel(""), gbc); // Empty cell
        
        // Stats panel
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        statsPanel.add(totalCreditsLabel);
        statsPanel.add(Box.createHorizontalStrut(20));
        statsPanel.add(registeredCoursesLabel);
        statsPanel.add(Box.createHorizontalStrut(20));
        statsPanel.add(logoutButton);
        
        topPanel.add(infoPanel, BorderLayout.CENTER);
        topPanel.add(statsPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Center - Registration History Table
        JScrollPane scrollPane = new JScrollPane(registrationTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registration History"));
        add(scrollPane, BorderLayout.CENTER);
        
        // Bottom Panel - Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(backToRegistrationButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Success message panel (initially hidden)
        createSuccessPanel();
    }
    
    private void createSuccessPanel() {
        // This will be shown temporarily when a new registration is successful
    }
    
    public void setController(StudentProfileController controller) {
        this.controller = controller;
    }
    
    public void updateStudentInfo(String name, String studentId, String email, 
                                 String school, int age) {
        studentNameLabel.setText("Name: " + name);
        studentIdLabel.setText("Student ID: " + studentId);
        emailLabel.setText("Email: " + email);
        schoolLabel.setText("School: " + school);
        ageLabel.setText("Age: " + age + " years");
    }
    
    public void updateRegistrationTable(List<Registration> registrations, List<Subject> subjects) {
        tableModel.setRowCount(0);
        int totalCredits = 0;
        int registeredCount = 0;
        
        for (Registration reg : registrations) {
            Subject subject = subjects.stream()
                .filter(s -> s.getSubjectCode().equals(reg.getSubjectCode()))
                .findFirst()
                .orElse(null);
                
            if (subject != null) {
                String grade = reg.getGrade() != null && !reg.getGrade().isEmpty() 
                    ? reg.getGrade() : "-";
                    
                Object[] row = {
                    reg.getSubjectCode(),
                    subject.getSubjectName(),
                    subject.getCredits(),
                    subject.getInstructor(),
                    reg.getRegistrationTime().toString(),
                    reg.getStatus(),
                    grade
                };
                tableModel.addRow(row);
                
                totalCredits += subject.getCredits();
                registeredCount++;
            }
        }
        
        totalCreditsLabel.setText("Total Credits: " + totalCredits);
        registeredCoursesLabel.setText("Registered Courses: " + registeredCount);
    }
    
    public void showSuccessMessage(String subjectName) {
        // Show a success banner at the top of the window
        JPanel successPanel = new JPanel();
        successPanel.setBackground(new Color(144, 238, 144)); // Light green
        successPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel successLabel = new JLabel("✓ Successfully registered for: " + subjectName);
        successLabel.setFont(new Font("Arial", Font.BOLD, 14));
        successPanel.add(successLabel);
        
        // Add to top of frame temporarily
        add(successPanel, BorderLayout.PAGE_START);
        revalidate();
        repaint();
        
        // Remove after 3 seconds
        Timer timer = new Timer(3000, e -> {
            remove(successPanel);
            revalidate();
            repaint();
        });
        timer.setRepeats(false);
        timer.start();
    }
    
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
    
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}