package com.university.dao;

import com.university.config.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {
    public boolean enrollStudent(long studentId, long courseId) throws SQLException {
        String sql = "INSERT INTO enrollments (student_id, course_id) VALUES (?, ?) ON CONFLICT DO NOTHING";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, studentId);
            statement.setLong(2, courseId);
            return statement.executeUpdate() > 0;
        }
    }

    public boolean updateGrade(long studentId, long courseId, double grade) throws SQLException {
        if (grade < 0 || grade > 100) throw new IllegalArgumentException("Grade must be from 0 to 100");
        String sql = "UPDATE enrollments SET grade_percentage = ? WHERE student_id = ? AND course_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, grade);
            statement.setLong(2, studentId);
            statement.setLong(3, courseId);
            return statement.executeUpdate() > 0;
        }
    }

    public List<String> getCoursesForStudent(long studentId) throws SQLException {
        String sql = "SELECT c.course_code, c.title, c.credits, e.grade_percentage " +
                "FROM enrollments e JOIN courses c ON c.id = e.course_id " +
                "WHERE e.student_id = ? ORDER BY c.course_code";
        List<String> rows = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, studentId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    Object grade = result.getObject("grade_percentage");
                    rows.add(result.getString("course_code") + " - " + result.getString("title") +
                            " (" + result.getInt("credits") + " credits), grade: " +
                            (grade == null ? "not graded" : grade));
                }
            }
        }
        return rows;
    }

    public List<String> getStudentsWithCourses() throws SQLException {
        String sql = "SELECT s.id, s.student_number, s.first_name, s.last_name, c.course_code, c.title " +
                "FROM students s LEFT JOIN enrollments e ON e.student_id = s.id " +
                "LEFT JOIN courses c ON c.id = e.course_id ORDER BY s.id, c.course_code";
        List<String> rows = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                String code = result.getString("course_code");
                rows.add("Student #" + result.getLong("id") + " [" + result.getString("student_number") +
                        "] " + result.getString("first_name") + " " + result.getString("last_name") +
                        " | Course: " + (code == null ? "No courses enrolled" : code + " - " + result.getString("title")));
            }
        }
        return rows;
    }
}
