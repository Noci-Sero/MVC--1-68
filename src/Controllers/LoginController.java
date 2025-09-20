package Controllers;

import Models.Database;
import Models.Student;
import Views.LoginView;
import Views.StudentProfileView;

public class LoginController {
    private LoginView loginView;
    private Database database;
    private Student currentStudent;
    
    public LoginController(LoginView loginView) {
        this.loginView = loginView;
        this.database = Database.getInstance();
        loginView.setController(this);
    }
    
    public void handleLogin(String studentId, String email) {
        studentId = studentId.trim();
        email = email.trim();
        if (studentId.isEmpty() || email.isEmpty()) {
            loginView.showError("Please enter both Student ID and Email");
            return;
        }
        
        Student student = database.authenticateStudent(studentId, email);
        
        if (student != null) {
            if (!student.isEligibleToRegister()) {
                loginView.showError("You must be at least 15 years old to register");
                return;
            }
            
            currentStudent = student;
            loginView.setVisible(false);
            
            // Show Student Profile View after login
            StudentProfileView profileView = new StudentProfileView();

            // Due to everything is finished in constructor, this variable is unused
            @SuppressWarnings("unused")
            StudentProfileController profileController = new StudentProfileController(
                profileView, currentStudent, loginView, null);
            
            profileView.setVisible(true);
            
            loginView.clearFields();
        } else {
            loginView.showError("Invalid Student ID or Email");
        }
    }
    
    public void showLogin() {
        loginView.setVisible(true);
    }
}