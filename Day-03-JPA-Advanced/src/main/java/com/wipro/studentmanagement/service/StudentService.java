package com.wipro.studentmanagement.service;

import java.util.List;
import com.wipro.studentmanagement.model.Address;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.wipro.studentmanagement.model.Student;
import com.wipro.studentmanagement.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student addStudent(Student student) {
        student.setStudentId(null);
        return repository.save(student);
    }


    public List<Student> getAllStudents() {
        return repository.findAll();
    }

  
    public Optional<Student> getStudentById(int id) {
        return repository.findById(id);
    }
    public Optional<Student> updateStudent(int id, Student student) {

        Optional<Student> existing = repository.findById(id);

        if (existing.isPresent()) {

            Student s = existing.get();

            s.setStudentName(student.getStudentName());
            s.setDepartment(student.getDepartment());
            s.setEmail(student.getEmail());
            s.setMarks(student.getMarks());

            return Optional.of(repository.save(s));
        }

        return Optional.empty();
    }


    public boolean deleteStudent(int id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }

        return false;
    }

    public List<Student> findByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    public List<Student> findByStudentName(String name) {
        return repository.findByStudentName(name);
    }
    public List<Student> findByMarksGreaterThan(double marks) {
        return repository.findByMarksGreaterThan(marks);
    }
    public Page<Student> getStudentsByPage(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return repository.findAll(pageable);
    }
    public List<Student> sortByName() {

        return repository.findAll(
                Sort.by("studentName").ascending());
    }
    public List<Student> sortByMarks() {

        return repository.findAll(
                Sort.by("marks").descending());
    }
    public Page<Student> getStudentsByDepartment(
            String department, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return repository.findByDepartment(
                department, pageable);
    }
    public Optional<Student> addAddress(int id, Address address) {

        Optional<Student> existing = repository.findById(id);

        if (existing.isPresent()) {

            Student student = existing.get();

            address.setAddressId(null);
            student.setAddress(address);

            return Optional.of(repository.save(student));
        }

        return Optional.empty();
    }
    public List<Student> findHighScorers(
            String department, double marks) {

        return repository.findHighScorers(department, marks);
    }

    public List<Student> searchStudentsByName(String name) {

        return repository.searchStudentsByName(name);
    }

    public List<Student> findStudentsByCourse(int courseId) {

        return repository.findStudentsByCourse(courseId);
    }
}