# Task 4: Bank Management System (Medium)

## Overview
A banking system console application for managing customer accounts, validating transactions, processing deposits/withdrawals/transfers, and maintaining a complete ledger of transaction history.

## Features
- **Account Creation:** Open savings or checking accounts with unique auto-generated account numbers.
- **Deposit & Withdrawal:** Secure transaction processing with bounds and overdraft prevention.
- **Transaction Validation:** Verifies non-negative values, non-zero amounts, and account solvency.
- **Transaction History / Audit Trail:** Full timestamped statement detailing transaction types, amounts, and post-transaction balances.
- **Inter-Account Fund Transfer:** Atomically debits the sender and credits the recipient with audit logging.
- **Administrative Listing:** High-level summary of all active accounts in the banking system.

## Task Workflow Compliance
- **Step 1:** Created `Account` class (account no, account holder, balance, account type).
- **Step 2:** Implemented deposit and withdrawal routines with balance updates.
- **Step 3:** Formatted account details display.
- **Step 4:** Enforced strict transaction validation (minimum amounts, non-negative, balance sufficiency).
- **Step 5:** Maintained immutable `Transaction` records in a structured ledger.

## How to Compile and Run

From the root directory or inside `Task4_BankManagementSystem`:
```bash
# Compilation
javac src/task4/*.java -d bin

# Execution
java -cp bin task4.BankManagementSystem
```
