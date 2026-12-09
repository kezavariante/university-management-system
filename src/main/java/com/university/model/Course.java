package com.university.model;

import java.util.LinkedHashSet;
import java.util.Set;

public class Course {
    private long id;
    private String courseCode;
    private String title;
    private int credits;
    private Instructor instructor;
    private final Set<Student> enrolledStudents = new LinkedHashSet<>();

    public Course(long id, String courseCode, String title, int credits, Instructor instructor) {
        this.id = id;
        setCourseCode(courseCode);
        setTitle(title);
        setCredits(credits);
        this.instructor = instructor;
    }

    public long getId() { return id; }
    public void setId(long id) {
        if (id < 0) throw new IllegalArgumentException("ID cannot be negative");
        this.id = id;
    }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Course code is required");
        courseCode = value.trim().toUpperCase();
    }

    public String getTitle() { return title; }
    public void setTitle(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Course title is required");
        title = value.trim();
    }

    public int getCredits() { return credits; }
    public void setCredits(int credits) {
        if (credits <= 0) throw new IllegalArgumentException("Credits must be positive");
        this.credits = credits;
    }

    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }

    public Set<Student> getEnrolledStudents() { return new LinkedHashSet<>(enrolledStudents); }
    public void enrollStudent(Student student) {
        if (student == null) throw new IllegalArgumentException("Student cannot be null");
        enrolledStudents.add(student);
    }

    @Override
    public String toString() {
        return "Course{id=" + id + ", code='" + courseCode + "', title='" + title +
                "', credits=" + credits + "}";
    }
}
