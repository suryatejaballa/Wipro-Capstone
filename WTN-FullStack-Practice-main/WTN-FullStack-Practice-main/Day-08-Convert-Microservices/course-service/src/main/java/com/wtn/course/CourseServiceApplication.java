package com.wtn.course;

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
public class CourseServiceApplication {
    public static void main(String[] args) { SpringApplication.run(CourseServiceApplication.class, args); }

    @Bean
    CommandLineRunner seed(CourseRepo repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                        new CourseEntity("Spring Boot", 4, "CSE"),
                        new CourseEntity("React JS", 4, "IT"),
                        new CourseEntity("Database Systems", 3, "CSE"),
                        new CourseEntity("Cloud Computing", 3, "ECE")
                ));
            }
        };
    }
}

@Entity @Table(name = "courses")
class CourseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long courseId;
    private String courseName;
    private Integer credits;
    private String department;
    public CourseEntity() {}
    public CourseEntity(String courseName, Integer credits, String department) {
        this.courseName = courseName; this.credits = credits; this.department = department;
    }
    public Long getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public Integer getCredits() { return credits; }
    public String getDepartment() { return department; }
}

interface CourseRepo extends JpaRepository<CourseEntity, Long> {}

@Service
class CourseService {
    private final CourseRepo repo;
    CourseService(CourseRepo repo) { this.repo = repo; }
    List<CourseEntity> findAll() { return repo.findAll(); }
    CourseEntity findById(Long id) { return repo.findById(id).orElseThrow(); }
}

@RestController @RequestMapping("/api/courses")
class CourseController {
    private final CourseService service;
    CourseController(CourseService service) { this.service = service; }
    @GetMapping public List<CourseEntity> all() { return service.findAll(); }
    @GetMapping("/{id}") public CourseEntity one(@PathVariable Long id) { return service.findById(id); }
}
