package app;

import java.util.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;

@RestController
public class StudentCourseController {
    private final CourseService s;

    public StudentCourseController(CourseService s) {
        this.s = s;
    }

    @GetMapping("/students/courses")
    public List<Map<String, Object>> all() {
        return s.all();
    }
}
