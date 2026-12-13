// File: Student.java
package com.example.student_card;

import java.util.List;

public class Student {
    private String name;
    private String department;
    private String photoUriString;
    // This is the main change
    private List<SubjectPerformance> performances;

    public Student(String name, String department, String photoUriString, List<SubjectPerformance> performances) {
        this.name = name;
        this.department = department;
        this.photoUriString = photoUriString;
        this.performances = performances;
    }

    // Getters
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getPhotoUriString() { return photoUriString; }
    public List<SubjectPerformance> getPerformances() { return performances; }

    // Helper methods for overall calculation
    public int getOverallTotalMarks() {
        int total = 0;
        for (SubjectPerformance p : performances) {
            total += p.getTotalMarks();
        }
        return total;
    }

    public int getOverallObtainedMarks() {
        int total = 0;
        for (SubjectPerformance p : performances) {
            total += p.getObtainedMarks();
        }
        return total;
    }

    public double getOverallPercentage() {
        int total = getOverallTotalMarks();
        if (total == 0) return 0.0;
        return ((double) getOverallObtainedMarks() / total) * 100;
    }

    public String getPerformanceStatus() {
        double overallPercentage = getOverallPercentage();
        if (overallPercentage >= 80) return "Excellent";
        if (overallPercentage >= 60) return "Good";
        if (overallPercentage >= 40) return "Average";
        return "Poor";
    }
}