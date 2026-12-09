# University Management System — Java BE Phase 1

A Java console application demonstrating OOP, collections, JDBC, PostgreSQL, DAO, CRUD, prepared statements, and JOIN queries.

## Requirements
- JDK 21
- Maven
- PostgreSQL

## Database setup
Create a database named `university_db`, then execute `database/schema.sql` inside it.

## Connection configuration
The application reads:
- `DB_URL` (default `jdbc:postgresql://localhost:5432/university_db`)
- `DB_USER` (default `postgres`)
- `DB_PASSWORD` (default `postgres`)

Set these as environment variables in IntelliJ or change the defaults in `DatabaseConnection.java`. Do not commit real passwords.

## Run
Open this folder in IntelliJ as a Maven project, reload Maven, then run `com.university.Main`.
Or use:
```bash
mvn clean compile
mvn exec:java
```

## Features
- Add/list/delete students
- Add/list courses
- Enroll students in courses
- View students and their courses through SQL JOIN
- `Person` → `Student` → `UndergraduateStudent` / `GraduateStudent`
- `Instructor` extends `Person`
- Polymorphic GPA calculation
- `List`, `Set`, and `Map` collection examples
- DAO classes and PreparedStatements

## Student Management

The system supports updating student information, including personal details, faculty, department, and student status.

Student records can be assigned an ACTIVE, SUSPENDED, or GRADUATED status.

Student records can be reviewed and updated by authorized university staff.