package com.wipro.studentmanagement.controller;

import java.util.List;
import com.wipro.studentmanagement.model.Address;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wipro.studentmanagement.model.Student;
import com.wipro.studentmanagement.service.StudentService;
import org.springframework.data.domain.Page;
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    
    @PostMapping
    public ResponseEntity<Student> addStudent(
            @RequestBody Student student) {

        Student saved = service.addStudent(student);

        return ResponseEntity.status(201).body(saved);
    }

 
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable int id) {

        return service.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

   
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        return service.updateStudent(id, student)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable int id) {

        if (service.deleteStudent(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/department/{department}")
    public List<Student> findByDepartment(
            @PathVariable String department) {

        return service.findByDepartment(department);
    }

  
    @GetMapping("/name/{name}")
    public List<Student> findByName(
            @PathVariable String name) {

        return service.findByStudentName(name);
    }

    
    @GetMapping("/marks-above/{marks}")
    public List<Student> findByMarks(
            @PathVariable double marks) {

        return service.findByMarksGreaterThan(marks);
    }
 // Pagination
    @GetMapping("/page")
    public Page<Student> getStudentsByPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return service.getStudentsByPage(page, size);
    }

    // Sorting by name
    @GetMapping("/sort/name")
    public List<Student> sortByName() {

        return service.sortByName();
    }

    // Sorting by marks
    @GetMapping("/sort/marks")
    public List<Student> sortByMarks() {

        return service.sortByMarks();
    }

    // Department-wise pagination
    @GetMapping("/filter")
    public Page<Student> filterByDepartment(
            @RequestParam String department,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return service.getStudentsByDepartment(
                department, page, size);
    }
    @PutMapping("/{id}/address")
    public ResponseEntity<Student> addAddress(
            @PathVariable int id,
            @RequestBody Address address) {

        return service.addAddress(id, address)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
 // JPQL query 1
    @GetMapping("/jpql/high-scorers")
    public List<Student> findHighScorers(
            @RequestParam String department,
            @RequestParam double marks) {

        return service.findHighScorers(department, marks);
    }

    // JPQL query 2
    @GetMapping("/jpql/search")
    public List<Student> searchStudentsByName(
            @RequestParam String name) {

        return service.searchStudentsByName(name);
    }

    // JPQL query 3
    @GetMapping("/jpql/course/{courseId}")
    public List<Student> findStudentsByCourse(
            @PathVariable int courseId) {

        return service.findStudentsByCourse(courseId);
    } 
}