package main;
import java.util.*;
import main.Student;

class Module {
    private String moduleCode;
    private String moduleName;
    private int maxCapacity;
    private int enrolledStudents = 0;
    private String schedule; // Rename from timeSlot for consistency with GUI
    private Teacher assignedTeacher;
    private Map<Student, Integer> grades = new HashMap<>();
    private int credits; // Add this field

    public Module(String moduleCode, String moduleName, int maxCapacity, String timeSlot) {
        this.moduleCode = moduleCode;
        this.moduleName = moduleName;
        this.maxCapacity = maxCapacity;
        this.schedule = timeSlot; // Store as schedule for consistency
        this.credits = 3; // Default value, or you can add parameter to constructor
    }

    public boolean hasSpace() {
        return enrolledStudents < maxCapacity;
    }

    public void enrollStudent() {
        if (hasSpace()) enrolledStudents++;
    }

    public void decreaseEnrollment() {
        if (enrolledStudents > 0) enrolledStudents--;
    }

    // Getters and setters
    public String getModuleCode() { return moduleCode; }
    public String getModuleName() { return moduleName; }
    public int getMaxCapacity() { return maxCapacity; }
    public int getEnrolledStudents() { return enrolledStudents; }
    public String getSchedule() { return schedule; }
    public Teacher getAssignedTeacher() { return assignedTeacher; }
    public int getCredits() { return credits; }

    public void setModuleName(String name) { this.moduleName = name; }
    public void setMaxCapacity(int capacity) { this.maxCapacity = capacity; }
    public void setAssignedTeacher(Teacher teacher) { this.assignedTeacher = teacher; }

    public void addGrade(Student student, int grade) {
        grades.put(student, grade);
    }

    public void viewGrades() {
        for (Map.Entry<Student, Integer> entry : grades.entrySet()) {
            System.out.println(entry.getKey().getName() + ": " + entry.getValue());
        }
    }

    public int getGrade(Student student) {
        // Return the grade if it exists, otherwise return -1
        return grades.getOrDefault(student, -1);
    }
}