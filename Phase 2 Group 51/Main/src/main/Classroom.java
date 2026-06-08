package main;
import java.util.*;

class Classroom {
    private int classroomID; 
    private String roomNumber;
    private int capacity; 
    private Teacher assignedTeacher;

    public Classroom(int classroomID, String roomNumber, int capacity) {
        this.classroomID = classroomID; 
        this.roomNumber = roomNumber;
        this.capacity = capacity;
    }
    
//New setters & getters from the feedback
    
    
public int getClassroomID() { return classroomID; }
public String getRoomNumber() { return roomNumber; }
public int getCapacity() { return capacity; }
public Teacher getAssignedTeacher() { return assignedTeacher; }
public void setAssignedTeacher(Teacher teacher) { this.assignedTeacher = teacher; }
}