package com.wtn.monolith.department;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private static final List<Map<String, Object>> DEPARTMENTS = List.of(
            Map.of("departmentId", 1, "code", "CSE", "name", "Computer Science & Engineering", "hod", "Dr. Rao"),
            Map.of("departmentId", 2, "code", "ECE", "name", "Electronics & Communication", "hod", "Dr. Meera"),
            Map.of("departmentId", 3, "code", "IT", "name", "Information Technology", "hod", "Dr. Verma"),
            Map.of("departmentId", 4, "code", "MECH", "name", "Mechanical Engineering", "hod", "Dr. Singh")
    );

    @GetMapping
    public List<Map<String, Object>> getDepartments() {
        return DEPARTMENTS;
    }

    public boolean existsByCode(String code) {
        return DEPARTMENTS.stream().anyMatch(d -> d.get("code").equals(code));
    }
}
