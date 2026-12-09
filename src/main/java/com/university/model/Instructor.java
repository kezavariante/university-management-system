package com.university.model;

import java.util.LinkedHashSet;
import java.util.Set;

public class Instructor extends Person {
    private String title;
    private String department;
    private final Set<Course> assignedCourses = new LinkedHashSet<>();

    public Instructor(long id, String firstName, String lastName, int age, String gender,
                      String title, String department) {
        super(id, firstName, lastName, age, gender);
        setTitle(title);
        setDepartment(department);
    }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title is required");
        this.title = title.trim();
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) {
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department is required");
        this.department = department.trim();
    }

    public Set<Course> getAssignedCourses() { return new LinkedHashSet<>(assignedCourses); }
    public void assignCourse(Course course) {
        if (course == null) throw new IllegalArgumentException("Course cannot be null");
        assignedCourses.add(course);
    }

    @Override
    public String toString() {
        return "Instructor{id=" + getId() + ", name='" + getFirstName() + " " +
                getLastName() + "', title='" + title + "', department='" + department + "'}";
    }
}
