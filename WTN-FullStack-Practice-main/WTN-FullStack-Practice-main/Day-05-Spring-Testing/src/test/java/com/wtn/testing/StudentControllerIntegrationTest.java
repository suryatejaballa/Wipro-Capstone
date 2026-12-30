package com.wtn.testing;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wtn.testing.entity.Student;
import com.wtn.testing.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void resetDb() {
        studentRepository.deleteAll();
    }

    @Test
    @DisplayName("POST /students should create and return 201")
    void testCreateStudentEndpoint() throws Exception {
        Student student = new Student(null, "Raghavendra", "CSE", "raghavendra@example.edu", 92.0);

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.studentName").value("Raghavendra"))
                .andExpect(jsonPath("$.department").value("CSE"))
                .andExpect(jsonPath("$.marks").value(92.0));
    }

    @Test
    @DisplayName("GET /students should return persisted student list")
    void testGetAllStudentsEndpoint() throws Exception {
        studentRepository.save(new Student(null, "Ram", "CSE", "ram@example.edu", 88.0));
        studentRepository.save(new Student(null, "Sita", "ECE", "sita@example.edu", 95.0));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].studentName").value("Ram"))
                .andExpect(jsonPath("$[1].studentName").value("Sita"));
    }

    @Test
    @DisplayName("GET /students/{id} should return 404 when not found")
    void testGetStudentNotFoundEndpoint() throws Exception {
        mockMvc.perform(get("/students/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Student not found with ID: 999"));
    }

    @Test
    @DisplayName("DELETE /students/{id} should delete existing student")
    void testDeleteStudentEndpoint() throws Exception {
        Student saved = studentRepository.save(new Student(null, "Laxman", "IT", "laxman@example.edu", 84.0));

        mockMvc.perform(delete("/students/" + saved.getStudentId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Student deleted successfully"));

        mockMvc.perform(get("/students/" + saved.getStudentId()))
                .andExpect(status().isNotFound());
    }
}
