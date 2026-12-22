package com.wipro.studentmanagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.wipro.studentmanagement.model.Student;
import com.wipro.studentmanagement.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Add student
    public Student addStudent(Student student) {
        student.setStudentId(null);
        return repository.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get student by ID
    public Optional<Student> getStudentById(int id) {
        return repository.findById(id);
    }

    // Update student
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

    // Delete student
    public boolean deleteStudent(int id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }

        return false;
    }

    // Find by department
    public List<Student> findByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    // Find by name
    public List<Student> findByStudentName(String name) {
        return repository.findByStudentName(name);
    }

    // Find by marks
    public List<Student> findByMarksGreaterThan(double marks) {
        return repository.findByMarksGreaterThan(marks);
    }
}