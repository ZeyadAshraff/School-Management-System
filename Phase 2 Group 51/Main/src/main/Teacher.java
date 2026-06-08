package main;
import java.util.*;

class Teacher extends User {
    private String subject; 
    private List<Module> assignedModules = new ArrayList<>();

    public Teacher(int id, String name, String email, String password, String subject) {
        super(id, name, email, password);
        this.subject = subject;
    }

    public String getName() { 
        return name; 
    }

    public String getSubject() { 
        return subject; 
    }

    public void assignModule(Module module) {
        assignedModules.add(module);
        module.setAssignedTeacher(this);
    }

    public void viewAssignedModules() {
        System.out.println("Modules assigned to " + name + ":");
        for (Module m : assignedModules) { 
            System.out.println("- " + m.getModuleCode() + ": " + m.getModuleName());
        }
    }

    public void viewEnrolledStudents(Module module, List<Enrollment> enrollments) {
        System.out.println("Students enrolled in " + module.getModuleCode() + ":");
        for (Enrollment e : enrollments) {
            if (e.getModule().equals(module)) { 
                System.out.println("- " + e.getStudent().getName());
            }
        }
    }

    public void assignGrade(Module module, Student student, int grade) {
        module.addGrade(student, grade);
        System.out.println("Assigned grade " + grade + " to " + student.getName() + " for " + module.getModuleCode());
    }

    // Getter for assigned modules list
    public List<Module> getAssignedModules() {
        return assignedModules;
    }

    void setSubject(String newSubject) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void setName(String newName) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}