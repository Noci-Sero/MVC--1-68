package Models;

import java.time.LocalDate;
import java.time.Period;

public class Student {
    private String studentId;
    private String title;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String currentSchool;
    private String email;
    
    public Student(String studentId, String title, String firstName, String lastName, 
                   LocalDate birthDate, String currentSchool, String email) {
        this.studentId = studentId;
        this.title = title;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.currentSchool = currentSchool;
        this.email = email;
    }
    
    public int getAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
    
    public boolean isEligibleToRegister() {
        return getAge() >= 15;
    }
    
    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public String getCurrentSchool() { return currentSchool; }
    public void setCurrentSchool(String currentSchool) { this.currentSchool = currentSchool; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFullName() {
        return title + " " + firstName + " " + lastName;
    }
    
    @Override
    public String toString() {
        return studentId + "," + title + "," + firstName + "," + lastName + "," + 
               birthDate + "," + currentSchool + "," + email;
    }
}