package app;

import java.util.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;

@Service
public class StudentService {
    private final StudentRepo r;

    public StudentService(StudentRepo r) {
        this.r = r;
    }

    public List<Student> all() {
        return r.findAll();
    }

    public Student get(int id) {
        return r.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    public Student add(Student x) {
        x.studentId = null;
        return r.save(x);
    }

    public Student put(int id, Student x) {
        get(id);
        x.studentId = id;
        return r.save(x);
    }

    public void del(int id) {
        r.delete(get(id));
    }
}
