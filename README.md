# Auspify Technologies - Java Developer Internship Program

**4-Week Practical Learning Program**  
Repository containing solutions for the required 4 tasks adhering to all PDF guidelines and task workflows.

---

## 📁 Repository Structure

```text
├── Task1_StudentManagementSystem/
│   ├── src/task1/
│   │   ├── Student.java
│   │   └── StudentManagementSystem.java
│   └── README.md
│
├── Task2_NumberGuessingGame/
│   ├── src/task2/
│   │   └── NumberGuessingGame.java
│   └── README.md
│
├── Task4_BankManagementSystem/
│   ├── src/task4/
│   │   ├── Transaction.java
│   │   ├── Account.java
│   │   └── BankManagementSystem.java
│   └── README.md
│
├── Task6_OnlineQuizApplication/
│   ├── src/task6/
│   │   ├── Question.java
│   │   ├── Quiz.java
│   │   └── OnlineQuizApplication.java
│   └── README.md
│
├── bin/                          # Compiled class files
├── build.bat                     # Script to compile all tasks
└── README.md                     # Main internship documentation
```

---

## 🚀 Tasks Overview & Workflow Adherence

### 📘 Task 1: Student Management System (Easy)
- **Description:** Java console-based application to manage student records.
- **Workflow Accomplished:**
  - `Step 1`: Created `Student` class with attributes (`id`, `name`, `marks`).
  - `Step 2`: Implemented functionality to insert new student records.
  - `Step 3`: Formatted table view displaying all student details and grade evaluations.
  - `Step 4`: Implemented searching of student records by unique ID.
  - `Step 5`: Stored and managed all student records dynamically using `ArrayList<Student>`.
- **Run Command:**
  ```bash
  java -cp bin task1.StudentManagementSystem
  ```

---

### 🎲 Task 2: Number Guessing Game (Easy)
- **Description:** Interactive console game using Java utilities and logic building.
- **Workflow Accomplished:**
  - `Step 1`: Generated random secret numbers using `java.util.Random`.
  - `Step 2`: Captured user inputs for guessing with validation.
  - `Step 3`: Provided real-time dynamic hints (*Higher* / *Lower*).
  - `Step 4`: Counted number of attempts with attempt limits and remaining countdown.
  - `Step 5`: Displayed final win/loss outcomes, rounds won, and best score across rounds.
- **Run Command:**
  ```bash
  java -cp bin task2.NumberGuessingGame
  ```

---

### 🏦 Task 4: Bank Management System (Medium)
- **Description:** Banking system for managing customer accounts, transactions, and audit ledgers.
- **Workflow Accomplished:**
  - `Step 1`: Created `Account` class (`accountNumber`, `accountHolderName`, `balance`, `accountType`).
  - `Step 2`: Implemented deposit, withdrawal, and inter-account funds transfer logic.
  - `Step 3`: Displayed formatted account details and balances.
  - `Step 4`: Validated all transactions (overdraft prevention, non-zero positive amounts, invalid account checks).
  - `Step 5`: Maintained an immutable, timestamped ledger of transaction history (`Transaction` class).
- **Run Command:**
  ```bash
  java -cp bin task4.BankManagementSystem
  ```

---

### 🎓 Task 6: Online Quiz Application (Advanced)
- **Description:** Java-based MCQ quiz system with real-time scoring and result evaluation.
- **Workflow Accomplished:**
  - `Step 1`: Created `Question` and `Quiz` structures encapsulating prompt, options, answer key, and rationales.
  - `Step 2`: Displayed multiple-choice questions with choices [A] to [D].
  - `Step 3`: Captured and validated user selections.
  - `Step 4`: Calculated score, percentage, and performance rating bands.
  - `Step 5`: Displayed final scorecard with post-quiz question-by-question review and explanations. Includes support for custom quiz authoring.
- **Run Command:**
  ```bash
  java -cp bin task6.OnlineQuizApplication
  ```

---

## 🛠️ Compilation & Execution Guide

### 1. Compile Everything at Once
You can double-click or run `build.bat`, or execute via terminal:
```powershell
javac -d bin Task1_StudentManagementSystem/src/task1/*.java Task2_NumberGuessingGame/src/task2/*.java Task4_BankManagementSystem/src/task4/*.java Task6_OnlineQuizApplication/src/task6/*.java
```

### 2. Run Any Task
- **Run Task 1:** `java -cp bin task1.StudentManagementSystem`
- **Run Task 2:** `java -cp bin task2.NumberGuessingGame`
- **Run Task 4:** `java -cp bin task4.BankManagementSystem`
- **Run Task 6:** `java -cp bin task6.OnlineQuizApplication`

---

## 📋 Evaluation Criteria Compliance
- **Task Completion:** All requirements and steps for Tasks 1, 2, 4, and 6 are completed.
- **Code Quality:** Clean OOP architecture, modular classes, proper encapsulation, descriptive naming conventions, and inline documentation.
- **User Interface Design:** Clean ASCII borders, tables, menus, and user-friendly prompts with error handling.
- **Creativity & Implementation:** Added features such as grades in Task 1, difficulty levels in Task 2, transfer functionality in Task 4, and review mode / custom quiz authoring in Task 6.
