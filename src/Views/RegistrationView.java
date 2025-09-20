package Views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import Controllers.RegistrationController;
import Models.Subject;

import java.awt.*;
import java.util.List;

public class RegistrationView extends JFrame {
    private JTable availableSubjectsTable;
    private DefaultTableModel tableModel;
    private JButton registerButton;
    private JButton viewDetailsButton;
    private JButton refreshButton;
    private JButton logoutButton;
    private JLabel studentInfoLabel;
    private JLabel registrationCountLabel;
    private RegistrationController controller;
    
    public RegistrationView() {
        setTitle("Course Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        
        initComponents();
        layoutComponents();
    }
    
    private void initComponents() {
        String[] columnNames = {"Code", "Subject Name", "Credits", "Instructor", 
                               "Prerequisite", "Max", "Current", "Available"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        availableSubjectsTable = new JTable(tableModel);
        availableSubjectsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        registerButton = new JButton("Register Selected Subject");
        viewDetailsButton = new JButton("View Details");
        refreshButton = new JButton("Refresh");
        logoutButton = new JButton("Logout");
        
        studentInfoLabel = new JLabel("Student: ");
        registrationCountLabel = new JLabel("Registered Subjects: 0");
        
        // Button actions
        registerButton.addActionListener(e -> {
            int selectedRow = availableSubjectsTable.getSelectedRow();
            if (selectedRow >= 0 && controller != null) {
                String subjectCode = (String) tableModel.getValueAt(selectedRow, 0);
                controller.handleRegistration(subjectCode);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a subject to register");
            }
        });
        
        viewDetailsButton.addActionListener(e -> {
            int selectedRow = availableSubjectsTable.getSelectedRow();
            if (selectedRow >= 0 && controller != null) {
                String subjectCode = (String) tableModel.getValueAt(selectedRow, 0);
                controller.showSubjectDetails(subjectCode);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a subject to view details");
            }
        });
        
        refreshButton.addActionListener(e -> {
            if (controller != null) {
                controller.refreshSubjects();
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
        
        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.add(studentInfoLabel);
        infoPanel.add(Box.createHorizontalStrut(30));
        infoPanel.add(registrationCountLabel);
        topPanel.add(infoPanel, BorderLayout.WEST);
        topPanel.add(logoutButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);
        
        // Center - Table
        JScrollPane scrollPane = new JScrollPane(availableSubjectsTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Available Subjects"));
        add(scrollPane, BorderLayout.CENTER);
        
        // Bottom panel - Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(registerButton);
        buttonPanel.add(viewDetailsButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    public void setController(RegistrationController controller) {
        this.controller = controller;
    }
    
    public void updateStudentInfo(String studentName) {
        studentInfoLabel.setText("Student: " + studentName);
    }
    
    public void updateRegistrationCount(int count) {
        registrationCountLabel.setText("Registered Subjects: " + count);
    }
    
    public void updateSubjectTable(List<Subject> subjects) {
        tableModel.setRowCount(0);
        for (Subject subject : subjects) {
            String maxCap = subject.getMaxCapacity() == -1 ? "Unlimited" : String.valueOf(subject.getMaxCapacity());
            String available = subject.canEnroll() ? "Yes" : "No";
            String prereq = subject.getPrerequisiteCode().isEmpty() ? "None" : subject.getPrerequisiteCode();
            
            Object[] row = {
                subject.getSubjectCode(),
                subject.getSubjectName(),
                subject.getCredits(),
                subject.getInstructor(),
                prereq,
                maxCap,
                subject.getCurrentEnrollment(),
                available
            };
            tableModel.addRow(row);
        }
    }
    
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
    
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}