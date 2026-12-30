package com.wtn.monolith.marks;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/marks")
public class MarksController {

    private static final List<Map<String, Object>> MARKS = List.of(
            Map.of("studentId", 1, "courseId", 101, "score", 92, "grade", "A+"),
            Map.of("studentId", 2, "courseId", 101, "score", 88, "grade", "A"),
            Map.of("studentId", 3, "courseId", 104, "score", 95, "grade", "A+"),
            Map.of("studentId", 4, "courseId", 102, "score", 84, "grade", "A"),
            Map.of("studentId", 5, "courseId", 103, "score", 79, "grade", "B+"),
            Map.of("studentId", 6, "courseId", 104, "score", 91, "grade", "A+")
    );

    @GetMapping
    public List<Map<String, Object>> getAllMarks() {
        return MARKS;
    }

    @GetMapping("/student/{studentId}")
    public List<Map<String, Object>> getMarksByStudent(@PathVariable int studentId) {
        return MARKS.stream().filter(m -> (int) m.get("studentId") == studentId).toList();
    }
}
