package com.wtn.marks;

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
public class MarksServiceApplication {
    public static void main(String[] args) { SpringApplication.run(MarksServiceApplication.class, args); }

    @Bean
    CommandLineRunner seed(MarksRepo repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                        new MarksEntity(1L, 1L, 92.0, "A+"),
                        new MarksEntity(2L, 1L, 88.0, "A"),
                        new MarksEntity(3L, 4L, 95.0, "A+"),
                        new MarksEntity(4L, 2L, 84.0, "A"),
                        new MarksEntity(5L, 3L, 79.0, "B+"),
                        new MarksEntity(6L, 4L, 91.0, "A+")
                ));
            }
        };
    }
}

@Entity @Table(name = "marks")
class MarksEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long marksId;
    private Long studentId;
    private Long courseId;
    private Double score;
    private String grade;
    public MarksEntity() {}
    public MarksEntity(Long studentId, Long courseId, Double score, String grade) {
        this.studentId = studentId; this.courseId = courseId; this.score = score; this.grade = grade;
    }
    public Long getMarksId() { return marksId; }
    public Long getStudentId() { return studentId; }
    public Long getCourseId() { return courseId; }
    public Double getScore() { return score; }
    public String getGrade() { return grade; }
}

interface MarksRepo extends JpaRepository<MarksEntity, Long> {
    List<MarksEntity> findByStudentId(Long studentId);
}

@Service
class MarksService {
    private final MarksRepo repo;
    MarksService(MarksRepo repo) { this.repo = repo; }
    List<MarksEntity> findAll() { return repo.findAll(); }
    List<MarksEntity> findByStudentId(Long id) { return repo.findByStudentId(id); }
}

@RestController @RequestMapping("/api/marks")
class MarksController {
    private final MarksService service;
    MarksController(MarksService service) { this.service = service; }
    @GetMapping public List<MarksEntity> all() { return service.findAll(); }
    @GetMapping("/student/{studentId}") public List<MarksEntity> byStudent(@PathVariable Long studentId) {
        return service.findByStudentId(studentId);
    }
}
