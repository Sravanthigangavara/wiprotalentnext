package com.wipro.studentmanagement.controller;

import com.wipro.studentmanagement.model.Student;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/students")
public class StudentController {
	 List<Student> students = new ArrayList<>();

	    // Get all students
	    @GetMapping
	    public List<Student> getAllStudents() {
	        return students;
	    }

	    // Get student by ID
	    @GetMapping("/{id}")
	    public ResponseEntity<Student> getStudentById(@PathVariable int id) {

	        for (Student s : students) {
	            if (s.getStudentId() == id) {
	                return ResponseEntity.ok(s);
	            }
	        }

	        return ResponseEntity.notFound().build();
	    }

	    // Add student
	    @PostMapping
	    public ResponseEntity<Student> addStudent(@RequestBody Student student) {

	        for (Student s : students) {
	            if (s.getStudentId() == student.getStudentId()) {
	                return ResponseEntity.status(409).build();
	            }
	        }

	        students.add(student);
	        return ResponseEntity.status(201).body(student);
	    }

	    // Update student
	    @PutMapping("/{id}")
	    public ResponseEntity<Student> updateStudent(
	            @PathVariable int id,
	            @RequestBody Student student) {

	        for (Student s : students) {
	            if (s.getStudentId() == id) {

	                s.setStudentName(student.getStudentName());
	                s.setDepartment(student.getDepartment());
	                s.setEmail(student.getEmail());
	                s.setMarks(student.getMarks());

	                return ResponseEntity.ok(s);
	            }
	        }

	        return ResponseEntity.notFound().build();
	    }

	    // Delete student
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteStudent(@PathVariable int id) {

	        boolean removed = students.removeIf(
	                s -> s.getStudentId() == id);

	        if (removed) {
	            return ResponseEntity.noContent().build();
	        }

	        return ResponseEntity.notFound().build();
	    }
}
