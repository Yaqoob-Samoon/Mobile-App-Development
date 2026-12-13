package com.example.asss3; // <--- FIXED PACKAGE NAME

import com.google.gson.annotations.SerializedName;

public class Employee {
    @SerializedName("employee_id") private int employeeId;
    @SerializedName("Full_Name") private String fullName;
    @SerializedName("job_title") private String jobTitle;
    @SerializedName("department_name") private String departmentName;
    @SerializedName("email") private String email;
    @SerializedName("phone_number") private String phoneNumber;
    @SerializedName("salary") private String salary;

    public int getEmployeeId() { return employeeId; }
    public String getFullName() { return fullName; }
    public String getJobTitle() { return jobTitle; }
    public String getDepartmentName() { return departmentName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getSalary() { return salary; }
}