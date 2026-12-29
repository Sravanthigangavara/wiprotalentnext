package com.wipro.studentmanagement.service;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.wipro.studentmanagement.model.Student;
import com.wipro.studentmanagement.repository.StudentRepository;
import com.wipro.studentmanagement.exception.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student(
                1, "Sravanthi", "CSE",
                "sravanthi@example.com", 95.0);
    }

    @Test
    void testAddStudent() {

        when(repository.existsByEmailIgnoreCase(
                student.getEmail())).thenReturn(false);

        Student saved = new Student(
                1, "Sravanthi", "CSE",
                "sravanthi@example.com", 95.0);

        when(repository.save(any(Student.class)))
                .thenReturn(saved);

        Student result = service.addStudent(student);

        assertNotNull(result);
        assertEquals("Sravanthi", result.getStudentName());

        verify(repository).save(student);
    }

    @Test
    void testGetStudentById() {

        when(repository.findById(1))
                .thenReturn(Optional.of(student));

        Student result = service.getStudentById(1);

        assertEquals("Sravanthi", result.getStudentName());
    }

    @Test
    void testStudentNotFound() {

        when(repository.findById(999))
                .thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class,
                () -> service.getStudentById(999));
    }

    @Test
    void testDeleteStudent() {

        when(repository.findById(1))
                .thenReturn(Optional.of(student));

        service.deleteStudent(1);

        verify(repository).delete(student);
    }

    @Test
    void testDuplicateStudent() {

        when(repository.existsByEmailIgnoreCase(
                student.getEmail())).thenReturn(true);

        assertThrows(DuplicateStudentException.class,
                () -> service.addStudent(student));
    }

    @Test
    void testInvalidMarks() {

        student.setMarks(150.0);

        assertThrows(InvalidMarksException.class,
                () -> service.addStudent(student));
    }
}