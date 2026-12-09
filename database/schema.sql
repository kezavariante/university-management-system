CREATE TABLE IF NOT EXISTS instructors (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(80) NOT NULL,
    last_name VARCHAR(80) NOT NULL,
    age INTEGER NOT NULL CHECK (age >= 18),
    gender VARCHAR(1) NOT NULL CHECK (gender IN ('M', 'F')),
    title VARCHAR(80) NOT NULL,
    department VARCHAR(120) NOT NULL
);

CREATE TABLE IF NOT EXISTS students (
    id BIGSERIAL PRIMARY KEY,
    student_number VARCHAR(40) NOT NULL UNIQUE,
    first_name VARCHAR(80) NOT NULL,
    last_name VARCHAR(80) NOT NULL,
    age INTEGER NOT NULL CHECK (age >= 18),
    gender VARCHAR(1) NOT NULL CHECK (gender IN ('M', 'F')),
    faculty VARCHAR(120) NOT NULL,
    department VARCHAR(120) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE'
      CHECK (status IN ('ACTIVE', 'SUSPENDED', 'GRADUATED')),
    student_type VARCHAR(20) NOT NULL
      CHECK (student_type IN ('UNDERGRADUATE', 'GRADUATE'))
);

CREATE TABLE IF NOT EXISTS courses (
    id BIGSERIAL PRIMARY KEY,
    course_code VARCHAR(30) NOT NULL UNIQUE,
    title VARCHAR(150) NOT NULL,
    credits INTEGER NOT NULL CHECK (credits > 0),
    instructor_id BIGINT REFERENCES instructors(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS enrollments (
    student_id BIGINT NOT NULL REFERENCES students(id) ON DELETE CASCADE,
    course_id BIGINT NOT NULL REFERENCES courses(id) ON DELETE CASCADE,
    grade_percentage NUMERIC(5,2) CHECK (grade_percentage BETWEEN 0 AND 100),
    enrolled_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (student_id, course_id)
);
