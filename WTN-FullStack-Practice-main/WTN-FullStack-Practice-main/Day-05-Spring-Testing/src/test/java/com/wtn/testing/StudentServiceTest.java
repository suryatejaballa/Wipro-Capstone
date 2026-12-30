package com.wtn.testing;

import com.wtn.testing.entity.Student;
import com.wtn.testing.exception.StudentNotFoundException;
import com.wtn.testing.repository.StudentRepository;
import com.wtn.testing.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private Student raghavendra;
    private Student sita;

    @BeforeEach
    void setUp() {
        raghavendra = new Student(1L, "Raghavendra", "CSE", "raghavendra@example.edu", 92.0);
        sita = new Student(2L, "Sita", "ECE", "sita@example.edu", 95.0);
    }

    @Test
    @DisplayName("Should create student successfully")
    void testCreateStudent() {
        when(studentRepository.save(raghavendra)).thenReturn(raghavendra);

        Student saved = studentService.createStudent(raghavendra);

        assertNotNull(saved);
        assertEquals("Raghavendra", saved.getStudentName());
        assertEquals(92.0, saved.getMarks());
        verify(studentRepository, times(1)).save(raghavendra);
    }

    @Test
    @DisplayName("Should retrieve student by ID")
    void testGetStudentById() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(raghavendra));

        Student found = studentService.getStudentById(1L);

        assertEquals("Raghavendra", found.getStudentName());
        assertEquals("CSE", found.getDepartment());
        verify(studentRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should retrieve all students")
    void testGetAllStudents() {
        when(studentRepository.findAll()).thenReturn(List.of(raghavendra, sita));

        List<Student> students = studentService.getAllStudents();

        assertEquals(2, students.size());
        verify(studentRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should throw StudentNotFoundException when ID does not exist")
    void testGetStudentNotFound() {
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());

        StudentNotFoundException ex = assertThrows(
                StudentNotFoundException.class,
                () -> studentService.getStudentById(999L)
        );

        assertTrue(ex.getMessage().contains("999"));
        verify(studentRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("Should delete student when ID exists")
    void testDeleteStudent() {
        when(studentRepository.existsById(1L)).thenReturn(true);
        doNothing().when(studentRepository).deleteById(1L);

        assertDoesNotThrow(() -> studentService.deleteStudent(1L));

        verify(studentRepository, times(1)).existsById(1L);
        verify(studentRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Should throw StudentNotFoundException on delete when ID does not exist")
    void testDeleteStudentNotFound() {
        when(studentRepository.existsById(999L)).thenReturn(false);

        assertThrows(StudentNotFoundException.class, () -> studentService.deleteStudent(999L));

        verify(studentRepository, times(1)).existsById(999L);
        verify(studentRepository, never()).deleteById(999L);
    }
}
