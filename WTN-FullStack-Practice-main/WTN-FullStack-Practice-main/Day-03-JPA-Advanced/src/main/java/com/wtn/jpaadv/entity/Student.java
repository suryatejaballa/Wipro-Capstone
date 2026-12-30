package com.wtn.jpaadv.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "student_name", nullable = false)
    private String studentName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "marks", nullable = false)
    private Double marks;

    // One-to-One: Student -> Address
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id", referencedColumnName = "address_id")
    private Address address;

    // Many-to-One: Many Students -> One Department
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    // Many-to-Many: Students <-> Courses
    @ManyToMany
    @JoinTable(
            name = "student_courses",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses = new HashSet<>();

    public Student() {
    }

    public Student(String studentName, String email, Double marks, Address address, Department department, Set<Course> courses) {
        this.studentName = studentName;
        this.email = email;
        this.marks = marks;
        this.address = address;
        this.department = department;
        this.courses = courses;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getEmail() {
        return email;
    }

    public Double getMarks() {
        return marks;
    }

    public Address getAddress() {
        return address;
    }

    public Department getDepartment() {
        return department;
    }

    public Set<Course> getCourses() {
        return courses;
    }
}
