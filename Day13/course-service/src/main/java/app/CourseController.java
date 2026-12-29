package app;

import java.util.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService s;

    public CourseController(CourseService s) {
        this.s = s;
    }

    @GetMapping
    public List<Course> all() {
        return s.all();
    }

    @GetMapping("/{id}")
    public Course get(@PathVariable int id) {
        return s.get(id);
    }

    @PostMapping
    public Course add(@RequestBody Course x) {
        return s.add(x);
    }

    @PutMapping("/{id}")
    public Course put(@PathVariable int id, @RequestBody Course x) {
        return s.put(id, x);
    }

    @DeleteMapping("/{id}")
    public void del(@PathVariable int id) {
        s.del(id);
    }
}
