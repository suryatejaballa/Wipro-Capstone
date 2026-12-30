package com.wtn.student.controller;

import com.wtn.student.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final Map<Long, Student> studentStore = new LinkedHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public StudentController() {
        addInitialStudent("Raghavendra", "CSE", "raghavendra@example.edu", 92.0);
        addInitialStudent("Ram", "CSE", "ram@example.edu", 88.0);
        addInitialStudent("Sita", "ECE", "sita@example.edu", 95.0);
        addInitialStudent("Laxman", "IT", "laxman@example.edu", 84.0);
        addInitialStudent("Roy", "MECH", "roy@example.edu", 79.0);
        addInitialStudent("Sunny", "ECE", "sunny@example.edu", 91.0);
    }

    private void addInitialStudent(String name, String department, String email, Double marks) {
        Long id = idGenerator.incrementAndGet();
        studentStore.put(id, new Student(id, name, department, email, marks));
    }

    // GET /students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(new ArrayList<>(studentStore.values()));
    }

    // GET /students/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        Student student = studentStore.get(id);
        if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Student not found with ID: " + id));
        }
        return ResponseEntity.ok(student);
    }

    // POST /students
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Long id = (student.getStudentId() != null && !studentStore.containsKey(student.getStudentId()))
                ? student.getStudentId()
                : idGenerator.incrementAndGet();
        if (id > idGenerator.get()) {
            idGenerator.set(id);
        }
        student.setStudentId(id);
        studentStore.put(id, student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    // PUT /students/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Student updated) {
        Student existing = studentStore.get(id);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Student not found with ID: " + id));
        }
        existing.setStudentName(updated.getStudentName());
        existing.setDepartment(updated.getDepartment());
        existing.setEmail(updated.getEmail());
        existing.setMarks(updated.getMarks());
        return ResponseEntity.ok(existing);
    }

    // DELETE /students/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        Student removed = studentStore.remove(id);
        if (removed == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Student not found with ID: " + id));
        }
        return ResponseEntity.ok(Map.of(
                "message", "Student deleted successfully",
                "deletedStudentId", id,
                "deletedStudentName", removed.getStudentName()
        ));
    }
}
