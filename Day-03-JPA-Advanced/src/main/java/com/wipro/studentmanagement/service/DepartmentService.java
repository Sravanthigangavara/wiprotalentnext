package com.wipro.studentmanagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.wipro.studentmanagement.model.Department;
import com.wipro.studentmanagement.model.Student;
import com.wipro.studentmanagement.repository.DepartmentRepository;
import com.wipro.studentmanagement.repository.StudentRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final StudentRepository studentRepository;

    public DepartmentService(
            DepartmentRepository departmentRepository,
            StudentRepository studentRepository) {

        this.departmentRepository = departmentRepository;
        this.studentRepository = studentRepository;
    }

    public Department addDepartment(Department department) {

        department.setDepartmentId(null);

        return departmentRepository.save(department);
    }

    public List<Department> getAllDepartments() {

        return departmentRepository.findAll();
    }

    public Optional<Student> assignStudent(
            int departmentId, int studentId) {

        Optional<Department> department =
                departmentRepository.findById(departmentId);

        Optional<Student> student =
                studentRepository.findById(studentId);

        if (department.isPresent() && student.isPresent()) {

            Student s = student.get();

            s.setDepartmentInfo(department.get());

            s.setDepartment(
                    department.get().getDepartmentName());

            return Optional.of(studentRepository.save(s));
        }

        return Optional.empty();
    }

    public List<Student> getStudentsByDepartment(
            int departmentId) {

        return studentRepository
                .findByDepartmentInfo_DepartmentId(departmentId);
    }
}