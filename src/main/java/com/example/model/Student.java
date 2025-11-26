// src/main/java/com/example/model/Student.java
package com.example.model;

import java.io.Serializable;
import java.util.List;

public class Student implements Serializable {
    private String id;
    private String name;
    private String email;
    private String phone;
    private List<String> courses;

    public Student() {}

    public Student(String id, String name, String email, String phone, List<String> courses) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.courses = courses;
    }

    // getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public List<String> getCourses() { return courses; }
    public void setCourses(List<String> courses) { this.courses = courses; }
}
