package com.example.practice;

public class Student {
    private String Name,Subject,Address,Email;

    public Student(String name, String subject, String address, String email) {
        Name = name;
        Subject = subject;
        Address = address;
        Email = email;
    }

    public String getName() {
        return Name;
    }

    public String getSubject() {
        return Subject;
    }

    public String getAddress() {
        return Address;
    }

    public String getEmail() {
        return Email;
    }
}