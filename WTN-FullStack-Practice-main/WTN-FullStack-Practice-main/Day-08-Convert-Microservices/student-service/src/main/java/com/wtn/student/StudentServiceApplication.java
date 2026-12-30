package com.wtn.student;

import jakarta.persistence.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
public class StudentServiceApplication {
    public static void main(String[] args) { SpringApplication.run(StudentServiceApplication.class, args); }

    @Bean
    CommandLineRunner seed(StudentRepo repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                        new StudentEntity("Raghavendra", "CSE", "raghavendra@example.edu"),
                        new StudentEntity("Ram", "CSE", "ram@example.edu"),
                        new StudentEntity("Sita", "ECE", "sita@example.edu"),
                        new StudentEntity("Laxman", "IT", "laxman@example.edu"),
                        new StudentEntity("Roy", "MECH", "roy@example.edu"),
                        new StudentEntity("Sunny", "ECE", "sunny@example.edu")
                ));
            }
        };
    }
}

@Entity @Table(name = "students")
class StudentEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long studentId;
    private String studentName;
    private String department;
    private String email;
    public StudentEntity() {}
    public StudentEntity(String studentName, String department, String email) {
        this.studentName = studentName; this.department = department; this.email = email;
    }
    public Long getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }
}

interface StudentRepo extends JpaRepository<StudentEntity, Long> {}

@Service
class StudentService {
    private final StudentRepo repo;
    StudentService(StudentRepo repo) { this.repo = repo; }
    List<StudentEntity> findAll() { return repo.findAll(); }
    StudentEntity findById(Long id) { return repo.findById(id).orElseThrow(); }
}

@RestController @RequestMapping("/api/students")
class StudentController {
    private final StudentService service;
    StudentController(StudentService service) { this.service = service; }
    @GetMapping public List<StudentEntity> all() { return service.findAll(); }
    @GetMapping("/{id}") public StudentEntity one(@PathVariable Long id) { return service.findById(id); }
}
