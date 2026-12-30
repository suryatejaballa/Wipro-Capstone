package com.wtn.jpaadv.repository;

import com.wtn.jpaadv.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
