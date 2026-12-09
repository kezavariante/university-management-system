package com.university;

import com.university.dao.CourseDAO;
import com.university.dao.EnrollmentDAO;
import com.university.dao.StudentDAO;
import com.university.model.*;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();
    private static final CourseDAO courseDAO = new CourseDAO();
    private static final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("=== UNIVERSITY MANAGEMENT SYSTEM ===");

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> addStudent();
                    case "2" -> listStudents();
                    case "3" -> deleteStudent();
                    case "4" -> addCourse();
                    case "5" -> listCourses();
                    case "6" -> enrollStudent();
                    case "7" -> viewStudentsWithCourses();
                    case "8" -> running = false;
                    default -> System.out.println("Please choose a valid menu option.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
        scanner.close();
        System.out.println("Goodbye.");
    }

    private static void printMenu() {
        System.out.println("\n1. Add student");
        System.out.println("2. List students");
        System.out.println("3. Delete student");
        System.out.println("4. Add course");
        System.out.println("5. List courses");
        System.out.println("6. Enroll student in course");
        System.out.println("7. View students with enrolled courses");
        System.out.println("8. Exit");
        System.out.print("Choose: ");
    }

    private static void addStudent() throws SQLException {
        String first = readText("First name: ");
        String last = readText("Last name: ");
        int age = Integer.parseInt(readText("Age: "));
        String gender = readText("Gender (M/F): ");
        String number = readText("Student number: ");
        String faculty = readText("Faculty: ");
        String department = readText("Department: ");
        String type = readText("Type (1 Undergraduate / 2 Graduate): ");

        Student student;
        if ("1".equals(type)) {
            student = new UndergraduateStudent(0, first, last, age, gender, number, faculty,
                    department, StudentStatus.ACTIVE);
        } else if ("2".equals(type)) {
            student = new GraduateStudent(0, first, last, age, gender, number, faculty,
                    department, StudentStatus.ACTIVE);
        } else {
            throw new IllegalArgumentException("Choose 1 or 2 for student type");
        }
        System.out.println("Student saved with database ID: " + studentDAO.addStudent(student));
    }

    private static void listStudents() throws SQLException {
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) System.out.println("No students found.");
        else students.forEach(System.out::println);
    }

    private static void deleteStudent() throws SQLException {
        long id = Long.parseLong(readText("Student database ID to delete: "));
        System.out.println(studentDAO.deleteStudent(id) ? "Student deleted." : "Student not found.");
    }

    private static void addCourse() throws SQLException {
        String code = readText("Course code: ");
        String title = readText("Course title: ");
        int credits = Integer.parseInt(readText("Credits: "));
        Course course = new Course(0, code, title, credits, null);
        System.out.println("Course saved with database ID: " + courseDAO.addCourse(course));
    }

    private static void listCourses() throws SQLException {
        List<Course> courses = courseDAO.getAllCourses();
        if (courses.isEmpty()) System.out.println("No courses found.");
        else courses.forEach(System.out::println);
    }

    private static void enrollStudent() throws SQLException {
        long studentId = Long.parseLong(readText("Student database ID: "));
        long courseId = Long.parseLong(readText("Course database ID: "));
        boolean added = enrollmentDAO.enrollStudent(studentId, courseId);
        System.out.println(added ? "Student enrolled." : "Enrollment already exists or IDs are invalid.");
    }

    private static void viewStudentsWithCourses() throws SQLException {
        List<String> rows = enrollmentDAO.getStudentsWithCourses();
        if (rows.isEmpty()) System.out.println("No students found.");
        else rows.forEach(System.out::println);
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
