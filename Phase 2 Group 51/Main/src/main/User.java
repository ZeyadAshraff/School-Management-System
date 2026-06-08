package main;
import java.util.*;


// Abstract class representing a generic user in the system
abstract class User {
    protected int id;
    protected String name;
    protected String email;
    protected String password;
    
    // Constructor to initialize a User object
    public User(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }
    
    // Method to authenticate user login
    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    // Method to handle user logout
    public void logout() {
        System.out.println(name + " has logged out.");
    }
   
    // Getter method to retrieve the user's ID and name
    public int getId() { return id; }
    public String getName() { return name; }
    
    
//New setters & getters from the feedback
public String getEmail() { return email; }
public String getPassword() { return password; }
public void setEmail(String email) { this.email = email; }
public void setPassword(String password) { this.password = password; }
}