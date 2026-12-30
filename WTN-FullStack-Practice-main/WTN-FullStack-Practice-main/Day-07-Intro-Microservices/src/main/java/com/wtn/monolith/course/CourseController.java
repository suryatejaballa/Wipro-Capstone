package com.wtn.monolith.course;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private static final List<Map<String, Object>> COURSES = List.of(
            Map.of("courseId", 101, "courseName", "Spring Boot", "credits", 4, "department", "CSE"),
            Map.of("courseId", 102, "courseName", "React JS", "credits", 4, "department", "IT"),
            Map.of("courseId", 103, "courseName", "Database Systems", "credits", 3, "department", "CSE"),
            Map.of("courseId", 104, "courseName", "Cloud Computing", "credits", 3, "department", "ECE")
    );

    @GetMapping
    public List<Map<String, Object>> getCourses() {
        return COURSES;
    }

    public Map<String, Object> findById(int id) {
        return COURSES.stream().filter(c -> (int) c.get("courseId") == id).findFirst().orElse(null);
    }
}
