package app;

import java.util.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class CourseService {
    private final CourseClient c;

    public CourseService(CourseClient c) {
        this.c = c;
    }

    @CircuitBreaker(name = "course", fallbackMethod = "back")
    public List<Map<String, Object>> all() {
        return c.all();
    }

    public List<Map<String, Object>> back(Throwable e) {
        return List.of(Map.of("message", "Course Service is unavailable"));
    }
}
