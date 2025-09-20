package Models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class Database {
    private static Database instance;
    private List<Student> students;
    private List<Subject> subjects;
    private List<Registration> registrations;
    
    private Database() {
        students = new ArrayList<>();
        subjects = new ArrayList<>();
        registrations = new ArrayList<>();
        initializeData();
    }
    
    // Singleton design pattern
    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }
    
    private void initializeData() {
        // Initialize Students
        students.add(new Student("69010001", "Mr.", "John", "Smith", 
            LocalDate.of(2008, 3, 15), "Bangkok International School", "john.smith@school.com"));
        students.add(new Student("69010002", "Ms.", "Sarah", "Johnson", 
            LocalDate.of(2008, 7, 22), "ISB International School", "sarah.j@school.com"));
        students.add(new Student("69010003", "Mr.", "Michael", "Brown", 
            LocalDate.of(2009, 1, 8), "NIST International School", "michael.b@school.com"));
        students.add(new Student("69010004", "Ms.", "Emma", "Davis", 
            LocalDate.of(2008, 11, 30), "Bangkok Patana School", "emma.d@school.com"));
        students.add(new Student("69010005", "Mr.", "James", "Wilson", 
            LocalDate.of(2008, 5, 18), "Ruamrudee International School", "james.w@school.com"));
        students.add(new Student("69010006", "Ms.", "Olivia", "Taylor", 
            LocalDate.of(2009, 2, 14), "Harrow International School", "olivia.t@school.com"));
        students.add(new Student("69010007", "Mr.", "William", "Anderson", 
            LocalDate.of(2008, 9, 3), "Shrewsbury International School", "william.a@school.com"));
        students.add(new Student("69010008", "Ms.", "Sophia", "Thomas", 
            LocalDate.of(2008, 12, 25), "St. Andrews International School", "sophia.t@school.com"));
        students.add(new Student("69010009", "Mr.", "Alexander", "Jackson", 
            LocalDate.of(2009, 4, 10), "Wells International School", "alex.j@school.com"));
        students.add(new Student("69010010", "Ms.", "Isabella", "White", 
            LocalDate.of(2008, 6, 7), "KIS International School", "isabella.w@school.com"));
        
        // Initialize Subjects
        subjects.add(new Subject("05501001", "Introduction to Programming", 3, 
            "Dr. Robert Chen", "", 30, 15));
        subjects.add(new Subject("05501002", "Data Structures", 3, 
            "Prof. Lisa Kumar", "05501001", 25, 10));
        subjects.add(new Subject("05501003", "Web Development Basics", 3, 
            "Dr. Mark Thompson", "", -1, 20));
        subjects.add(new Subject("05502001", "Mathematics for Computing", 3, 
            "Prof. Anna Lee", "", 40, 18));
        subjects.add(new Subject("05502002", "Discrete Mathematics", 3, 
            "Dr. David Park", "05502001", 35, 12));
        subjects.add(new Subject("90691001", "English Communication", 2, 
            "Ms. Jennifer Brown", "", -1, 25));
        subjects.add(new Subject("90691002", "Critical Thinking", 2, 
            "Dr. Michael Green", "", 30, 22));
        subjects.add(new Subject("90692001", "Thai Culture and Society", 2, 
            "Prof. Somchai Jaidee", "", -1, 30));
        subjects.add(new Subject("05503001", "Database Fundamentals", 3, 
            "Dr. Susan Miller", "05501001", 28, 15));
        subjects.add(new Subject("05503002", "Object-Oriented Programming", 3, 
            "Prof. James Wilson", "05501002", 25, 8));
        subjects.add(new Subject("05504001", "Algorithms", 3, 
            "Dr. Emily Davis", "05501002", 20, 5));
        subjects.add(new Subject("90693001", "Physics for Engineers", 3, 
            "Prof. Richard Taylor", "", 35, 20));
        
        // Initialize some completed registrations (for prerequisite checking)
        registrations.add(new Registration("69010001", "05501001", 
            LocalDateTime.of(2024, 8, 1, 10, 0), "COMPLETED", "A"));
        registrations.add(new Registration("69010002", "05501001", 
            LocalDateTime.of(2024, 8, 1, 10, 30), "COMPLETED", "B+"));
        registrations.add(new Registration("69010003", "05502001", 
            LocalDateTime.of(2024, 8, 2, 9, 0), "COMPLETED", "B"));
    }
    
    public Student authenticateStudent(String studentId, String email) {
        return students.stream()
            .filter(s -> s.getStudentId().equals(studentId) && s.getEmail().equals(email))
            .findFirst()
            .orElse(null);
    }
    
    public List<Subject> getAvailableSubjectsForStudent(String studentId) {
        Set<String> registeredSubjects = registrations.stream()
            .filter(r -> r.getStudentId().equals(studentId))
            .map(Registration::getSubjectCode)
            .collect(Collectors.toSet());
        
        return subjects.stream()
            .filter(s -> !registeredSubjects.contains(s.getSubjectCode()))
            .filter(s -> checkPrerequisite(studentId, s.getPrerequisiteCode()))
            .collect(Collectors.toList());
    }
    
    private boolean checkPrerequisite(String studentId, String prerequisiteCode) {
        if (prerequisiteCode == null || prerequisiteCode.isEmpty()) {
            return true;
        }
        
        return registrations.stream()
            .anyMatch(r -> r.getStudentId().equals(studentId) && 
                          r.getSubjectCode().equals(prerequisiteCode) &&
                          r.getStatus().equals("COMPLETED") &&
                          !r.getGrade().equals("F"));
    }
    
    public boolean registerSubject(String studentId, String subjectCode) {
        Subject subject = subjects.stream()
            .filter(s -> s.getSubjectCode().equals(subjectCode))
            .findFirst()
            .orElse(null);
            
        if (subject == null || !subject.canEnroll()) {
            return false;
        }
        
        Student student = students.stream()
            .filter(s -> s.getStudentId().equals(studentId))
            .findFirst()
            .orElse(null);
            
        if (student == null || !student.isEligibleToRegister()) {
            return false;
        }
        
        if (!checkPrerequisite(studentId, subject.getPrerequisiteCode())) {
            return false;
        }
        
        registrations.add(new Registration(studentId, subjectCode, 
            LocalDateTime.now(), "REGISTERED", ""));
        subject.incrementEnrollment();
        
        return true;
    }
    
    public List<Registration> getStudentRegistrations(String studentId) {
        return registrations.stream()
            .filter(r -> r.getStudentId().equals(studentId))
            .collect(Collectors.toList());
    }
    
    public Subject getSubjectByCode(String subjectCode) {
        return subjects.stream()
            .filter(s -> s.getSubjectCode().equals(subjectCode))
            .findFirst()
            .orElse(null);
    }
    
    // Getters
    public List<Student> getStudents() { return students; }
    public List<Subject> getSubjects() { return subjects; }
    public List<Registration> getRegistrations() { return registrations; }
}