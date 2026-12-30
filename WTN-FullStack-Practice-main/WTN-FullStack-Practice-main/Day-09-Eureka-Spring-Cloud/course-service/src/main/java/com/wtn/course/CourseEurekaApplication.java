package com.wtn.course;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
@RestController
@RequestMapping("/api/courses")
public class CourseEurekaApplication {

    private static final List<Map<String, Object>> COURSES = List.of(
            Map.of("courseId", 1, "courseName", "Spring Boot", "credits", 4, "department", "CSE"),
            Map.of("courseId", 2, "courseName", "React JS", "credits", 4, "department", "IT"),
            Map.of("courseId", 3, "courseName", "Database Systems", "credits", 3, "department", "CSE"),
            Map.of("courseId", 4, "courseName", "Cloud Computing", "credits", 3, "department", "ECE")
    );

    public static void main(String[] args) { SpringApplication.run(CourseEurekaApplication.class, args); }

    @GetMapping public List<Map<String, Object>> all() { return COURSES; }
    @GetMapping("/{id}") public Map<String, Object> one(@PathVariable int id) {
        return COURSES.stream().filter(c -> (int) c.get("courseId") == id).findFirst().orElse(Map.of());
    }
}
