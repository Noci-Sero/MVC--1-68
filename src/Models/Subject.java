package Models;

public class Subject {
    private String subjectCode;
    private String subjectName;
    private int credits;
    private String instructor;
    private String prerequisiteCode;
    private int maxCapacity; // -1 for unlimited
    private int currentEnrollment;
    
    public Subject(String subjectCode, String subjectName, int credits, String instructor,
                   String prerequisiteCode, int maxCapacity, int currentEnrollment) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits;
        this.instructor = instructor;
        this.prerequisiteCode = prerequisiteCode;
        this.maxCapacity = maxCapacity;
        this.currentEnrollment = currentEnrollment;
    }
    
    public boolean canEnroll() {
        if (maxCapacity == -1) return true;
        return currentEnrollment < maxCapacity;
    }
    
    public void incrementEnrollment() {
        if (canEnroll()) {
            currentEnrollment++;
        }
    }
    
    // Getters and Setters
    public String getSubjectCode() { return subjectCode; }
    public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }
    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public String getPrerequisiteCode() { return prerequisiteCode; }
    public void setPrerequisiteCode(String prerequisiteCode) { this.prerequisiteCode = prerequisiteCode; }
    public int getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }
    public int getCurrentEnrollment() { return currentEnrollment; }
    public void setCurrentEnrollment(int currentEnrollment) { this.currentEnrollment = currentEnrollment; }
    
    @Override
    public String toString() {
        return subjectCode + "," + subjectName + "," + credits + "," + instructor + "," +
               prerequisiteCode + "," + maxCapacity + "," + currentEnrollment;
    }
}