package com.university.model;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private String studentNumber;
    private String faculty;
    private String department;
    private StudentStatus status;
    private final List<Course> courses = new ArrayList<>();
    private final List<Double> grades = new ArrayList<>();

    public Student(long id, String firstName, String lastName, int age, String gender,
                   String studentNumber, String faculty, String department, StudentStatus status) {
        super(id, firstName, lastName, age, gender);
        setStudentNumber(studentNumber);
        setFaculty(faculty);
        setDepartment(department);
        setStatus(status);
    }

    public String getStudentNumber() { return studentNumber; }
    public void setStudentNumber(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Student number is required");
        studentNumber = value.trim();
    }

    public String getFaculty() { return faculty; }
    public void setFaculty(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Faculty is required");
        faculty = value.trim();
    }

    public String getDepartment() { return department; }
    public void setDepartment(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Department is required");
        department = value.trim();
    }

    public StudentStatus getStatus() { return status; }
    public void setStatus(StudentStatus status) {
        if (status == null) throw new IllegalArgumentException("Status is required");
        this.status = status;
    }

    public List<Course> getCourses() { return new ArrayList<>(courses); }
    public void addCourse(Course course) {
        if (course == null) throw new IllegalArgumentException("Course cannot be null");
        if (!courses.contains(course)) courses.add(course);
    }

    public void addGrade(double percentage) {
        if (percentage < 0 || percentage > 100) throw new IllegalArgumentException("Grade must be 0–100");
        grades.add(percentage);
    }

    protected List<Double> getGrades() { return new ArrayList<>(grades); }

    public double calculateGPA() {
        if (grades.isEmpty()) return 0.0;
        return grades.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    @Override
    public String toString() {
        return "Student{id=" + getId() + ", studentNumber='" + studentNumber +
                "', name='" + getFirstName() + " " + getLastName() +
                "', faculty='" + faculty + "', department='" + department +
                "', status=" + status + "}";
    }
}
