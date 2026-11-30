package task4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Account model class managing account number, account holder, balance,
 * and maintaining full transaction history.
 */
public class Account {
    private final String accountNumber;
    private final String accountHolderName;
    private final String accountType; // "Savings" or "Current"
    private double balance;
    private final List<Transaction> transactionHistory;

    public Account(String accountNumber, String accountHolderName, String accountType, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();

        // Record initial deposit as first transaction if > 0
        if (initialDeposit > 0) {
            transactionHistory.add(new Transaction(
                    Transaction.Type.DEPOSIT,
                    initialDeposit,
                    initialDeposit,
                    "Account Opening Initial Deposit"));
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    /**
     * Deposits money into the account after validation.
     * 
     * @param amount  positive deposit amount
     * @param remarks transaction note
     * @return boolean true if successful
     */
    public boolean deposit(double amount, String remarks) {
        if (amount <= 0) {
            System.out.println(" Invalid deposit amount! Amount must be greater than zero.");
            return false;
        }
        this.balance += amount;
        transactionHistory.add(new Transaction(
                Transaction.Type.DEPOSIT,
                amount,
                this.balance,
                remarks.isEmpty() ? "Cash Deposit" : remarks));
        return true;
    }

    /**
     * Withdraws money from the account after validation.
     * 
     * @param amount  positive withdrawal amount
     * @param remarks transaction note
     * @return boolean true if successful
     */
    public boolean withdraw(double amount, String remarks) {
        if (amount <= 0) {
            System.out.println(" Invalid withdrawal amount! Amount must be greater than zero.");
            return false;
        }
        if (amount > this.balance) {
            System.out.printf(" Insufficient funds! Available balance: $%.2f, Requested: $%.2f%n", this.balance,
                    amount);
            return false;
        }
        this.balance -= amount;
        transactionHistory.add(new Transaction(
                Transaction.Type.WITHDRAWAL,
                amount,
                this.balance,
                remarks.isEmpty() ? "Cash Withdrawal" : remarks));
        return true;
    }

    /**
     * Internal helper to record a transfer debit.
     */
    public boolean transferOut(double amount, String recipientAcc) {
        if (amount <= 0 || amount > this.balance)
            return false;
        this.balance -= amount;
        transactionHistory.add(new Transaction(
                Transaction.Type.TRANSFER_OUT,
                amount,
                this.balance,
                "Transfer to A/C " + recipientAcc));
        return true;
    }

    /**
     * Internal helper to record a transfer credit.
     */
    public void transferIn(double amount, String senderAcc) {
        this.balance += amount;
        transactionHistory.add(new Transaction(
                Transaction.Type.TRANSFER_IN,
                amount,
                this.balance,
                "Transfer from A/C " + senderAcc));
    }

    /**
     * Displays complete account details.
     */
    public void displayAccountDetails() {
        System.out.println("+-------------------------------------------------------+");
        System.out.println("|                   ACCOUNT DETAILS                     |");
        System.out.println("+-------------------------------------------------------+");
        System.out.printf("| Account Number : %-36s |%n", accountNumber);
        System.out.printf("| Account Holder : %-36s |%n", accountHolderName);
        System.out.printf("| Account Type   : %-36s |%n", accountType);
        System.out.printf("| Current Balance: $%-35.2f |%n", balance);
        System.out.printf("| Total Txns     : %-36d |%n", transactionHistory.size());
        System.out.println("+-------------------------------------------------------+");
    }

    /**
     * Displays all transaction records for this account.
     */
    public void displayTransactionHistory() {
        System.out.println("\nTransaction Statement for Account: " + accountNumber + " (" + accountHolderName + ")");
        if (transactionHistory.isEmpty()) {
            System.out.println(" No transactions recorded yet.");
            return;
        }
        System.out.println(
                "+---------------------+--------------+------------+--------------+---------------------------+");
        System.out.println(
                "| Date & Time         | Type         | Amount ($) | Balance ($)  | Remarks                   |");
        System.out.println(
                "+---------------------+--------------+------------+--------------+---------------------------+");
        for (Transaction t : transactionHistory) {
            System.out.println(t);
        }
        System.out.println(
                "+---------------------+--------------+------------+--------------+---------------------------+");
    }
}
