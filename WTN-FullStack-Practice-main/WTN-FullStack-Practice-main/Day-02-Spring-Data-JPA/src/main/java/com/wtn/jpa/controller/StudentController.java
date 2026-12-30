package com.wtn.jpa.controller;

import com.wtn.jpa.entity.Student;
import com.wtn.jpa.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;
    private final JdbcTemplate jdbcTemplate;

    public StudentController(StudentRepository studentRepository, JdbcTemplate jdbcTemplate) {
        this.studentRepository = studentRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    // Exercise 1: save()
    @PostMapping
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentRepository.save(student));
    }

    // Exercise 1: findAll()
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    // Exercise 1: findById()
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "Student not found with ID: " + id)));
    }

    // Exercise 1: update using save()
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Student updated) {
        return studentRepository.findById(id)
                .<ResponseEntity<?>>map(existing -> {
                    existing.setStudentName(updated.getStudentName());
                    existing.setDepartment(updated.getDepartment());
                    existing.setEmail(updated.getEmail());
                    existing.setMarks(updated.getMarks());
                    return ResponseEntity.ok(studentRepository.save(existing));
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "Student not found with ID: " + id)));
    }

    // Exercise 1: deleteById()
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Student not found with ID: " + id));
        }
        studentRepository.deleteById(id);
        return ResponseEntity.ok(Map.of(
                "message", "Student deleted successfully",
                "deletedStudentId", id
        ));
    }

    // Exercise 2: findByDepartment()
    @GetMapping("/department/{department}")
    public ResponseEntity<List<Student>> getByDepartment(@PathVariable String department) {
        return ResponseEntity.ok(studentRepository.findByDepartment(department));
    }

    // Exercise 2: findByStudentName()
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Student>> getByName(@PathVariable String name) {
        return ResponseEntity.ok(studentRepository.findByStudentName(name));
    }

    // Exercise 2: findByMarksGreaterThan()
    @GetMapping("/marks-greater-than/{marks}")
    public ResponseEntity<List<Student>> getByMarksGreaterThan(@PathVariable Double marks) {
        return ResponseEntity.ok(studentRepository.findByMarksGreaterThan(marks));
    }

    // Exercise 3: Direct SQL table verification
    @GetMapping("/db-verify")
    public ResponseEntity<List<Map<String, Object>>> verifyDatabaseTable() {
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                "SELECT student_id, student_name, department, email, marks FROM students ORDER BY student_id"
        );
        return ResponseEntity.ok(rows);
    }
}
