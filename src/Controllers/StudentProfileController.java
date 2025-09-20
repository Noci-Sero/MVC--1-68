package Controllers;

import Models.Database;
import Models.Student;
import Models.Subject;
import Models.Registration;
import Views.StudentProfileView;
import Views.RegistrationView;
import Views.LoginView;
import java.util.List;

public class StudentProfileController {
    private StudentProfileView profileView;
    private Database database;
    private Student currentStudent;
    private LoginView loginView;

    // Declare for further global use even though inside constructor are using local parameter
    @SuppressWarnings("unused")
    private String lastRegisteredSubject;

    public StudentProfileController(StudentProfileView profileView, Student currentStudent,
            LoginView loginView, String lastRegisteredSubject) {
        this.profileView = profileView;
        this.currentStudent = currentStudent;
        this.loginView = loginView;
        this.lastRegisteredSubject = lastRegisteredSubject;
        this.database = Database.getInstance();

        profileView.setController(this);
        updateProfileData();

        // Show success message if coming from a successful registration
        if (lastRegisteredSubject != null && !lastRegisteredSubject.isEmpty()) {
            Subject subject = database.getSubjectByCode(lastRegisteredSubject);
            if (subject != null) {
                profileView.showSuccessMessage(subject.getSubjectName());
            }
        }
    }

    private void updateProfileData() {
        // Update student information
        profileView.updateStudentInfo(
                currentStudent.getFullName(),
                currentStudent.getStudentId(),
                currentStudent.getEmail(),
                currentStudent.getCurrentSchool(),
                currentStudent.getAge());

        // Update registration table
        refreshProfile();
    }

    public void refreshProfile() {
        List<Registration> registrations = database.getStudentRegistrations(
                currentStudent.getStudentId());
        List<Subject> allSubjects = database.getSubjects();

        profileView.updateRegistrationTable(registrations, allSubjects);
    }

    public void showRegistrationView() {
        profileView.setVisible(false);

        RegistrationView registrationView = new RegistrationView();
        RegistrationController registrationController = new RegistrationController(
                registrationView, currentStudent, loginView);
        registrationController.setProfileView(profileView);
        registrationView.setVisible(true);
    }

    public void handleLogout() {
        profileView.dispose();
        loginView.clearFields();
        loginView.setVisible(true);
    }
}