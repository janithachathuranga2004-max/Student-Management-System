-- Student Management System database
CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    phone VARCHAR(20),
    course VARCHAR(100) NOT NULL
);

-- Optional sample records
INSERT INTO students (full_name, email, phone, course) VALUES
('Amal Perera', 'amal@example.com', '0771234567', 'BICT'),
('Nimali Silva', 'nimali@example.com', '0719876543', 'Computer Science');
