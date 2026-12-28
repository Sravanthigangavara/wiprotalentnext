package com.wipro.studentmanagement.controller;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.wipro.studentmanagement.model.Student;
import com.wipro.studentmanagement.repository.StudentRepository;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:studenttest",
    "spring.datasource.username=sa",
    "spring.datasource.password=",
    "spring.datasource.driver-class-name=org.h2.Driver",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureMockMvc
@Transactional
public class StudentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository repository;

    private Student createStudent() {

        Student student = new Student(
                null, "Sravanthi", "CSE",
                "sravanthi@example.com", 95.0);

        return repository.saveAndFlush(student);
    }

    // Test 1: Add student
    @Test
    void testAddStudent() throws Exception {

        String json = """
            {
                "studentName": "Anjali",
                "department": "CSE",
                "email": "anjali@example.com",
                "marks": 90
            }
            """;

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.studentName")
                        .value("Anjali"));
    }

    // Test 2: Retrieve all students
    @Test
    void testGetAllStudents() throws Exception {

        createStudent();

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    // Test 3: Retrieve student by ID
    @Test
    void testGetStudentById() throws Exception {

        Student student = createStudent();

        mockMvc.perform(get("/students/"
                + student.getStudentId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentName")
                        .value("Sravanthi"));
    }

    // Test 4: Update student
    @Test
    void testUpdateStudent() throws Exception {

        Student student = createStudent();

        String json = """
            {
                "studentName": "Sravanthi",
                "department": "CSE",
                "email": "sravanthi@example.com",
                "marks": 98
            }
            """;

        mockMvc.perform(put("/students/"
                + student.getStudentId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.marks").value(98.0));
    }

    // Test 5: Delete student
    @Test
    void testDeleteStudent() throws Exception {

        Student student = createStudent();

        mockMvc.perform(delete("/students/"
                + student.getStudentId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/students/"
                + student.getStudentId()))
                .andExpect(status().isNotFound());
    }

    // Test 6: Student not found
    @Test
    void testStudentNotFound() throws Exception {

        mockMvc.perform(get("/students/99999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    // Test 7: Invalid request
    @Test
    void testInvalidStudent() throws Exception {

        String json = """
            {
                "studentName": "",
                "department": "CSE",
                "email": "invalidemail",
                "marks": 150
            }
            """;

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }
}