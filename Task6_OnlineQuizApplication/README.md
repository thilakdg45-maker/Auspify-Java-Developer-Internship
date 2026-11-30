# Task 6: Online Quiz Application (Advanced)

## Overview
A console-based Multiple Choice Question (MCQ) quiz application engineered in Java. Features custom quiz authoring, answer capture, automatic score computation, detailed feedback explanations, and performance categorization.

## Features
- **Question & Answer Representation:** Robust `Question` class encapsulating prompt, options, answer key, and educational explanation.
- **Interactive MCQ Delivery:** Formatted question presentation (A, B, C, D) with input validation.
- **Score Calculation & Evaluation:** Real-time scoring, percentage calculation, and grade bands (Outstanding, Very Good, Satisfactory, Needs Improvement).
- **Comprehensive Review Mode:** Question-by-question post-quiz audit contrasting player responses against correct answers with rationales.
- **Custom Quiz Builder:** Dynamic tool allowing users to design custom quizzes on any topic with custom question counts.

## Task Workflow Compliance
- **Step 1:** Created Question and Answer structure (`Question.java`).
- **Step 2:** Displayed formatted multiple-choice questions.
- **Step 3:** Captured and validated user selections.
- **Step 4:** Calculated aggregate and percentage scores.
- **Step 5:** Displayed final scorecard with evaluation feedback.

## How to Compile and Run

From the root directory or inside `Task6_OnlineQuizApplication`:
```bash
# Compilation
javac src/task6/*.java -d bin

# Execution
java -cp bin task6.OnlineQuizApplication
```
