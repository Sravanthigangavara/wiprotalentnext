package app;

import java.util.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;

@Service
public class MarksService {
    private final MarksRepo r;

    private final StudentClient sc;
    private final CourseClient cc;

    public MarksService(MarksRepo r, StudentClient sc, CourseClient cc) {
        this.r = r;
        this.sc = sc;
        this.cc = cc;
    }

    public List<Marks> all() {
        return r.findAll();
    }

    public Marks get(int id) {
        return r.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Marks not found"));
    }

    public Marks add(Marks x) {
        check(x);
        x.id = null;
        return r.save(x);
    }

    public Marks put(int id, Marks x) {
        get(id);
        check(x);
        x.id = id;
        return r.save(x);
    }

    private void check(Marks x) {
        try {
            sc.get(x.studentId);
            cc.get(x.courseId);
        } catch (feign.FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid studentId or courseId");
        }
    }

    public void del(int id) {
        r.delete(get(id));
    }
}
