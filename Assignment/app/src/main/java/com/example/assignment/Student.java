package com.example.assignment;


public class Student {
    private String Name, Department;
    private int Subject1_Obtain, Subject2_Obtain, Subject3_Obtain;

    private static final int TOTAL_MARKS = 100;

    public Student(String name, String department, int s1_obtain, int s2_obtain, int s3_obtain) {
        Name = name;
        Department = department;
        Subject1_Obtain = s1_obtain;
        Subject2_Obtain = s2_obtain;
        Subject3_Obtain = s3_obtain;
    }

    public String getName() { return Name; }
    public String getDepartment() { return Department; }

    public int getSubject1_Obtain() { return Subject1_Obtain; }
    public int getSubject2_Obtain() { return Subject2_Obtain; }
    public int getSubject3_Obtain() { return Subject3_Obtain; }

    public String getPercentage(int obtainedMarks) {
        double percentage = ((double)obtainedMarks / TOTAL_MARKS) * 100;
        return String.format("%.2f%%", percentage);
    }
}