package com.wipro.studentmanagement.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface StudentRepository
        extends JpaRepository<Student, Integer> {

    List<Student> findByDepartment(String department);

    List<Student> findByStudentName(String studentName);

    List<Student> findByMarksGreaterThan(double marks);

    // Department filtering with pagination
    Page<Student> findByDepartment(
            String department, Pageable pageable);
    List<Student> findByDepartmentInfo_DepartmentId(
            Integer departmentId);
    List<Student> findDistinctByCourses_CourseId(Integer courseId);
    @Query("SELECT s FROM Student s WHERE s.department = :dept AND s.marks >= :marks")
    List<Student> findHighScorers(
            @Param("dept") String department,
            @Param("marks") double marks);
    @Query("SELECT s FROM Student s WHERE LOWER(s.studentName) LIKE LOWER(CONCAT(CONCAT('%', :name), '%'))")
    List<Student> searchStudentsByName(
            @Param("name") String name);
    @Query("SELECT DISTINCT s FROM Student s JOIN s.courses c WHERE c.courseId = :courseId")
    List<Student> findStudentsByCourse(
            @Param("courseId") int courseId);
    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndStudentIdNot(
            String email, Integer studentId);
}