package main;
import java.util.*;

class Student extends User {
    private String major;
    private List<Enrollment> enrollments = new ArrayList<>();

    public Student(int id, String name, String email, String password, String major) {
        super(id, name, email, password);
        this.major = major;
    }

    // Method for enrolling the student in a module
    // Add better capacity check
public void enrollInModule(Module module, List<Enrollment> enrollmentList) {
    if (module == null) {
        System.out.println("Module does not exist");
        return;
    }
    
    if (!module.hasSpace()) {
        System.out.println("Module is full.");
        return;
    }
    
    // Check if already enrolled
    for (Enrollment e : enrollments) {
        if (e.getModule().equals(module)) {
            System.out.println("Already enrolled in this module");
            return;
        }
    }
    
    Enrollment e = new Enrollment(this, module, new Date().toString());
    enrollments.add(e);
    enrollmentList.add(e);
    module.enrollStudent();
    System.out.println("Successfully enrolled in " + module.getModuleCode());
}

    // Method for canceling the student's enrollment in a module
    public void cancelEnrollment(Module module, List<Enrollment> enrollmentList) {
        enrollments.removeIf(e -> e.getModule().equals(module));
        enrollmentList.removeIf(e -> e.getModule().equals(module));
        module.decreaseEnrollment();
        System.out.println(name + " has canceled enrollment in " + module.getModuleCode());
    }

    // Method for updating the student's enrollment
    public void updateEnrollment(Module oldModule, Module newModule, List<Enrollment> enrollmentList) {
        cancelEnrollment(oldModule, enrollmentList);
        enrollInModule(newModule, enrollmentList);
    }

    // Method to display the student's enrolled courses
    public void viewCourses() {
        if (enrollments.isEmpty()) {
            System.out.println(name + " is not enrolled in any modules.");
            return;
        }
        System.out.println("\n" + name + " is enrolled in:");
        for (Enrollment e : enrollments) {
            Module m = e.getModule();
            System.out.println(" - " + m.getModuleCode() + " | " + m.getModuleName() +
                    " | Enrolled: " + m.getEnrolledStudents() + "/" + m.getMaxCapacity());
        }
    }

    // Method to display all available modules with their status
    public void viewAvailableModules(List<Module> modules) {
        System.out.println("\nAvailable Modules:");
        for (Module m : modules) {
            String status = m.hasSpace() ? "Available" : "Full";
            System.out.println("- " + m.getModuleCode() + " | " + m.getModuleName()
                    + " | Enrolled: " + m.getEnrolledStudents() + "/" + m.getMaxCapacity()
                    + " | Status: " + status);
        }
    }

    // Method to process a payment for the student
    public void makePayment(double amount) {
        Payment p = new Payment(this.id, amount, new Date().toString());
        p.processPayment();
    }

    // Setter methods
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setMajor(String major) { this.major = major; }
}