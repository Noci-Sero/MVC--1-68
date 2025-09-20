package Utils;

import java.io.*;
import java.nio.file.*;
import java.util.*;

import Models.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CSVManager {
    private static final String DATA_DIR = "data/";
    private static final String STUDENTS_FILE = DATA_DIR + "students.csv";
    private static final String SUBJECTS_FILE = DATA_DIR + "subjects.csv";
    private static final String REGISTRATIONS_FILE = DATA_DIR + "registrations.csv";
    
    static {
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Save Students to CSV
    public static void saveStudents(List<Student> students) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(STUDENTS_FILE))) {
            writer.println("StudentID,Title,FirstName,LastName,BirthDate,CurrentSchool,Email");
            for (Student student : students) {
                writer.println(student.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Load Students from CSV
    public static List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(STUDENTS_FILE))) {
            String line;
            reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    students.add(new Student(
                        parts[0], parts[1], parts[2], parts[3],
                        LocalDate.parse(parts[4]), parts[5], parts[6]
                    ));
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet
        }
        return students;
    }
    
    // Save Subjects to CSV
    public static void saveSubjects(List<Subject> subjects) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SUBJECTS_FILE))) {
            writer.println("SubjectCode,SubjectName,Credits,Instructor,PrerequisiteCode,MaxCapacity,CurrentEnrollment");
            for (Subject subject : subjects) {
                writer.println(subject.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Load Subjects from CSV
    public static List<Subject> loadSubjects() {
        List<Subject> subjects = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(SUBJECTS_FILE))) {
            String line;
            reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    subjects.add(new Subject(
                        parts[0], parts[1], Integer.parseInt(parts[2]),
                        parts[3], parts[4], Integer.parseInt(parts[5]),
                        Integer.parseInt(parts[6])
                    ));
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet
        }
        return subjects;
    }
    
    // Save Registrations to CSV
    public static void saveRegistrations(List<Registration> registrations) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(REGISTRATIONS_FILE))) {
            writer.println("StudentID,SubjectCode,RegistrationTime,Status,Grade");
            for (Registration reg : registrations) {
                System.out.println(reg);
                writer.println(reg.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Load Registrations from CSV
    public static List<Registration> loadRegistrations() {
        List<Registration> registrations = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(REGISTRATIONS_FILE))) {
            String line;
            reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    String grade = parts.length > 4 ? parts[4] : "";
                    registrations.add(new Registration(
                        parts[0], parts[1], LocalDateTime.parse(parts[2]),
                        parts[3], grade
                    ));
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet
        }
        return registrations;
    }
    
    // Export all data
    public static void exportAllData() {
        Database db = Database.getInstance();
        saveStudents(db.getStudents());
        saveSubjects(db.getSubjects());
        saveRegistrations(db.getRegistrations());
    }
}