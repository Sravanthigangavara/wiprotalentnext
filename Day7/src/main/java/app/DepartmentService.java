package app;

import java.util.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;

@Service
public class DepartmentService {
    private final DepartmentRepo r;

    public DepartmentService(DepartmentRepo r) {
        this.r = r;
    }

    public List<Department> all() {
        return r.findAll();
    }

    public Department get(int id) {
        return r.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found"));
    }

    public Department add(Department x) {
        x.departmentId = null;
        return r.save(x);
    }

    public Department put(int id, Department x) {
        get(id);
        x.departmentId = id;
        return r.save(x);
    }

    public void del(int id) {
        r.delete(get(id));
    }
}
