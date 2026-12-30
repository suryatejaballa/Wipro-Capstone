package com.wtn.exception.config;

import com.wtn.exception.entity.Student;
import com.wtn.exception.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedStudents(StudentRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                        new Student("Raghavendra", "CSE", "raghavendra@example.edu", 92.0),
                        new Student("Ram", "CSE", "ram@example.edu", 88.0),
                        new Student("Sita", "ECE", "sita@example.edu", 95.0),
                        new Student("Laxman", "IT", "laxman@example.edu", 84.0),
                        new Student("Roy", "MECH", "roy@example.edu", 79.0),
                        new Student("Sunny", "ECE", "sunny@example.edu", 91.0)
                ));
            }
        };
    }
}
