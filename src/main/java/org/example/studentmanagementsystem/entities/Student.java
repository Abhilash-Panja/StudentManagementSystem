package org.example.studentmanagementsystem.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "student_Table")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int studentId;
    private String name;
    private String email;
    private String collegeName;

    public Student() {
    }

    public Student(String name, String email, String collegeName) {
        this.name = name;
        this.email = email;
        this.collegeName = collegeName;
    }

    public String getName() {
        return name;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", collegeName='" + collegeName + '\'' +
                '}';
    }
}
