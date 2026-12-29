package app;

import java.util.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService s;

    public StudentController(StudentService s) {
        this.s = s;
    }

    @GetMapping
    public List<Student> all() {
        return s.all();
    }

    @GetMapping("/{id}")
    public Student get(@PathVariable int id) {
        return s.get(id);
    }

    @PostMapping
    public Student add(@RequestBody Student x) {
        return s.add(x);
    }

    @PutMapping("/{id}")
    public Student put(@PathVariable int id, @RequestBody Student x) {
        return s.put(id, x);
    }

    @DeleteMapping("/{id}")
    public void del(@PathVariable int id) {
        s.del(id);
    }
}
