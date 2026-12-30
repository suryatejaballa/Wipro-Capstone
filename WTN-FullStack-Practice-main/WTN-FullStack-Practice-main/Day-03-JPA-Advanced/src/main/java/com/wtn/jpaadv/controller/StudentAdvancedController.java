package com.wtn.jpaadv.controller;

import com.wtn.jpaadv.entity.Student;
import com.wtn.jpaadv.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentAdvancedController {

    private final StudentRepository studentRepository;

    public StudentAdvancedController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // All students showing One-to-One (Address), Many-to-One (Department), Many-to-Many (Courses)
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    // Exercise 1.1: Pagination
    @GetMapping("/page")
    public ResponseEntity<Map<String, Object>> getStudentsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            @RequestParam(defaultValue = "studentName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Student> studentPage = studentRepository.findAll(pageable);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("content", studentPage.getContent());
        response.put("currentPage", studentPage.getNumber());
        response.put("pageSize", studentPage.getSize());
        response.put("totalElements", studentPage.getTotalElements());
        response.put("totalPages", studentPage.getTotalPages());
        response.put("last", studentPage.isLast());
        return ResponseEntity.ok(response);
    }

    // Exercise 1.2: Sort by name
    @GetMapping("/sort/name")
    public ResponseEntity<List<Student>> sortByName() {
        return ResponseEntity.ok(studentRepository.findAll(Sort.by("studentName").ascending()));
    }

    // Exercise 1.3: Sort by marks
    @GetMapping("/sort/marks")
    public ResponseEntity<List<Student>> sortByMarks(@RequestParam(defaultValue = "desc") String direction) {
        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by("marks").ascending()
                : Sort.by("marks").descending();
        return ResponseEntity.ok(studentRepository.findAll(sort));
    }

    // Exercise 1.4: Students belonging to a particular department
    @GetMapping("/department/{dept}")
    public ResponseEntity<Page<Student>> getByDepartment(
            @PathVariable String dept,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("marks").descending());
        return ResponseEntity.ok(studentRepository.findByDepartmentDepartmentName(dept, pageable));
    }

    // Exercise 3: Custom JPQL - by department
    @GetMapping("/jpql/department/{dept}")
    public ResponseEntity<List<Student>> jpqlByDepartment(@PathVariable String dept) {
        return ResponseEntity.ok(studentRepository.findByDepartmentNameJpql(dept));
    }

    // Exercise 3: Custom JPQL - top scorers
    @GetMapping("/jpql/top-scorers")
    public ResponseEntity<List<Student>> jpqlTopScorers(@RequestParam(defaultValue = "90") Double minMarks) {
        return ResponseEntity.ok(studentRepository.findTopScorersJpql(minMarks));
    }

    // Exercise 3: Custom JPQL - by course (Many-to-Many)
    @GetMapping("/jpql/course")
    public ResponseEntity<List<Student>> jpqlByCourse(@RequestParam String name) {
        return ResponseEntity.ok(studentRepository.findByCourseNameJpql(name));
    }

    // Exercise 3: Custom JPQL - department summary (count + avg marks)
    @GetMapping("/jpql/department-summary")
    public ResponseEntity<List<Map<String, Object>>> jpqlDepartmentSummary() {
        List<Map<String, Object>> summary = studentRepository.getDepartmentSummaryJpql().stream()
                .map(row -> {
                    Map<String, Object> item = new LinkedHashMap<>();
                    item.put("department", row[0]);
                    item.put("studentCount", row[1]);
                    item.put("averageMarks", row[2]);
                    return item;
                })
                .toList();
        return ResponseEntity.ok(summary);
    }
}
