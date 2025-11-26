// src/main/java/com/example/store/StudentStore.java
package com.example.store;

import com.example.model.Student;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class StudentStore {
    private static final Map<String, Student> STORE = new ConcurrentHashMap<>();

    // Initialize sample data
    public static void initSampleData() {
        if (!STORE.isEmpty()) return; // avoid re-init
        Student s1 = new Student(
            "stu1",
            "Aisha Kumar",
            "aisha.kumar@example.com",
            "9876543210",
            Arrays.asList("Mathematics", "Data Structures", "Operating Systems")
        );

        Student s2 = new Student(
            "stu2",
            "Rohan Verma",
            "rohan.verma@example.com",
            "9123456780",
            Arrays.asList("Computer Networks", "Database Systems", "Machine Learning")
        );

        STORE.put(s1.getId(), s1);
        STORE.put(s2.getId(), s2);
    }

    public static Student getStudentById(String id) {
        if (id == null) return null;
        return STORE.get(id);
    }

    public static boolean updateContact(String id, String email, String phone) {
        Student s = STORE.get(id);
        if (s == null) return false;
        s.setEmail(email);
        s.setPhone(phone);
        return true;
    }

    // For debug / test
    public static Collection<Student> getAllStudents() {
        return STORE.values();
    }
}
