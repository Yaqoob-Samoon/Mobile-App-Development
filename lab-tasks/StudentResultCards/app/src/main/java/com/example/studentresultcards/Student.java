package com.example.studentresultcards; // Replace with your actual package name

import android.net.Uri;

public class Student {
    private String name;
    private String department;
    private Uri pictureUri; // To store the path/URI of the selected image
    private String[] subjects; // Array of subject names
    private String[] totals;   // Array of total marks
    private String[] obtains;  // Array of obtained marks
    private String[] percentages; // Array of percentages

    // Constructor
    public Student(String name, String department, Uri pictureUri, String[] subjects, String[] totals, String[] obtains, String[] percentages) {
        this.name = name;
        this.department = department;
        this.pictureUri = pictureUri;
        this.subjects = subjects;
        this.totals = totals;
        this.obtains = obtains;
        this.percentages = percentages;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public Uri getPictureUri() {
        return pictureUri;
    }

    public String[] getSubjects() {
        return subjects;
    }

    public String[] getTotals() {
        return totals;
    }

    public String[] getObtains() {
        return obtains;
    }

    public String[] getPercentages() {
        return percentages;
    }
}