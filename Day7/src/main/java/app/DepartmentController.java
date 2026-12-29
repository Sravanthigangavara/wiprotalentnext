package app;

import java.util.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    private final DepartmentService s;

    public DepartmentController(DepartmentService s) {
        this.s = s;
    }

    @GetMapping
    public List<Department> all() {
        return s.all();
    }

    @GetMapping("/{id}")
    public Department get(@PathVariable int id) {
        return s.get(id);
    }

    @PostMapping
    public Department add(@RequestBody Department x) {
        return s.add(x);
    }

    @PutMapping("/{id}")
    public Department put(@PathVariable int id, @RequestBody Department x) {
        return s.put(id, x);
    }

    @DeleteMapping("/{id}")
    public void del(@PathVariable int id) {
        s.del(id);
    }
}
