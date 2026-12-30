package com.wtn.marks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
@RestController
@RequestMapping("/api/marks")
public class MarksEurekaApplication {

    private static final List<Map<String, Object>> MARKS = List.of(
            Map.of("studentId", 1, "courseId", 1, "score", 92, "grade", "A+"),
            Map.of("studentId", 2, "courseId", 1, "score", 88, "grade", "A"),
            Map.of("studentId", 3, "courseId", 4, "score", 95, "grade", "A+"),
            Map.of("studentId", 4, "courseId", 2, "score", 84, "grade", "A"),
            Map.of("studentId", 5, "courseId", 3, "score", 79, "grade", "B+"),
            Map.of("studentId", 6, "courseId", 4, "score", 91, "grade", "A+")
    );

    public static void main(String[] args) { SpringApplication.run(MarksEurekaApplication.class, args); }

    @GetMapping public List<Map<String, Object>> all() { return MARKS; }
    @GetMapping("/student/{studentId}") public List<Map<String, Object>> byStudent(@PathVariable int studentId) {
        return MARKS.stream().filter(m -> (int) m.get("studentId") == studentId).toList();
    }
}
