package app;

import java.util.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.cloud.openfeign.*;

@FeignClient(name = "student-service")
public interface StudentClient {
    @GetMapping("/students/{id}")
    Map<String, Object> get(@PathVariable("id") int id);
}
