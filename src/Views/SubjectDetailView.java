package Views;

import javax.swing.*;

import Models.Subject;

import java.awt.*;

public class SubjectDetailView extends JFrame {
    private JLabel codeLabel;
    private JLabel nameLabel;
    private JLabel creditsLabel;
    private JLabel instructorLabel;
    private JLabel prerequisiteLabel;
    private JLabel capacityLabel;
    private JLabel enrollmentLabel;
    private JProgressBar enrollmentBar;
    private JButton closeButton;
    
    public SubjectDetailView() {
        setTitle("Subject Details");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        initComponents();
        layoutComponents();
    }
    
    private void initComponents() {
        codeLabel = new JLabel();
        nameLabel = new JLabel();
        creditsLabel = new JLabel();
        instructorLabel = new JLabel();
        prerequisiteLabel = new JLabel();
        capacityLabel = new JLabel();
        enrollmentLabel = new JLabel();
        enrollmentBar = new JProgressBar();
        enrollmentBar.setStringPainted(true);
        
        closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Title
        JLabel titleLabel = new JLabel("Subject Information");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Subject details
        gbc.gridy = 1;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Subject Code:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(codeLabel, gbc);
        
        gbc.gridy = 2;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Subject Name:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(nameLabel, gbc);
        
        gbc.gridy = 3;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Credits:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(creditsLabel, gbc);
        
        gbc.gridy = 4;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Instructor:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(instructorLabel, gbc);
        
        gbc.gridy = 5;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Prerequisite:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(prerequisiteLabel, gbc);
        
        gbc.gridy = 6;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Max Capacity:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(capacityLabel, gbc);
        
        gbc.gridy = 7;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Current Enrollment:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(enrollmentLabel, gbc);
        
        gbc.gridy = 8;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(enrollmentBar, gbc);
        
        add(mainPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    public void displaySubject(Subject subject) {
        codeLabel.setText(subject.getSubjectCode());
        nameLabel.setText(subject.getSubjectName());
        creditsLabel.setText(String.valueOf(subject.getCredits()));
        instructorLabel.setText(subject.getInstructor());
        
        String prereq = subject.getPrerequisiteCode().isEmpty() ? "None" : subject.getPrerequisiteCode();
        prerequisiteLabel.setText(prereq);
        
        String capacity = subject.getMaxCapacity() == -1 ? "Unlimited" : String.valueOf(subject.getMaxCapacity());
        capacityLabel.setText(capacity);
        
        enrollmentLabel.setText(String.valueOf(subject.getCurrentEnrollment()));
        
        // Colored subject capacity bar
        if (subject.getMaxCapacity() != -1) {
            enrollmentBar.setMaximum(subject.getMaxCapacity());
            enrollmentBar.setValue(subject.getCurrentEnrollment());
            int percentage = (int)((subject.getCurrentEnrollment() * 100.0) / subject.getMaxCapacity());
            enrollmentBar.setString(percentage + "%");
            
            if (percentage >= 100) {
                enrollmentBar.setForeground(Color.RED);
            } else if (percentage >= 80) {
                enrollmentBar.setForeground(Color.ORANGE);
            } else {
                enrollmentBar.setForeground(Color.GREEN);
            }
        } else {
            enrollmentBar.setMaximum(100);
            enrollmentBar.setValue(100);
            enrollmentBar.setString("No Limit");
            enrollmentBar.setForeground(Color.BLUE);
        }
    }
}