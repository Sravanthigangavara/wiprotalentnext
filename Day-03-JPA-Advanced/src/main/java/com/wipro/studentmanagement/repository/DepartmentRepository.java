package com.wipro.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.studentmanagement.model.Department;

public interface DepartmentRepository
        extends JpaRepository<Department, Integer> {

}