package com.university.model;

public class GraduateStudent extends Student {
    public GraduateStudent(long id, String firstName, String lastName, int age, String gender,
                           String studentNumber, String faculty, String department, StudentStatus status) {
        super(id, firstName, lastName, age, gender, studentNumber, faculty, department, status);
    }

    @Override
    public double calculateGPA() {
        if (getGrades().isEmpty()) return 0.0;
        double total = 0.0;
        for (double grade : getGrades()) {
            double points;
            if (grade >= 85) points = 4.0;
            else if (grade >= 75) points = 3.5;
            else if (grade >= 65) points = 3.0;
            else if (grade >= 60) points = 2.5;
            else points = 0.0;
            total += points;
        }
        return Math.round((total / getGrades().size()) * 100.0) / 100.0;
    }
}
