DROP DATABASE IF EXISTS student_db;
CREATE DATABASE student_db;
USE student_db;

-- TABLE 1: users (for login — admin or student)
CREATE TABLE users (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50)  NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role     ENUM('ADMIN', 'STUDENT') NOT NULL
);

-- TABLE 2: students (personal info)
CREATE TABLE students (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    user_id     INT UNIQUE,
    name        VARCHAR(100) NOT NULL,
    roll_number VARCHAR(20)  NOT NULL UNIQUE,
    email       VARCHAR(100),
    phone       VARCHAR(15),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- TABLE 3: courses
CREATE TABLE courses (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    course_code VARCHAR(20)  NOT NULL UNIQUE,
    credits     INT DEFAULT 3
);

-- TABLE 4: grades (links students to courses)
CREATE TABLE grades (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id  INT NOT NULL,
    marks      DOUBLE DEFAULT 0.0,
    grade      VARCHAR(5),
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (course_id)  REFERENCES courses(id)  ON DELETE CASCADE
);

-- TABLE 5: attendance
CREATE TABLE attendance (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    date       DATE NOT NULL,
    status     ENUM('PRESENT', 'ABSENT', 'LATE') NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE
);

-- Sample data
INSERT INTO users (username, password, role) VALUES
    ('admin',  'admin123',  'ADMIN'),
    ('ravi',   'ravi123',   'STUDENT'),
    ('priya',  'priya123',  'STUDENT');

INSERT INTO students (user_id, name, roll_number, email, phone) VALUES
    (2, 'Ravi Kumar',   'CS101', 'ravi@email.com',  '9876543210'),
    (3, 'Priya Sharma', 'CS102', 'priya@email.com', '9876543211');

INSERT INTO courses (course_name, course_code, credits) VALUES
    ('Java Programming', 'CS301', 4),
    ('Database Systems', 'CS302', 3);

INSERT INTO grades (student_id, course_id, marks, grade) VALUES
    (1, 1, 88.5, 'A'),
    (1, 2, 74.0, 'B'),
    (2, 1, 94.0, 'A+');

INSERT INTO attendance (student_id, date, status) VALUES
    (1, '2024-01-15', 'PRESENT'),
    (1, '2024-01-16', 'ABSENT'),
    (2, '2024-01-15', 'PRESENT');