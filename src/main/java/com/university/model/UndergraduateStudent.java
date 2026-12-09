package com.university.model;

public class UndergraduateStudent extends Student {
    public UndergraduateStudent(long id, String firstName, String lastName, int age, String gender,
                                String studentNumber, String faculty, String department, StudentStatus status) {
        super(id, firstName, lastName, age, gender, studentNumber, faculty, department, status);
    }

    @Override
    public double calculateGPA() {
        double average = super.calculateGPA();
        return Math.round((average / 100.0 * 4.0) * 100.0) / 100.0;
    }
}
