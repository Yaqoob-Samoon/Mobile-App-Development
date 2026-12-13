package com.example.class_form;


public class Student {
    private String Name,City,Gender;

    public Student(String name, String city, String gender) {
        Name = name;
        City = city;
        Gender = gender;
    }


    public String getName() {
        return Name;
    }

    public String getCity() {
        return City;
    }

    public String getGender() {
        return Gender;
    }
}
