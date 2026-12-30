package com.wtn.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
@EnableFeignClients
@RestController
@RequestMapping("/api/students")
public class StudentEurekaApplication {

    private static final List<Map<String, Object>> STUDENTS = List.of(
            Map.of("studentId", 1, "studentName", "Raghavendra", "department", "CSE", "email", "raghavendra@example.edu"),
            Map.of("studentId", 2, "studentName", "Ram", "department", "CSE", "email", "ram@example.edu"),
            Map.of("studentId", 3, "studentName", "Sita", "department", "ECE", "email", "sita@example.edu"),
            Map.of("studentId", 4, "studentName", "Laxman", "department", "IT", "email", "laxman@example.edu"),
            Map.of("studentId", 5, "studentName", "Roy", "department", "MECH", "email", "roy@example.edu"),
            Map.of("studentId", 6, "studentName", "Sunny", "department", "ECE", "email", "sunny@example.edu")
    );

    private final CourseClient courseClient;
    private final MarksClient marksClient;

    public StudentEurekaApplication(CourseClient courseClient, MarksClient marksClient) {
        this.courseClient = courseClient;
        this.marksClient = marksClient;
    }

    public static void main(String[] args) { SpringApplication.run(StudentEurekaApplication.class, args); }

    @GetMapping public List<Map<String, Object>> all() { return STUDENTS; }

    // Service-to-service communication using OpenFeign + Spring Cloud LoadBalancer via Eureka
    @GetMapping("/{id}/details")
    public Map<String, Object> getStudentDetails(@PathVariable int id) {
        Map<String, Object> student = STUDENTS.stream()
                .filter(s -> (int) s.get("studentId") == id)
                .findFirst().orElseThrow();
        List<Map<String, Object>> marks = marksClient.getMarksByStudent(id);
        List<Map<String, Object>> enriched = marks.stream().map(m -> {
            Map<String, Object> copy = new LinkedHashMap<>(m);
            copy.put("course", courseClient.getCourseById((int) m.get("courseId")));
            return copy;
        }).toList();

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("student", student);
        res.put("communication", "OpenFeign + Spring Cloud LoadBalancer (Eureka)");
        res.put("marks", enriched);
        return res;
    }
}

@FeignClient(name = "COURSE-SERVICE")
interface CourseClient {
    @GetMapping("/api/courses/{id}")
    Map<String, Object> getCourseById(@PathVariable("id") int id);
}

@FeignClient(name = "MARKS-SERVICE")
interface MarksClient {
    @GetMapping("/api/marks/student/{studentId}")
    List<Map<String, Object>> getMarksByStudent(@PathVariable("studentId") int studentId);
}
