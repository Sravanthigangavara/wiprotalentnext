package com.wipro.studentmanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import java.util.Set;
import java.util.HashSet;
import jakarta.validation.constraints.*;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
@Entity
@Table(name = "students")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer studentId;

	@NotBlank(message = "Student name cannot be empty")
	private String studentName;

	private String department;

	@NotBlank(message = "Email cannot be empty")
	@Email(message = "Please enter a valid email address")
	@Column(unique = true)
	private String email;

	@NotNull(message = "Marks are required")
	@DecimalMin(value = "0.0", message = "Marks cannot be less than 0")
	@DecimalMax(value = "100.0", message = "Marks cannot exceed 100")
	private Double marks;

    public Student() {
    }

    public Student(Integer studentId, String studentName,
                   String department, String email, double marks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.email = email;
        this.marks = marks;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getMarks() {
        return marks;
    }

    public void setMarks(Double marks) {
        this.marks = marks;
    }
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "address_id", unique = true)
    private Address address;
    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department departmentInfo;
    public Department getDepartmentInfo() {
        return departmentInfo;
    }

    public void setDepartmentInfo(Department departmentInfo) {
        this.departmentInfo = departmentInfo;
    }
    @ManyToMany
    @JoinTable(
        name = "student_courses",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses = new HashSet<>();
    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }
}