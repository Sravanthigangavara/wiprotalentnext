package com.wipro.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.studentmanagement.model.Course;

public interface CourseRepository
        extends JpaRepository<Course, Integer> {

}