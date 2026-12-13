package com.example.assmad;

import com.google.gson.annotations.SerializedName;

public class EmployeeRequest {
    @SerializedName("first_name")
    private String firstName;

    @SerializedName("last_name")
    private String lastName;

    @SerializedName("email")
    private String email;

    @SerializedName("phone_number")
    private String phoneNumber;

    @SerializedName("job_id")
    private String jobId;       // e.g. "IT_PROG"

    @SerializedName("salary")
    private double salary;

    @SerializedName("department_id")
    private int departmentId;   // e.g. 60

    public EmployeeRequest(String firstName, String lastName, String email, String phoneNumber, String jobId, double salary, int departmentId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.jobId = jobId;
        this.salary = salary;
        this.departmentId = departmentId;
    }
}