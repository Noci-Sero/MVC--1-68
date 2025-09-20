package Controllers;

import Models.Subject;
import Views.SubjectDetailView;

public class SubjectController {
    private SubjectDetailView subjectDetailView;
    
    public SubjectController(SubjectDetailView subjectDetailView) {
        this.subjectDetailView = subjectDetailView;
    }
    
    public void displaySubject(Subject subject) {
        subjectDetailView.displaySubject(subject);
    }
}