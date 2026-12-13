package com.example.assignment;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public class Student implements Parcelable {
    private String name;
    private String department;
    private String imageUri; // Store Uri as a String
    private ArrayList<Subject> subjects;

    public Student(String name, String department, String imageUri, ArrayList<Subject> subjects) {
        this.name = name;
        this.department = department;
        this.imageUri = imageUri;
        this.subjects = subjects;
    }

    // Getters
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getImageUri() { return imageUri; }
    public ArrayList<Subject> getSubjects() { return subjects; }

    // Calculated Getters
    public int getTotalObtainedMarks() {
        int total = 0;
        for (Subject s : subjects) {
            total += s.getObtainedMarks();
        }
        return total;
    }

    public int getTotalMarks() {
        int total = 0;
        for (Subject s : subjects) {
            total += s.getTotalMarks();
        }
        return total;
    }

    public double getPercentage() {
        if (getTotalMarks() == 0) {
            return 0.0;
        }
        return ((double) getTotalObtainedMarks() / getTotalMarks()) * 100.0;
    }


    // --- Parcelable Implementation ---
    protected Student(Parcel in) {
        name = in.readString();
        department = in.readString();
        imageUri = in.readString();
        subjects = in.createTypedArrayList(Subject.CREATOR);
    }

    public static final Creator<Student> CREATOR = new Creator<Student>() {
        @Override
        public Student createFromParcel(Parcel in) {
            return new Student(in);
        }

        @Override
        public Student[] newArray(int size) {
            return new Student[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(department);
        dest.writeString(imageUri);
        dest.writeTypedList(subjects);
    }
}