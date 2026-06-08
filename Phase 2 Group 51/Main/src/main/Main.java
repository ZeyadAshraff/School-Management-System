package main;
import java.util.*;



public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Lists to store different types of users and system entities
        List<Admin> adminList = new ArrayList<>();
        List<Student> studentList = new ArrayList<>();
        List<Teacher> teacherList = new ArrayList<>();
        List<Module> moduleList = new ArrayList<>();
        List<Enrollment> enrollmentList = new ArrayList<>();

        // Sample data initialization
        Admin admin = new Admin(1, "Moaz", "moaz@school.com", "admin123", "CS");
        adminList.add(admin);
        Student student = new Student(2, "Hamada", "hamada@school.com", "student123", "CS");
        studentList.add(student);
        Teacher teacher = new Teacher(3, "Teacher", "teacher@school.com", "teacher123", "Math");
        teacherList.add(teacher);

        // Adding modules
        Module m1 = new Module("cs101", "Java", 3, "Sun 10AM");
        Module m2 = new Module("cs102", "OOP", 2, "Mon 12PM");
        moduleList.add(m1);
        moduleList.add(m2);

        teacher.assignModule(m1); // Assigning a module to a teacher

        boolean systemRunning = true;

        while (systemRunning) {
            System.out.println(" School Management System ");
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            System.out.print("Enter Password: ");
            String password = scanner.nextLine();

            boolean loggedIn = false;

            // **Admin Login and Functionalities**
            for (Admin a : adminList) {
                if (a.login(email, password)) {
                    loggedIn = true;
                    System.out.println("Welcome Admin: " + a.getName());
                    boolean adminActive = true;
                    while (adminActive) {
                          System.out.println("\nAdmin Menu:\n1. Add Module\n2. Remove Module\n3. Update Module\n4. Generate Reports\n5. Create Student\n6. Manage Student\n7. Logout");
   System.out.println(    """
                          
                          Admin Menu:
                          1. Add Module
                          2. Remove Module
                          3. Update Module
                          4. Generate Reports
                          5. Create Student
                          6. Manage Student
                          7. Manage Teachers
                          8. Logout""");                        
   int choice = scanner.nextInt();
   scanner.nextLine();
   switch (choice) {
                            case 1:
                                // Admin adds a new module
                                System.out.print("Module Code: ");
                                String code = scanner.nextLine();
                                System.out.print("Module Name: ");
                                String name = scanner.nextLine();
                                System.out.print("Capacity: ");
                                int cap = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Time Slot: ");
                                String slot = scanner.nextLine();
                                a.addModule(moduleList, new Module(code, name, cap, slot));
                                break;
                            case 2:
                                // Admin removes a module
                                System.out.print("Module Code to Remove: ");
                                a.removeModule(moduleList, scanner.nextLine());
                                break;
                            case 3:
                                // Admin updates a module
                                System.out.print("Module Code to Update: ");
                                String modCode = scanner.nextLine();
                                System.out.print("New Name: ");
                                String newName = scanner.nextLine();
                                System.out.print("New Capacity: ");
                                int newCap = scanner.nextInt();
                                scanner.nextLine();
                                a.updateModule(moduleList, modCode, newName, newCap);
                                break;
                            case 4:
                                // Generates a report for a specific module
                                System.out.print("Module Code for Report: ");
                                a.generateReports(moduleList, scanner.nextLine());
                                break;
                            case 5:
                                // Admin creates a new student account
                                System.out.print("Student Name: ");
                                String sName = scanner.nextLine();
                                System.out.print("Student Email: ");
                                String sEmail = scanner.nextLine();
                                System.out.print("Password: ");
                                String sPass = scanner.nextLine();
                                System.out.print("Major: ");
                                String sMajor = scanner.nextLine();
                                a.createStudentAccount(studentList, studentList.size() + 100, sName, sEmail, sPass, sMajor);
                                break;
                            case 6:
                                // Admin manages student accounts (update details)
                                System.out.print("Student ID to Update: ");
                                int sid = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("New Name: ");
                                String n = scanner.nextLine();
                                System.out.print("New Email: ");
                                String em = scanner.nextLine();
                                System.out.print("New Password: ");
                                String pw = scanner.nextLine();
                                System.out.print("New Major: ");
                                String mj = scanner.nextLine();
                                a.manageStudentAccount(studentList, sid, n, em, pw, mj);
                                break;
                             case 7:  // Manage Teachers
                                 System.out.println(" Teacher Management:\n"
                         + " 1. Create Teacher\n"
                         + " 2. Update Teacher\n"
                         + " 3. Delete Teacher\n"
                         + " 4. View All Teachers\n"
                         + " 5. Back");
        int tChoice = scanner.nextInt();
        scanner.nextLine();
                            case 8:
                                adminActive = false;
                                System.out.println("Logging out Admin...");
                                break;
                        }
                    }
                    break;
                }
            }

            // **Student Login and Functionalities**
            for (Student s : studentList) {
                if (!loggedIn && s.login(email, password)) {
                    loggedIn = true;
                    System.out.println("Welcome Student: " + s.getName());
                    boolean studentActive = true;
                    while (studentActive) {
                       System.out.println("\nStudent Menu:\n1. View Available Modules\n2. Add Enrollment\n3. Cancel Enrollment\n4. Update Enrollment\n5. View Courses\n6. Update Account\n8. Make payment\n9. Logout");
                        int choice = scanner.nextInt();
                        scanner.nextLine();
                        switch (choice) {
                            //case after feedback
                            case 1:
                                s.viewAvailableModules(moduleList);
                                break;
                            case 2:
                                // Student enrolls in a module
                                System.out.print("Module Code to Enroll: ");
                                String code = scanner.nextLine();
                                for (Module m : moduleList) {
                                    if (m.getModuleCode().equalsIgnoreCase(code)) {
                                        s.enrollInModule(m, enrollmentList);
                                        break;
                                    }
                                }
                                break;
                            case 3:
                                // Student cancels enrollment
                                System.out.print("Module Code to Cancel: ");
                                String cancelCode = scanner.nextLine();
                                for (Module m : moduleList) {
                                    if (m.getModuleCode().equalsIgnoreCase(cancelCode)) {
                                        s.cancelEnrollment(m, enrollmentList);
                                        break;
                                    }
                                }
                                break;
                            case 4: // Update Enrollment
                                System.out.print("Current Module Code to Update: ");
                                String oldCode = scanner.nextLine();
                                System.out.print("New Module Code to Enroll: ");
                                String newCode = scanner.nextLine();
                                Module oldModule = null;
                                Module newModule = null;
// Find the modules
                                for (Module m : moduleList) {
                                    if (m.getModuleCode().equalsIgnoreCase(oldCode)) {
                                        oldModule = m;
                                    }
                                    if (m.getModuleCode().equalsIgnoreCase(newCode)) {
                                        newModule = m;
                                    }
                                }
                                if (oldModule == null) {
                                    System.out.println("Current module not found!");
                                } else if (newModule == null) {
                                    System.out.println("New module not found!");
                                } else {
                                    s.updateEnrollment(oldModule, newModule, enrollmentList);
                                }
                                break;
                                //Case 5 after feedback
                            case 5:
                                    s.viewCourses();
                                    break;
                            case 6:
                                studentActive = false;
                                System.out.println("Logging out Student...");
                                break;
                                //Case 7 after feedback
                            case 7:
                                System.out.print("New Name: ");
                                s.setName(scanner.nextLine());
                                System.out.print("New Email: ");
                                s.setEmail(scanner.nextLine());
                                System.out.print("New Password: ");
                                s.setPassword(scanner.nextLine());
                                System.out.print("New Major: ");
                                s.setMajor(scanner.nextLine());
                                System.out.println("Account updated successfully");
                                break;
                            case 8: // Make Payment
                                System.out.print("Enter payment amount: ");
                                double amount = scanner.nextDouble();
                                scanner.nextLine();
                                s.makePayment(amount);
                                break;
                        }
                    }
                    break;
                }
            }

            // **Teacher Login and Functionalities**
            for (Teacher t : teacherList) {
                if (!loggedIn && t.login(email, password)) {
                    loggedIn = true;
                    System.out.println("Welcome Teacher: " + t.getName());
                    boolean teacherActive = true;
                    while (teacherActive) {
                        System.out.println("\nTeacher Menu:\n1. View My Modules\n2. View Students in Module\n3. Assign Grades\n4. Logout");
                        int choice = scanner.nextInt();
                        scanner.nextLine();
                        switch (choice) {
                            //Case 1,2 after feedback
                            case 1:
                                t.viewAssignedModules();
                                break;
                            case 2:
                                System.out.print("Enter Module Code: ");
                                String modCode = scanner.nextLine();
                                for (Module m : moduleList) {
                                    if (m.getModuleCode().equalsIgnoreCase(modCode)) {
                                        t.viewEnrolledStudents(m, enrollmentList);
                                        break;
                                    }
                                }
                                break;
                            case 3:
                                // Teacher assigns grades to a student
                                System.out.print("Enter Module Code: ");
                                String modCode2 = scanner.nextLine();
                                Module selectedModule = null;
                                for (Module m : moduleList) {
                                    if (m.getModuleCode().equalsIgnoreCase(modCode2)) {
                                        selectedModule = m;
                                        break;
                                    }
                                }
                                if (selectedModule != null) {
                                    System.out.print("Enter Student ID to Grade: ");
                                    int sid = scanner.nextInt();
                                    scanner.nextLine();
                                    for (Student s : studentList) {
                                        if (s.getId() == sid) {
                                            System.out.print("Enter Grade: ");
                                            int grade = scanner.nextInt();
                                            scanner.nextLine();
                                            t.assignGrade(selectedModule, s, grade);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 4:
                                teacherActive = false;
                                System.out.println("Logging out Teacher...");
                                break;
                        }
                    }
                    break;
                }
            }

            // **Exit condition**
            if (!loggedIn) {
                System.out.println("Login failed. No matching user.");
            }

            System.out.print("\nDo you want to exit the system? (yes/no): ");
            String exit = scanner.nextLine();
            if (exit.equalsIgnoreCase("yes")) {
                systemRunning = false;
                System.out.println("Goodbye!");
            }
        }

        scanner.close();
    }
}
