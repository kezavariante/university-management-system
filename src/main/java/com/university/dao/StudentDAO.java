package com.university.dao;

import com.university.config.DatabaseConnection;
import com.university.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public long addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (student_number, first_name, last_name, age, gender, faculty, department, status, student_type) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, student.getStudentNumber());
            statement.setString(2, student.getFirstName());
            statement.setString(3, student.getLastName());
            statement.setInt(4, student.getAge());
            statement.setString(5, student.getGender());
            statement.setString(6, student.getFaculty());
            statement.setString(7, student.getDepartment());
            statement.setString(8, student.getStatus().name());
            statement.setString(9, student instanceof GraduateStudent ? "GRADUATE" : "UNDERGRADUATE");

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    long generatedId = result.getLong("id");
                    student.setId(generatedId);
                    return generatedId;
                }
            }
        }
        throw new SQLException("Student was not inserted");
    }

    public List<Student> getAllStudents() throws SQLException {
        String sql = "SELECT * FROM students ORDER BY id";
        List<Student> students = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) students.add(mapStudent(result));
        }
        return students;
    }

    public boolean deleteStudent(long id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            return statement.executeUpdate() > 0;
        }
    }

    private Student mapStudent(ResultSet result) throws SQLException {
        long id = result.getLong("id");
        String first = result.getString("first_name");
        String last = result.getString("last_name");
        int age = result.getInt("age");
        String gender = result.getString("gender");
        String number = result.getString("student_number");
        String faculty = result.getString("faculty");
        String department = result.getString("department");
        StudentStatus status = StudentStatus.valueOf(result.getString("status"));

        if ("GRADUATE".equals(result.getString("student_type")))
            return new GraduateStudent(id, first, last, age, gender, number, faculty, department, status);
        return new UndergraduateStudent(id, first, last, age, gender, number, faculty, department, status);
    }
}
