package com.wipro.studentmanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wipro.studentmanagement.model.Student;
import com.wipro.studentmanagement.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Add student
    @PostMapping
    public ResponseEntity<Student> addStudent(
            @RequestBody Student student) {

        Student saved = service.addStudent(student);

        return ResponseEntity.status(201).body(saved);
    }

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable int id) {

        return service.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        return service.updateStudent(id, student)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable int id) {

        if (service.deleteStudent(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // Get students by department
    @GetMapping("/department/{department}")
    public List<Student> findByDepartment(
            @PathVariable String department) {

        return service.findByDepartment(department);
    }

    // Get students by name
    @GetMapping("/name/{name}")
    public List<Student> findByName(
            @PathVariable String name) {

        return service.findByStudentName(name);
    }

    // Get students with marks greater than given marks
    @GetMapping("/marks-above/{marks}")
    public List<Student> findByMarks(
            @PathVariable double marks) {

        return service.findByMarksGreaterThan(marks);
    }
}