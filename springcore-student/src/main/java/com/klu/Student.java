package com.klu;

public class Student {

    private int id;
    private String name;
    private int year;
    private Course course;
    private String email;
    private String phoneNumber;

    // Constructor Injection
    public Student(int id, String name, int year) {
        this.id = id;
        this.name = name;
        this.year = year;
    }

    // Setter Injection
    public void setCourse(Course course) {
        this.course = course;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Year: " + year);
        System.out.println("Course: " + course);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phoneNumber);
    }
}
