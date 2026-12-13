package com.example.assmad;

import com.google.gson.annotations.SerializedName;

public class Employee {
    @SerializedName("employee_id")
    private int employeeId;

    @SerializedName("Full_Name")
    private String fullName;

    @SerializedName("Manager_Name")
    private String managerName;

    @SerializedName("salary")
    private String salary;

    @SerializedName("email")
    private String email;

    @SerializedName("phone_number")
    private String phoneNumber;

    @SerializedName("department_name")
    private String departmentName;

    @SerializedName("job_title")
    private String jobTitle;

    @SerializedName("street_address")
    private String streetAddress;

    @SerializedName("postal_code")
    private String postalCode;

    @SerializedName("city")
    private String city;

    @SerializedName("state_province")
    private String stateProvince;

    @SerializedName("country_name")
    private String countryName;

    @SerializedName("region_name")
    private String regionName;

    // Getters
    public int getEmployeeId() { return employeeId; }
    public String getFullName() { return fullName; }
    public String getManagerName() { return managerName; }
    public String getSalary() { return salary; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getDepartmentName() { return departmentName; }
    public String getJobTitle() { return jobTitle; }
    public String getStreetAddress() { return streetAddress; }
    public String getPostalCode() { return postalCode; }
    public String getCity() { return city; }
    public String getStateProvince() { return stateProvince; }
    public String getCountryName() { return countryName; }
    public String getRegionName() { return regionName; }
}