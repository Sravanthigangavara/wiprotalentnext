package com.wipro.studentmanagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wipro.studentmanagement.model.Course;
import com.wipro.studentmanagement.model.Student;
import com.wipro.studentmanagement.repository.CourseRepository;
import com.wipro.studentmanagement.repository.StudentRepository;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public CourseService(
            CourseRepository courseRepository,
            StudentRepository studentRepository) {

        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    public Course addCourse(Course course) {

        course.setCourseId(null);

        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {

        return courseRepository.findAll();
    }

    @Transactional
    public Optional<Student> enrollStudent(
            int studentId, int courseId) {

        Optional<Student> student =
                studentRepository.findById(studentId);

        Optional<Course> course =
                courseRepository.findById(courseId);

        if (student.isPresent() && course.isPresent()) {

            Student s = student.get();

            s.getCourses().add(course.get());

            return Optional.of(studentRepository.save(s));
        }

        return Optional.empty();
    }

    public List<Student> getStudentsByCourse(int courseId) {

        return studentRepository
                .findDistinctByCourses_CourseId(courseId);
    }
}