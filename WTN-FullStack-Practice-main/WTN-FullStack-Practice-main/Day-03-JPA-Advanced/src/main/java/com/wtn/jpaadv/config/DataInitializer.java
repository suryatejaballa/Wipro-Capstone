package com.wtn.jpaadv.config;

import com.wtn.jpaadv.entity.Address;
import com.wtn.jpaadv.entity.Course;
import com.wtn.jpaadv.entity.Department;
import com.wtn.jpaadv.entity.Student;
import com.wtn.jpaadv.repository.CourseRepository;
import com.wtn.jpaadv.repository.DepartmentRepository;
import com.wtn.jpaadv.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(
            DepartmentRepository departmentRepository,
            CourseRepository courseRepository,
            StudentRepository studentRepository
    ) {
        return args -> {
            if (studentRepository.count() > 0) return;

            Department cse = departmentRepository.save(new Department("CSE"));
            Department ece = departmentRepository.save(new Department("ECE"));
            Department it = departmentRepository.save(new Department("IT"));
            Department mech = departmentRepository.save(new Department("MECH"));

            Course spring = courseRepository.save(new Course("Spring Boot", 4));
            Course react = courseRepository.save(new Course("React JS", 4));
            Course dbms = courseRepository.save(new Course("Database Systems", 3));
            Course cloud = courseRepository.save(new Course("Cloud Computing", 3));

            studentRepository.saveAll(List.of(
                    new Student("Raghavendra", "raghavendra@example.edu", 92.0,
                            new Address("Hyderabad", "Telangana", "500001"), cse, Set.of(spring, react, cloud)),
                    new Student("Ram", "ram@example.edu", 88.0,
                            new Address("Bengaluru", "Karnataka", "560001"), cse, Set.of(spring, dbms)),
                    new Student("Sita", "sita@example.edu", 95.0,
                            new Address("Chennai", "Tamil Nadu", "600001"), ece, Set.of(react, cloud)),
                    new Student("Laxman", "laxman@example.edu", 84.0,
                            new Address("Pune", "Maharashtra", "411001"), it, Set.of(spring, dbms)),
                    new Student("Roy", "roy@example.edu", 79.0,
                            new Address("Mumbai", "Maharashtra", "400001"), mech, Set.of(dbms)),
                    new Student("Sunny", "sunny@example.edu", 91.0,
                            new Address("Visakhapatnam", "Andhra Pradesh", "530001"), ece, Set.of(spring, react))
            ));
        };
    }
}
