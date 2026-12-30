package com.wtn.jpaadv.repository;

import com.wtn.jpaadv.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Pagination & filtering by department
    Page<Student> findByDepartmentDepartmentName(String departmentName, Pageable pageable);

    // Custom JPQL 1: Students by department name
    @Query("SELECT s FROM Student s WHERE s.department.departmentName = :deptName ORDER BY s.marks DESC")
    List<Student> findByDepartmentNameJpql(@Param("deptName") String deptName);

    // Custom JPQL 2: Top scorers above threshold
    @Query("SELECT s FROM Student s WHERE s.marks >= :minMarks ORDER BY s.marks DESC")
    List<Student> findTopScorersJpql(@Param("minMarks") Double minMarks);

    // Custom JPQL 3: Students enrolled in a course (Many-to-Many join)
    @Query("SELECT s FROM Student s JOIN s.courses c WHERE c.courseName = :courseName ORDER BY s.studentName ASC")
    List<Student> findByCourseNameJpql(@Param("courseName") String courseName);

    // Custom JPQL 4: Department-wise student count and average marks
    @Query("SELECT s.department.departmentName, COUNT(s), AVG(s.marks) FROM Student s GROUP BY s.department.departmentName ORDER BY s.department.departmentName")
    List<Object[]> getDepartmentSummaryJpql();
}
