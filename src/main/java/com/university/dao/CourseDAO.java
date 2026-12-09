package com.university.dao;

import com.university.config.DatabaseConnection;
import com.university.model.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    public long addCourse(Course course) throws SQLException {
        String sql = "INSERT INTO courses (course_code, title, credits) VALUES (?, ?, ?) RETURNING id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, course.getCourseCode());
            statement.setString(2, course.getTitle());
            statement.setInt(3, course.getCredits());
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    long id = result.getLong("id");
                    course.setId(id);
                    return id;
                }
            }
        }
        throw new SQLException("Course was not inserted");
    }

    public List<Course> getAllCourses() throws SQLException {
        String sql = "SELECT id, course_code, title, credits FROM courses ORDER BY course_code";
        List<Course> courses = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                courses.add(new Course(result.getLong("id"), result.getString("course_code"),
                        result.getString("title"), result.getInt("credits"), null));
            }
        }
        return courses;
    }
}
