package app;

import java.util.*;
import org.springframework.kafka.core.KafkaTemplate;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;

@Service
public class StudentService {
    private final StudentRepo r;

    private final KafkaTemplate<String, String> k;

    public StudentService(StudentRepo r, KafkaTemplate<String, String> k) {
        this.r = r;
        this.k = k;
    }

    public List<Student> all() {
        return r.findAll();
    }

    public Student get(int id) {
        return r.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    public Student add(Student x) {
        x.studentId = null;
        Student y = r.save(x);
        k.send("student-events", "Registered " + y.studentId + " " + y.studentName);
        return y;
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
