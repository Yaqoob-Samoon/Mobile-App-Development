package com.example.asssignment;



import java.io.Serializable;

public class Subject implements Serializable {
    private String subjectName;
    private final int totalMarks = 100; // Default total marks
    private int obtainedMarks;

    // Constructor
    public Subject(String subjectName, int obtainedMarks) {
        this.subjectName = subjectName;
        this.obtainedMarks = obtainedMarks;
    }

    // Getters
    public String getSubjectName() { return subjectName; }
    public int getTotalMarks() { return totalMarks; }
    public int getObtainedMarks() { return obtainedMarks; }

    // Setter for Obtained Marks (important for the form)
    public void setObtainedMarks(int obtainedMarks) {
        this.obtainedMarks = obtainedMarks;
    }
}
