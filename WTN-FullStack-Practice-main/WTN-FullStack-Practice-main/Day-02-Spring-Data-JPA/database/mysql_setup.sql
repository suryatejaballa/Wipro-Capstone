-- Day-02: Spring Data JPA - MySQL Setup & Verification Script
CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

CREATE TABLE IF NOT EXISTS students (
    student_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    marks DOUBLE NOT NULL
);

INSERT INTO students (student_name, department, email, marks) VALUES
('Raghavendra', 'CSE', 'raghavendra@example.edu', 92.0),
('Ram', 'CSE', 'ram@example.edu', 88.0),
('Sita', 'ECE', 'sita@example.edu', 95.0),
('Laxman', 'IT', 'laxman@example.edu', 84.0),
('Roy', 'MECH', 'roy@example.edu', 79.0),
('Sunny', 'ECE', 'sunny@example.edu', 91.0);

-- Verification Queries
SELECT * FROM students;
SELECT * FROM students WHERE department = 'CSE';
SELECT * FROM students WHERE student_name = 'Raghavendra';
SELECT * FROM students WHERE marks > 88.0;
