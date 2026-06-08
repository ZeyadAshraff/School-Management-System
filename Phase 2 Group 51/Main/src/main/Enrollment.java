package main;

import main.Student;

class Enrollment {
    private static int counter = 1;
    private int enrollmentID;
    private Student student;
    private Module module;
    private String enrollmentDate;

    public Enrollment(Student student, Module module, String enrollmentDate) {
        this.enrollmentID = counter++;
        this.student = student;
        this.module = module;
        this.enrollmentDate = enrollmentDate;
    }

    // Constructor that doesn't require an enrollment date
    public Enrollment(Student student, Module module) {
        this.enrollmentID = counter++;
        this.student = student;
        this.module = module;
        this.enrollmentDate = new java.util.Date().toString(); // Current date as string
    }

    public Module getModule() { 
        return module; 
    }

    public Student getStudent() { 
        return student; 
    }
}