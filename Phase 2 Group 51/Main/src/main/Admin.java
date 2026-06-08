package main;
import java.util.*;

class Admin extends User {
    private String department;

    public Admin(int id, String name, String email, String password, String department) {
        super(id, name, email, password);
        this.department = department;
    }

    // Method to add a new module to the list
    public void addModule(List<Module> modules, Module newModule) {
        modules.add(newModule);
        System.out.println("Module added: " + newModule.getModuleCode());
    }

    // Method to remove a module from the list by its module code
    public void removeModule(List<Module> modules, String moduleCode) {  
        Iterator<Module> iterator = modules.iterator();
        while (iterator.hasNext()) {
            Module m = iterator.next();
            if (m.getModuleCode().equals(moduleCode)) {
                iterator.remove();
                System.out.println("Module " + moduleCode + " removed.");
                return;
            }
        }
        System.out.println("Module " + moduleCode + " not found.");
    }
    
    // Method to update an existing module's name and capacity
    public void updateModule(List<Module> modules, String moduleCode, String newName, int newCapacity) {
        for (Module m : modules) {
            if (m.getModuleCode().equals(moduleCode)) {
                m.setModuleName(newName);
                m.setMaxCapacity(newCapacity);
                System.out.println("Module " + moduleCode + " updated.");
                return;
            }
        }
        System.out.println("Module " + moduleCode + " not found.");
    }
    
    // Method to generate a report for a specific module
    public void generateReports(List<Module> modules, String moduleCode) {
        for (Module m : modules) {
            if (m.getModuleCode().equalsIgnoreCase(moduleCode)) {
                System.out.println("=== Report for Module: " + m.getModuleCode() + " ===");
                System.out.println("Total Enrolled: " + m.getEnrolledStudents() + "/" + m.getMaxCapacity());
                if (m.getEnrolledStudents() >= m.getMaxCapacity()) {
                    System.out.println("Status: Module has reached full capacity.");
                } else {
                    System.out.println("Status: Module has available seats.");
                }
                return;
            }
        }
        System.out.println("Module " + moduleCode + " not found.");
    }
    
    // Method to create a new student account
    public void createStudentAccount(List<Student> studentList, int id, String name, String email, String password, String major) {
        Student newStudent = new Student(id, name, email, password, major);
        studentList.add(newStudent);
        System.out.println("Admin created account for student: " + name);
    }
    
    // Method to update an existing student's information
    public void manageStudentAccount(List<Student> studentList, int studentID, String newName, String newEmail, String newPassword, String newMajor) {     
        for (Student s : studentList) {
            if (s.getId() == studentID) {
                s.setName(newName);
                s.setEmail(newEmail);
                s.setPassword(newPassword);
                s.setMajor(newMajor);
                System.out.println("Student account updated for ID: " + studentID);
                return;
            }
        }
        System.out.println("Student with ID " + studentID + " not found.");
    }
    // Create a new teacher account
    public void createTeacherAccount(List<Teacher> teacherList,
                                     int id, String name,
                                     String email, String password,
                                     String subject) {
        Teacher t = new Teacher(id, name, email, password, subject);
        teacherList.add(t);
        System.out.println("Admin created teacher: " + name);
    }

    // Update an existing teacher's info
    public void manageTeacherAccount(List<Teacher> teacherList,
                                     int teacherID,
                                     String newName,
                                     String newEmail,
                                     String newPassword,
                                     String newSubject) {
        for (Teacher t : teacherList) {
            if (t.getId() == teacherID) {
                t.setName(newName);
                t.setEmail(newEmail);
                t.setPassword(newPassword);
                // you’ll need to add a setter for subject in Teacher.java
                t.setSubject(newSubject);
                System.out.println("Teacher account updated for ID: " + teacherID);
                return;
            }
        }
        System.out.println("Teacher with ID " + teacherID + " not found.");
    }

    // Remove a teacher by ID
    public void removeTeacher(List<Teacher> teacherList, int teacherID) {
        Iterator<Teacher> it = teacherList.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == teacherID) {
                it.remove();
                System.out.println("Teacher " + teacherID + " removed.");
                return;
            }
        }
        System.out.println("Teacher with ID " + teacherID + " not found.");
    }
}