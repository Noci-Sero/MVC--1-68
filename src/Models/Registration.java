package Models;

import java.time.LocalDateTime;

public class Registration {
    private String studentId;
    private String subjectCode;
    private LocalDateTime registrationTime;
    private String status; // REGISTERED, COMPLETED
    private String grade; // For completed subjects
    
    public Registration(String studentId, String subjectCode, LocalDateTime registrationTime, 
                       String status, String grade) {
        this.studentId = studentId;
        this.subjectCode = subjectCode;
        this.registrationTime = registrationTime;
        this.status = status;
        this.grade = grade;
    }
    
    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getSubjectCode() { return subjectCode; }
    public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }
    public LocalDateTime getRegistrationTime() { return registrationTime; }
    public void setRegistrationTime(LocalDateTime registrationTime) { this.registrationTime = registrationTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    
    @Override
    public String toString() {
        return studentId + "," + subjectCode + "," + registrationTime + "," + status + "," + grade;
    }
}