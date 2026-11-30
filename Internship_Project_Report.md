# AUSPIFY TECHNOLOGIES
## JAVA DEVELOPER INTERNSHIP PROGRAM
### 4-WEEK PRACTICAL LEARNING PROGRAM

---

# COMPREHENSIVE INTERNSHIP PROJECT REPORT
**Tasks Completed:** Task 1, Task 2, Task 4, and Task 6  
**Intern Name:** Thilak D G  
**Domain:** Java Development, OOP & Collections  
**Submission Date:** November 30, 2026  
**GitHub Repository:** [https://github.com/thilakdg45-maker/Auspify-Java-Developer-Internship](https://github.com/thilakdg45-maker/Auspify-Java-Developer-Internship)  

---

## TABLE OF CONTENTS
1. [Executive Summary](#1-executive-summary)
2. [About Auspify Technologies](#2-about-auspify-technologies)
3. [Internship Overview & Objectives](#3-internship-overview--objectives)
4. [Task 1: Student Management System (Easy)](#4-task-1-student-management-system-easy)
   - 4.1 Problem Statement & Objectives
   - 4.2 System Design & Architecture
   - 4.3 Task Workflow Steps (1 to 5)
   - 4.4 Implementation Details & Code Structure
   - 4.5 Execution & Output Verification
5. [Task 2: Number Guessing Game (Easy)](#5-task-2-number-guessing-game-easy)
   - 5.1 Problem Statement & Objectives
   - 5.2 Game Logic & Algorithmic Design
   - 5.3 Task Workflow Steps (1 to 5)
   - 5.4 Implementation Details & Code Structure
   - 5.5 Execution & Output Verification
6. [Task 4: Bank Management System (Medium)](#6-task-4-bank-management-system-medium)
   - 6.1 Problem Statement & Objectives
   - 6.2 Financial Ledger Design & Domain Model
   - 6.3 Task Workflow Steps (1 to 5)
   - 6.4 Implementation Details & Security/Validation
   - 6.5 Execution & Output Verification
7. [Task 6: Online Quiz Application (Advanced)](#7-task-6-online-quiz-application-advanced)
   - 7.1 Problem Statement & Objectives
   - 7.2 System Design & Data Structures
   - 7.3 Task Workflow Steps (1 to 5)
   - 7.4 Implementation Details & Scoring Logic
   - 7.5 Execution & Output Verification
8. [Technical Competencies & Engineering Principles](#8-technical-competencies--engineering-principles)
9. [Project Submission & Evaluation Compliance](#9-project-submission--evaluation-compliance)
10. [Conclusion](#10-conclusion)

---

## 1. EXECUTIVE SUMMARY

This report documents the design, architecture, implementation, and verification of four practical software projects developed as part of the **Auspify Technologies Java Developer Internship Program**. 

The internship required participants to select and complete at least **4 out of 6** defined practical tasks spanning varying levels of technical complexity (Easy, Medium, Advanced). To maximize learning outcomes and demonstrate comprehensive proficiency across Object-Oriented Programming (OOP), Data Structures, Collections Framework, and algorithmic logic building, the following four tasks were selected and executed:
1. **Task 1 (Easy):** Student Management System
2. **Task 2 (Easy):** Number Guessing Game
3. **Task 4 (Medium):** Bank Management System
4. **Task 6 (Advanced):** Online Quiz Application

All projects were implemented in modern Java (Java SE 24) with modular architectures, defensive programming patterns, clean user interface presentation, and comprehensive audit trails. The source code, build scripts, and verification artifacts have been version-controlled and published to GitHub.

---

## 2. ABOUT AUSPIFY TECHNOLOGIES

**Auspify Technologies** is a premier technology and training platform dedicated to helping students and aspiring software engineers build industry-ready technical skills through immersive internships and project-based learning.

### Core Philosophy:
$$\text{Learn} \bullet \text{Build} \bullet \text{Grow}$$

Auspify bridges the academic-industry gap by delivering real-world project exposure, fostering hands-on software development habits, promoting code craftsmanship, and reinforcing professional delivery standards.

---

## 3. INTERNSHIP OVERVIEW & OBJECTIVES

### Program Highlights:
- **Duration:** 4-Week Intensive Practical Program
- **Delivery Model:** Project-Based Learning & Practical Implementation
- **Focus Areas:** Core Java, Object-Oriented Principles, Collections Framework, Algorithmic Thinking, Defensive Validation, and Git Collaboration.

### Key Evaluation Parameters:
- **Task Completion:** Strict fulfillment of all defined workflow steps.
- **Code Quality:** Proper encapsulation, adherence to clean coding principles, and modular design.
- **User Interface Design:** Clean terminal layouts with ASCII borders, tables, and intuitive navigation.
- **Creativity & Implementation:** Added bonus features including grade calculation, difficulty tiers, fund transfers, and quiz reviews.
- **Professional Presentation:** Clear documentation, organized folder hierarchies, and version control.

---

## 4. TASK 1: STUDENT MANAGEMENT SYSTEM (EASY)

### 4.1 Problem Statement & Objectives
The objective of Task 1 is to develop an interactive console-based Java application to manage student records dynamically. The system allows academic administrators to register students, view class rosters, evaluate performance grades, and query students by their identification numbers.

### 4.2 System Design & Architecture
- **Class Model:**
  - `Student`: Encapsulates student attributes (`id`, `name`, `marks`), providing getter/setter methods, calculated grading criteria, and formatted table string representations.
  - `StudentManagementSystem`: Controller class providing interactive menu routing, input validation loops, and collections management.
- **Data Structure:** Java Collections Framework `java.util.ArrayList<Student>`.

### 4.3 Task Workflow Steps
1. **Step 1 - Student Class:** Defined private fields (`id: int`, `name: String`, `marks: double`), constructor, getters, and automatic letter grade deduction ($A+, A, B, C, D, F$).
2. **Step 2 - Insert Records:** Implemented validation preventing negative marks ($> 100$ or $< 0$), non-numeric input, and duplicate IDs.
3. **Step 3 - Display Details:** Structured ASCII tabular display showing IDs, Student Names, Raw Marks, and Assigned Grades.
4. **Step 4 - Search Student:** Implemented search routine returning targeted student profile or friendly error feedback.
5. **Step 5 - ArrayList Storage:** Employs dynamic `ArrayList` providing $O(1)$ amortized insertion and flexible record management.

### 4.4 Code Structure
```text
Task1_StudentManagementSystem/
├── src/task1/
│   ├── Student.java
│   └── StudentManagementSystem.java
└── README.md
```

### 4.5 Execution & Verification
- Sample execution verifies record insertion for ID 104 (*David Miller*, 95.0 marks), roster display with automatic grade assignment ($A+$), and lookup verification.
- Output screenshots saved in `Screenshots/task_1_output_screenshots/`.

---

## 5. TASK 2: NUMBER GUESSING GAME (EASY)

### 5.1 Problem Statement & Objectives
The goal of Task 2 is to create an interactive console game that challenges the user to deduce a pseudo-randomly generated secret number within an allotted number of attempts, testing loops, conditions, user feedback mechanisms, and score tracking.

### 5.2 Game Logic & Algorithmic Design
- Employs binary search hints: on each guess $g$ against target $T$:
  - If $g > T \implies$ display *"Too High! Think Lower."*
  - If $g < T \implies$ display *"Too Low! Think Higher."*
  - If $g = T \implies$ trigger winning celebration, calculate attempt efficiency, and update high score.
- **Difficulty Tiers:**
  - Easy: Range 1–50 (10 Attempts)
  - Medium: Range 1–100 (7 Attempts)
  - Hard: Range 1–200 (7 Attempts)

### 5.3 Task Workflow Steps
1. **Step 1 - Random Generation:** Utilizes `java.util.Random.nextInt(maxRange) + 1`.
2. **Step 2 - User Guessing Input:** Safe integer input handling ensuring inputs remain within boundaries.
3. **Step 3 - Directional Hints:** Immediate higher/lower guidance accompanied by attempts-remaining countdown.
4. **Step 4 - Attempt Counter:** Tracks total guesses used within the round.
5. **Step 5 - Display Results:** Generates win/loss reports, tracks best round score, and supports multi-round replay.

### 5.4 Code Structure
```text
Task2_NumberGuessingGame/
├── src/task2/
│   └── NumberGuessingGame.java
└── README.md
```

### 5.5 Execution & Verification
- Test runs confirm difficulty configuration, real-time hint output, and aggregate game summary statistics.
- Output screenshots saved in `Screenshots/task_2_output_screenshots/`.

---

## 6. TASK 4: BANK MANAGEMENT SYSTEM (MEDIUM)

### 6.1 Problem Statement & Objectives
Task 4 entails designing a robust, secure console banking platform capable of opening customer bank accounts, validating transactions, processing cash deposits and withdrawals, conducting inter-account transfers, and preserving an immutable audit statement.

### 6.2 Financial Ledger Design & Domain Model
- **Entities:**
  - `Transaction`: Encapsulates transaction timestamp (`yyyy-MM-dd HH:mm:ss`), transaction type (`DEPOSIT`, `WITHDRAWAL`, `TRANSFER_IN`, `TRANSFER_OUT`), transactional amount, post-transaction balance, and remarks.
  - `Account`: Models customer banking details (`accountNumber`, `accountHolderName`, `accountType`, `balance`), hosting transaction logic and a private list of `Transaction` entries.
  - `BankManagementSystem`: Core application controller managing accounts via `HashMap<String, Account>` for $O(1)$ account lookup.

### 6.3 Task Workflow Steps
1. **Step 1 - Account Class:** Initialized account entities with auto-generated account numbers (`ACC-1001`, `ACC-1002`, etc.) and opening deposit recording.
2. **Step 2 - Deposit & Withdrawal:** Implemented atomic balance update methods with transaction logging.
3. **Step 3 - Show Account Details:** Clean account dashboard detailing account type, balance, and transaction count.
4. **Step 4 - Validate Transactions:** Rejects zero or negative amounts, prevents overdraft, and validates sender/receiver validity.
5. **Step 5 - Maintain History:** Every balance modification triggers a `Transaction` log, viewable in a formal bank statement.

### 6.4 Code Structure
```text
Task4_BankManagementSystem/
├── src/task4/
│   ├── Transaction.java
│   ├── Account.java
│   └── BankManagementSystem.java
└── README.md
```

### 6.5 Execution & Verification
- Tested account creation (`ACC-1003` for *Alice Wonderland*), cash deposit (\$500.00), cash withdrawal (\$200.00), fund transfer (\$300.00 to `ACC-1001`), and printed the multi-line statement.
- Output screenshots saved in `Screenshots/task_4_output_screenshots/`.

---

## 7. TASK 6: ONLINE QUIZ APPLICATION (ADVANCED)

### 7.1 Problem Statement & Objectives
Task 6 involves architecting a modular multiple-choice quiz engine in Java capable of administering timed or untimed examinations, evaluating answers in real-time, calculating score metrics, providing categorized performance feedback, and enabling custom quiz authoring.

### 7.2 System Design & Data Structures
- **Entities:**
  - `Question`: Encapsulates question text, four options ($A, B, C, D$), correct option index, and an educational explanation/rationale.
  - `Quiz`: Aggregates questions under a title and category (e.g. *Java & OOP Master Quiz*, *Data Structures & Algorithms*).
  - `OnlineQuizApplication`: Console engine handling question delivery, user selection parsing, scoring, evaluation, and dynamic quiz authoring.

### 7.3 Task Workflow Steps
1. **Step 1 - Question & Answer Structure:** Created data class `Question.java` with options list and rationale.
2. **Step 2 - Display Multiple Choice:** Formats questions with clean letter choices `[A]`, `[B]`, `[C]`, `[D]`.
3. **Step 3 - Capture User Answers:** Accepts uppercase and lowercase letters ($A$–$D$), rejecting invalid inputs.
4. **Step 4 - Calculate Score:** Computes total correct, incorrect, percentage, and assigns letter grades.
5. **Step 5 - Show Final Result:** Delivers an evaluation scorecard followed by a comprehensive post-quiz audit contrasting the user's answer against the correct answer with full explanations.

### 7.4 Code Structure
```text
Task6_OnlineQuizApplication/
├── src/task6/
│   ├── Question.java
│   ├── Quiz.java
│   └── OnlineQuizApplication.java
└── README.md
```

### 7.5 Execution & Verification
- Completed verification on the preloaded 5-question Java OOP Quiz achieving 100% accuracy, verifying score calculations, performance categorization (*A+ Outstanding*), and detailed question explanation reviews.
- Output screenshots saved in `Screenshots/task_6_output_screenshots/`.

---

## 8. TECHNICAL COMPETENCIES & ENGINEERING PRINCIPLES

Throughout this internship, several industry-standard software engineering practices were applied:
1. **Object-Oriented Design (OOD):**
   - High cohesion and loose coupling across models and controller classes.
   - Encapsulation using `private` fields with controlled getters/setters.
2. **Data Validation & Defensive Programming:**
   - Robust `Scanner` wrappers preventing application crashes upon non-numeric input.
   - Domain-level constraints (overdraft limits, unique primary IDs, grade boundary limits).
3. **Collections Framework & Data Structures:**
   - Sequential indexing with `ArrayList`.
   - Key-value mapping with `HashMap` for constant-time $O(1)$ lookups.
4. **Build & Release Automation:**
   - Windows batch scripts (`build.bat`, `run_task*.bat`) providing single-click compilation and execution.
   - Configured `.gitignore` ensuring build binaries (`bin/`, `*.class`) remain separated from source control.

---

## 9. PROJECT SUBMISSION & EVALUATION COMPLIANCE

In strict adherence to Page 12 of the Auspify Internship Program Guidelines:

| Submission Parameter | Delivery Status | Details |
| :--- | :---: | :--- |
| **Project Source Code** | **Completed** | Full source code for Tasks 1, 2, 4, and 6 in structured folders |
| **Screenshots of Completed Tasks** | **Completed** | Output captures organized under `Screenshots/` directory |
| **GitHub Repository Link** | **Completed** | [thilakdg45-maker/Auspify-Java-Developer-Internship](https://github.com/thilakdg45-maker/Auspify-Java-Developer-Internship) |
| **Presentation Deck (PPT)** | **Completed** | `Auspify_Java_Internship_Presentation.pptx` (12 Widescreen Slides) |
| **Comprehensive Report** | **Completed** | `Internship_Project_Report.md`, `.docx`, and `.pdf` |

---

## 10. CONCLUSION

The completion of Tasks 1, 2, 4, and 6 fulfills all mandatory requirements of the **Auspify Technologies Java Developer Internship Program**. The projects demonstrate a solid grasp of Core Java, Object-Oriented Programming, data structures, transactional integrity, and console user interface design.

This internship provided valuable practical experience in transforming theoretical concepts into production-grade software solutions while upholding clean code and professional project delivery standards.
