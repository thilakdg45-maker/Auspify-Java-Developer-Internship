# Task 1: Student Management System (Easy)

## Overview
A console-based Java application developed to manage student records, applying Object-Oriented Programming (OOP) concepts and the Java Collections Framework (`ArrayList`).

## Features
- **Add Student Record:** Insert student ID, student name, and marks with input validation.
- **Display All Students:** Display records in a formatted table including calculated grades.
- **Search Student by ID:** Instant lookup of a student's profile by ID.
- **Delete Student Record:** Remove obsolete records safely.
- **Input Validation:** Gracefully handles non-numeric values and duplicate IDs.

## Task Workflow Compliance
- **Step 1:** Created `Student` class with attributes (`id`, `name`, `marks`).
- **Step 2:** Added functionality to insert student records.
- **Step 3:** Display all student details.
- **Step 4:** Search student by ID.
- **Step 5:** Stored data dynamically using `ArrayList<Student>`.

## How to Compile and Run

From the root directory or inside `Task1_StudentManagementSystem`:
```bash
# Compilation
javac src/task1/*.java -d bin

# Execution
java -cp bin task1.StudentManagementSystem
```
