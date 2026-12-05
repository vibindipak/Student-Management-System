CREATE DATABASE student_management;

USE student_management;

CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT,
    gender VARCHAR(10),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    department VARCHAR(50),
    course VARCHAR(50)
);

INSERT INTO students
(name, age, gender, email, phone, department, course)
VALUES
('Arun', 21, 'Male', 'arun@gmail.com', '9876543210', 'CSE', 'Java'),
('Priya', 22, 'Female', 'priya@gmail.com', '9876543211', 'IT', 'Python'),
('Karthik', 20, 'Male', 'karthik@gmail.com', '9876543212', 'ECE', 'Java');

SELECT * FROM students;

SHOW DATABASES;

DESCRIBE students;

SELECT COUNT(*) FROM students;

