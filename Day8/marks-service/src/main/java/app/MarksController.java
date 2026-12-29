package app;

import java.util.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;

@RestController
@RequestMapping("/marks")
public class MarksController {
    private final MarksService s;

    public MarksController(MarksService s) {
        this.s = s;
    }

    @GetMapping
    public List<Marks> all() {
        return s.all();
    }

    @GetMapping("/{id}")
    public Marks get(@PathVariable int id) {
        return s.get(id);
    }

    @PostMapping
    public Marks add(@RequestBody Marks x) {
        return s.add(x);
    }

    @PutMapping("/{id}")
    public Marks put(@PathVariable int id, @RequestBody Marks x) {
        return s.put(id, x);
    }

    @DeleteMapping("/{id}")
    public void del(@PathVariable int id) {
        s.del(id);
    }
}
