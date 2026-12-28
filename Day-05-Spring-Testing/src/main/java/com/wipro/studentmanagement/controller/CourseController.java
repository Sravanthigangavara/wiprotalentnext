package com.wipro.studentmanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wipro.studentmanagement.model.Course;
import com.wipro.studentmanagement.model.Student;
import com.wipro.studentmanagement.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Course> addCourse(
            @RequestBody Course course) {

        return ResponseEntity.status(201)
                .body(service.addCourse(course));
    }

    @GetMapping
    public List<Course> getAllCourses() {

        return service.getAllCourses();
    }

    @PutMapping("/{courseId}/students/{studentId}")
    public ResponseEntity<Student> enrollStudent(
            @PathVariable int courseId,
            @PathVariable int studentId) {

        return service.enrollStudent(studentId, courseId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{courseId}/students")
    public List<Student> getStudentsByCourse(
            @PathVariable int courseId) {

        return service.getStudentsByCourse(courseId);
    }
}