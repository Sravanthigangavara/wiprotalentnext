package app;

import java.util.*;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;

@Tag(name = "Students", description = "Student CRUD APIs")
@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService s;

    public StudentController(StudentService s) {
        this.s = s;
    }

    @Operation(summary = "List all students")
    @ApiResponse(responseCode = "200", description = "Success")
    @GetMapping
    public List<Student> all() {
        return s.all();
    }

    @Operation(summary = "Get student by id")
    @ApiResponse(responseCode = "200", description = "Success")
    @ApiResponse(responseCode = "404", description = "Student not found")
    @GetMapping("/{id}")
    public Student get(@Parameter(description = "Student id") @PathVariable int id) {
        return s.get(id);
    }

    @Operation(summary = "Create student")
    @ApiResponse(responseCode = "200", description = "Success")
    @ApiResponse(responseCode = "400", description = "Invalid request body")
    @PostMapping
    public Student add(@RequestBody Student x) {
        return s.add(x);
    }

    @Operation(summary = "Update student")
    @ApiResponse(responseCode = "200", description = "Success")
    @ApiResponse(responseCode = "404", description = "Student not found")
    @PutMapping("/{id}")
    public Student put(@Parameter(description = "Student id") @PathVariable int id, @RequestBody Student x) {
        return s.put(id, x);
    }

    @Operation(summary = "Delete student")
    @ApiResponse(responseCode = "200", description = "Success")
    @ApiResponse(responseCode = "404", description = "Student not found")
    @DeleteMapping("/{id}")
    public void del(@Parameter(description = "Student id") @PathVariable int id) {
        s.del(id);
    }
}
