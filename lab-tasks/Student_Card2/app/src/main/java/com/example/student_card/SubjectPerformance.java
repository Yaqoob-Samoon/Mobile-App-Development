// File: SubjectPerformance.java
package com.example.student_card;

import java.io.Serializable;

// Must implement Serializable to be passed between activities
public class SubjectPerformance implements Serializable {
    String subjectName;
    int totalMarks;
    int obtainedMarks;

    public SubjectPerformance(String subjectName, int totalMarks, int obtainedMarks) {
        this.subjectName = subjectName;
        this.totalMarks = totalMarks;
        this.obtainedMarks = obtainedMarks;
    }

    // Getters
    public String getSubjectName() { return subjectName; }
    public int getTotalMarks() { return totalMarks; }
    public int getObtainedMarks() { return obtainedMarks; }

    public double getPercentage() {
        if (totalMarks == 0) return 0.0;
        return ((double) obtainedMarks / totalMarks) * 100;
    }
}