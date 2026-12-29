package com.wipro.studentmanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wipro.studentmanagement.model.Department;
import com.wipro.studentmanagement.model.Student;
import com.wipro.studentmanagement.service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Department> addDepartment(
            @RequestBody Department department) {

        return ResponseEntity.status(201)
                .body(service.addDepartment(department));
    }

    @GetMapping
    public List<Department> getAllDepartments() {

        return service.getAllDepartments();
    }

    @PutMapping("/{departmentId}/students/{studentId}")
    public ResponseEntity<Student> assignStudent(
            @PathVariable int departmentId,
            @PathVariable int studentId) {

        return service.assignStudent(departmentId, studentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{departmentId}/students")
    public List<Student> getStudentsByDepartment(
            @PathVariable int departmentId) {

        return service.getStudentsByDepartment(departmentId);
    }
}