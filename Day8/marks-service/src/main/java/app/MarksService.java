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

    public MarksService(MarksRepo r) {
        this.r = r;
    }

    public List<Marks> all() {
        return r.findAll();
    }

    public Marks get(int id) {
        return r.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Marks not found"));
    }

    public Marks add(Marks x) {
        x.id = null;
        return r.save(x);
    }

    public Marks put(int id, Marks x) {
        get(id);
        x.id = id;
        return r.save(x);
    }

    public void del(int id) {
        r.delete(get(id));
    }
}
