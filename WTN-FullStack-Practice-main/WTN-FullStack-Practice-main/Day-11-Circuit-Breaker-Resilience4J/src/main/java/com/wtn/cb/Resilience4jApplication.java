package com.wtn.cb;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@SpringBootApplication
public class Resilience4jApplication {
    public static void main(String[] args) {
        SpringApplication.run(Resilience4jApplication.class, args);
    }

    @Bean
    RestTemplate restTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(1000);
        factory.setReadTimeout(1000);
        return new RestTemplate(factory);
    }
}

@Service
class CourseIntegrationService {

    private final RestTemplate restTemplate;
    private final String courseServiceUrl;

    CourseIntegrationService(RestTemplate restTemplate, @Value("${course.service.url}") String courseServiceUrl) {
        this.restTemplate = restTemplate;
        this.courseServiceUrl = courseServiceUrl;
    }

    @CircuitBreaker(name = "courseServiceCB", fallbackMethod = "courseFallback")
    @SuppressWarnings("unchecked")
    public Map<String, Object> fetchCourseForStudent(Long studentId) {
        List<Map<String, Object>> courses = restTemplate.getForObject(courseServiceUrl + "/api/courses", List.class);
        return Map.of(
                "studentId", studentId,
                "studentName", "Raghavendra",
                "source", "LIVE COURSE-SERVICE",
                "courses", courses == null ? List.of() : courses
        );
    }

    public Map<String, Object> courseFallback(Long studentId, Throwable ex) {
        return Map.of(
                "studentId", studentId,
                "studentName", "Raghavendra",
                "source", "FALLBACK (Resilience4J)",
                "message", "Course Service is temporarily unavailable. Showing cached/fallback response.",
                "error", ex.getClass().getSimpleName() + ": " + ex.getMessage()
        );
    }
}

@RestController
@RequestMapping("/api/students")
class StudentResilienceController {

    private final CourseIntegrationService courseService;
    private final CircuitBreakerRegistry registry;

    StudentResilienceController(CourseIntegrationService courseService, CircuitBreakerRegistry registry) {
        this.courseService = courseService;
        this.registry = registry;
    }

    @GetMapping("/{id}/courses")
    public Map<String, Object> getStudentCourses(@PathVariable Long id) {
        Map<String, Object> data = new LinkedHashMap<>(courseService.fetchCourseForStudent(id));
        data.put("circuitBreakerState", registry.circuitBreaker("courseServiceCB").getState().name());
        return data;
    }

    @GetMapping("/cb-state")
    public Map<String, Object> getCircuitBreakerState() {
        var cb = registry.circuitBreaker("courseServiceCB");
        var metrics = cb.getMetrics();
        return Map.of(
                "name", cb.getName(),
                "state", cb.getState().name(),
                "failureRate", metrics.getFailureRate(),
                "bufferedCalls", metrics.getNumberOfBufferedCalls(),
                "failedCalls", metrics.getNumberOfFailedCalls(),
                "successfulCalls", metrics.getNumberOfSuccessfulCalls()
        );
    }
}
