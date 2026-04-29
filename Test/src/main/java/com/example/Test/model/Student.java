package com.example.Test.model;
import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;


import java.time.LocalDate;
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private String mobile;
    private String gender;
    private String email;
    private String address;
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private LocalDate dob;
    @Column(name = "student_class")
    private String studentClass;
    private String fatherName;
    private String motherName;

    public Student() {
    }

    public Student(Long id, String name, String mobile, String gender, String email,
                   String address, LocalDate dob, String studentClass,
                   String fatherName, String motherName) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
        this.gender = gender;
        this.email = email;
        this.address = address;
        this.dob = dob;
        this.studentClass = studentClass;
        this.fatherName = fatherName;
        this.motherName = motherName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }
}