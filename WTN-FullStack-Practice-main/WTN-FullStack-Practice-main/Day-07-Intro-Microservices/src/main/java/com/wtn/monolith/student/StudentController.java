package com.wtn.monolith.student;

import com.wtn.monolith.course.CourseController;
import com.wtn.monolith.department.DepartmentController;
import com.wtn.monolith.marks.MarksController;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final DepartmentController departmentModule;
    private final CourseController courseModule;
    private final MarksController marksModule;

    private static final List<Map<String, Object>> STUDENTS = List.of(
            Map.of("studentId", 1, "studentName", "Raghavendra", "department", "CSE", "email", "raghavendra@example.edu"),
            Map.of("studentId", 2, "studentName", "Ram", "department", "CSE", "email", "ram@example.edu"),
            Map.of("studentId", 3, "studentName", "Sita", "department", "ECE", "email", "sita@example.edu"),
            Map.of("studentId", 4, "studentName", "Laxman", "department", "IT", "email", "laxman@example.edu"),
            Map.of("studentId", 5, "studentName", "Roy", "department", "MECH", "email", "roy@example.edu"),
            Map.of("studentId", 6, "studentName", "Sunny", "department", "ECE", "email", "sunny@example.edu")
    );

    public StudentController(DepartmentController departmentModule, CourseController courseModule, MarksController marksModule) {
        this.departmentModule = departmentModule;
        this.courseModule = courseModule;
        this.marksModule = marksModule;
    }

    @GetMapping
    public List<Map<String, Object>> getAllStudents() {
        return STUDENTS;
    }

    // Demonstrates tight in-process coupling inside a Monolith
    @GetMapping("/{id}/summary")
    public Map<String, Object> getStudentSummary(@PathVariable int id) {
        Map<String, Object> student = STUDENTS.stream()
                .filter(s -> (int) s.get("studentId") == id)
                .findFirst()
                .orElseThrow();
        List<Map<String, Object>> marks = marksModule.getMarksByStudent(id);
        List<Map<String, Object>> enrichedMarks = marks.stream().map(m -> {
            Map<String, Object> copy = new LinkedHashMap<>(m);
            copy.put("course", courseModule.findById((int) m.get("courseId")));
            return copy;
        }).toList();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("student", student);
        result.put("departmentValid", departmentModule.existsByCode((String) student.get("department")));
        result.put("marksWithCourses", enrichedMarks);
        return result;
    }
}
