package app;

import java.util.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;

@Service
public class CourseService {
    private final CourseRepo r;

    public CourseService(CourseRepo r) {
        this.r = r;
    }

    public List<Course> all() {
        return r.findAll();
    }

    public Course get(int id) {
        return r.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));
    }

    public Course add(Course x) {
        x.courseId = null;
        return r.save(x);
    }

    public Course put(int id, Course x) {
        get(id);
        x.courseId = id;
        return r.save(x);
    }

    public void del(int id) {
        r.delete(get(id));
    }
}
