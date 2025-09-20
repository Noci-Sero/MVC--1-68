package Controllers;

import Models.Database;
import Models.Student;
import Models.Subject;
import Models.Registration;
import Views.RegistrationView;
import Views.LoginView;
import Views.SubjectDetailView;
import Views.StudentProfileView;
import java.util.List;

public class RegistrationController {
    private RegistrationView registrationView;
    private Database database;
    private Student currentStudent;
    private LoginView loginView;

    // Due to everything is finished in constructor, this variable is unused
    @SuppressWarnings("unused")
    private StudentProfileView profileView;

    public RegistrationController(RegistrationView registrationView, Student currentStudent, LoginView loginView) {
        this.registrationView = registrationView;
        this.currentStudent = currentStudent;
        this.loginView = loginView;
        this.database = Database.getInstance();

        registrationView.setController(this);
        registrationView.updateStudentInfo(currentStudent.getFullName());

        refreshSubjects();
    }

    public void setProfileView(StudentProfileView profileView) {
        this.profileView = profileView;
    }

    public void handleRegistration(String subjectCode) {
        boolean success = database.registerSubject(currentStudent.getStudentId(), subjectCode);

        if (success) {
            // Navigate to Student Profile View after successful registration
            registrationView.dispose();

            StudentProfileView newProfileView = new StudentProfileView();

            // Due to everything is finished in constructor, this variable is unused
            @SuppressWarnings("unused")
            StudentProfileController profileController = new StudentProfileController(
                    newProfileView, currentStudent, loginView, subjectCode);

            newProfileView.setVisible(true);
        } else {
            Subject subject = database.getSubjectByCode(subjectCode);
            if (subject != null && !subject.canEnroll()) {
                registrationView.showError("This subject is full. Cannot register.");
            } else {
                registrationView.showError("Failed to register. Check prerequisites or eligibility.");
            }
        }
    }

    public void showSubjectDetails(String subjectCode) {
        Subject subject = database.getSubjectByCode(subjectCode);
        if (subject != null) {
            SubjectDetailView detailView = new SubjectDetailView();
            SubjectController subjectController = new SubjectController(detailView);
            subjectController.displaySubject(subject);
            detailView.setVisible(true);
        }
    }

    // Refresh subject list after made some change
    public void refreshSubjects() {
        List<Subject> availableSubjects = database.getAvailableSubjectsForStudent(
                currentStudent.getStudentId());
        registrationView.updateSubjectTable(availableSubjects);

        List<Registration> studentRegistrations = database.getStudentRegistrations(
                currentStudent.getStudentId());
        registrationView.updateRegistrationCount(studentRegistrations.size());
    }

    public void handleLogout() {
        registrationView.dispose();
        loginView.setVisible(true);
    }
}