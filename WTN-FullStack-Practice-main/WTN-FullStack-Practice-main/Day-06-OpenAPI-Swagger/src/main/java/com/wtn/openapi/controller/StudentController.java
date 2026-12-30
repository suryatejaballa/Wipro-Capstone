package com.wtn.openapi.controller;

import com.wtn.openapi.model.Student;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/students")
@Tag(name = "Student Management", description = "CRUD operations for managing student records")
public class StudentController {

    private final Map<Long, Student> store = new LinkedHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    public StudentController() {
        seed("Raghavendra", "CSE", "raghavendra@example.edu", 92.0);
        seed("Ram", "CSE", "ram@example.edu", 88.0);
        seed("Sita", "ECE", "sita@example.edu", 95.0);
        seed("Laxman", "IT", "laxman@example.edu", 84.0);
        seed("Roy", "MECH", "roy@example.edu", 79.0);
        seed("Sunny", "ECE", "sunny@example.edu", 91.0);
    }

    private void seed(String name, String dept, String email, Double marks) {
        long id = seq.incrementAndGet();
        store.put(id, new Student(id, name, dept, email, marks));
    }

    @GetMapping
    @Operation(summary = "Get all students", description = "Returns the complete list of registered students.")
    @ApiResponse(responseCode = "200", description = "List of students retrieved successfully")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(new ArrayList<>(store.values()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get student by ID", description = "Fetches a single student record by unique ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Student found",
                    content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<?> getStudentById(
            @Parameter(description = "Student ID to fetch", example = "1") @PathVariable Long id) {
        Student s = store.get(id);
        return s != null ? ResponseEntity.ok(s)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Student not found: " + id));
    }

    @PostMapping
    @Operation(summary = "Create a new student", description = "Adds a validated student record and returns HTTP 201.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Student created successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error")
    })
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
        long id = seq.incrementAndGet();
        student.setStudentId(id);
        store.put(id, student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update student details", description = "Updates an existing student record by ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Student updated successfully"),
            @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<?> updateStudent(
            @Parameter(description = "Student ID to update", example = "1") @PathVariable Long id,
            @Valid @RequestBody Student updated) {
        Student existing = store.get(id);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Student not found: " + id));
        }
        existing.setStudentName(updated.getStudentName());
        existing.setDepartment(updated.getDepartment());
        existing.setEmail(updated.getEmail());
        existing.setMarks(updated.getMarks());
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete student", description = "Removes a student record by ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Student deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<?> deleteStudent(
            @Parameter(description = "Student ID to delete", example = "6") @PathVariable Long id) {
        Student removed = store.remove(id);
        if (removed == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Student not found: " + id));
        }
        return ResponseEntity.ok(Map.of("message", "Student deleted", "deletedId", id));
    }
}
