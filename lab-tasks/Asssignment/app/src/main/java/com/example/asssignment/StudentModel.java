package com.example.asssignment;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// Use Serializable for easy passing via Intent
public class StudentModel implements Serializable {

    // Best practice to include a serialVersionUID
    private static final long serialVersionUID = 1L;

    private String name;
    private String department;
    private String imageUriString;
    private List<Subject> subjects = new ArrayList<>();
    private int totalObtained;
    private double percentage;

    // Inner class for Subject
    // Must also be Serializable to be passed within StudentModel
    public static class Subject implements Serializable {
        private static final long serialVersionUID = 1L;
        String name;
        int obtainedMarks;
        final int totalMarks = 100; // Fixed

        public Subject(String name, int obtainedMarks) {
            this.name = (name == null || name.isEmpty()) ? "N/A" : name;
            this.obtainedMarks = obtainedMarks;
        }

        public String getName() { return name; }
        public int getObtainedMarks() { return obtainedMarks; }
        public int getTotalMarks() { return totalMarks; }
        public double getPercentage() { return (double) obtainedMarks; } // Since total is 100
    }

    // Constructor
    public StudentModel(String name, String department, String imageUriString) {
        this.name = name;
        this.department = department;
        this.imageUriString = imageUriString;
    }

    public void addSubject(Subject subject) {
        if (subjects.size() < 6) {
            subjects.add(subject);
        }
    }

    // Call this after adding all subjects
    public void calculateResults() {
        int total = 0;
        for (Subject s : subjects) {
            total += s.getObtainedMarks();
        }
        this.totalObtained = total;

        int totalPossibleMarks = subjects.size() * 100;
        if (totalPossibleMarks > 0) {
            this.percentage = ((double) totalObtained / totalPossibleMarks) * 100.0;
        } else {
            this.percentage = 0.0;
        }
    }

    // --- Getters ---
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getImageUriString() { return imageUriString; }
    public List<Subject> getSubjects() { return subjects; }
    public int getTotalObtained() { return totalObtained; }
    public double getPercentage() { return percentage; }
}