# Task 2: Number Guessing Game (Easy)

## Overview
An interactive Java console game designed to test and sharpen logic building, loop structures, conditionals, and random number utilities.

## Features
- **Random Number Generation:** Uses `java.util.Random` to generate a secret target.
- **Difficulty Selection:** Choose between Easy (1–50), Medium (1–100), and Hard (1–200).
- **Interactive Hints:** Real-time feedback informing the player whether their guess is too high or too low.
- **Attempt Tracking & Limiting:** Enforces maximum allowed attempts with countdown.
- **Score & Round Statistics:** Tracks total rounds played, wins, losses, and best score across rounds.
- **Robust Input Handling:** Gracefully handles non-numeric values and out-of-bounds input.

## Task Workflow Compliance
- **Step 1:** Generated random number using `Random.nextInt()`.
- **Step 2:** User guess collected with `Scanner`.
- **Step 3:** Dynamic hints provided (higher / lower).
- **Step 4:** Attempt counter tracking each guess.
- **Step 5:** Displayed clear win/loss results and overall statistics.

## How to Compile and Run

From the root directory or inside `Task2_NumberGuessingGame`:
```bash
# Compilation
javac src/task2/*.java -d bin

# Execution
java -cp bin task2.NumberGuessingGame
```
