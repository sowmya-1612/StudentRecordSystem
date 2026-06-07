# Student Record Management System

A full-stack desktop application built with Core Java and Swing
for managing student records with complete CRUD operations.

## Tech Stack
- Java 17 (Core Java + Swing)
- MySQL 8.0
- JDBC (mysql-connector-j)
- IntelliJ IDEA

## Features
- Login screen with role-based access (Admin / Student)
- Admin: Add, Edit, Delete, Export students
- Student: Read-only view of records
- CSV export of student data
- Input validation on all forms
- Normalised MySQL schema with 5 tables
- Design patterns: Singleton, Factory

## Database Schema
5 tables: users, students, courses, grades, attendance
Foreign keys with ON DELETE CASCADE for data integrity.

## Setup Instructions
1. Install MySQL 8 and create the database:
   Run `schema.sql` in MySQL Workbench
2. Clone this repository
3. Create `src/db.properties` with your credentials:
   db.url=jdbc:mysql://localhost:3306/student_db
   db.username=root
   db.password=YOUR_PASSWORD
4. Add mysql-connector-j JAR to project libraries
5. Run `Main.java`

## Login Credentials (demo)
| Role    | Username | Password   |
|---------|----------|------------|
| Admin   | admin    | admin123   |
| Student | sowmya   | sowmya123  |