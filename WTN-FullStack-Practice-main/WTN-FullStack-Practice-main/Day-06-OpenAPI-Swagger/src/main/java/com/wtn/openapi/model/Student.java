package com.wtn.openapi.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Student record representation")
public class Student {

    @Schema(description = "Unique student identifier", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long studentId;

    @NotBlank(message = "Student name cannot be empty")
    @Schema(description = "Full name of the student", example = "Raghavendra")
    private String studentName;

    @NotBlank(message = "Department cannot be empty")
    @Schema(description = "Academic department", example = "CSE")
    private String department;

    @NotBlank
    @Email
    @Schema(description = "Student email address", example = "raghavendra@example.edu")
    private String email;

    @NotNull
    @Min(0)
    @Max(100)
    @Schema(description = "Marks obtained (0-100)", example = "92.0")
    private Double marks;

    public Student() {}

    public Student(Long studentId, String studentName, String department, String email, Double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.email = email;
        this.marks = marks;
    }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Double getMarks() { return marks; }
    public void setMarks(Double marks) { this.marks = marks; }
}
