package task4;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Task 4: Bank Management System (Medium)
 * Console application managing customer accounts, deposit, withdrawal,
 * transaction
 * history, fund transfers, and balance checks with rigorous validation.
 */
public class BankManagementSystem {

    private final Map<String, Account> accounts = new HashMap<>();
    private final Scanner scanner = new Scanner(System.in);
    private int nextAccountNumberSuffix = 1001;

    public static void main(String[] args) {
        BankManagementSystem bms = new BankManagementSystem();
        bms.seedSampleAccounts();
        bms.run();
    }

    private void seedSampleAccounts() {
        Account a1 = new Account("ACC-1001", "John Doe", "Savings", 1500.00);
        Account a2 = new Account("ACC-1002", "Jane Smith", "Checking", 2800.50);
        accounts.put(a1.getAccountNumber(), a1);
        accounts.put(a2.getAccountNumber(), a2);
        nextAccountNumberSuffix = 1003;
    }

    public void run() {
        boolean exit = false;
        while (!exit) {
            printMainMenu();
            int choice = readInt("Enter your choice (1-8): ");
            switch (choice) {
                case 1 -> openAccount();
                case 2 -> performDeposit();
                case 3 -> performWithdrawal();
                case 4 -> checkBalanceAndDetails();
                case 5 -> viewTransactionHistory();
                case 6 -> transferFunds();
                case 7 -> listAllAccounts();
                case 8 -> {
                    System.out.println("\nThank you for banking with us. Have a great day!");
                    exit = true;
                }
                default -> System.out.println("❌ Invalid option. Please select a number between 1 and 8.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n=============================================");
        System.out.println("        SECURE BANK MANAGEMENT SYSTEM      ");
        System.out.println("=============================================");
        System.out.println(" 1. Open New Bank Account");
        System.out.println(" 2. Deposit Funds");
        System.out.println(" 3. Withdraw Funds");
        System.out.println(" 4. Account Details & Balance Check");
        System.out.println(" 5. View Account Transaction Statement");
        System.out.println(" 6. Transfer Funds Between Accounts");
        System.out.println(" 7. List All Accounts (Admin view)");
        System.out.println(" 8. Exit");
        System.out.println("=============================================");
    }

    private void openAccount() {
        System.out.println("\n---  Open New Account ---");
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("Name cannot be empty. Enter Account Holder Name: ");
            name = scanner.nextLine().trim();
        }

        System.out.println("Select Account Type:");
        System.out.println(" 1. Savings");
        System.out.println(" 2. Checking");
        int typeChoice = readIntInRange("Choose type (1 or 2): ", 1, 2);
        String accountType = (typeChoice == 1) ? "Savings" : "Checking";

        double initialDeposit = readDoubleMin("Enter Initial Deposit Amount ($ min 0): ", 0);

        String accNumber = "ACC-" + nextAccountNumberSuffix++;
        Account account = new Account(accNumber, name, accountType, initialDeposit);
        accounts.put(accNumber, account);

        System.out.println("\nAccount created successfully!");
        System.out.println("Assigned Account Number: " + accNumber);
        account.displayAccountDetails();
    }

    private void performDeposit() {
        System.out.println("\n--- Deposit Funds ---");
        Account acc = promptForAccount();
        if (acc == null)
            return;

        double amount = readDoubleMin("Enter deposit amount ($): ", 0.01);
        System.out.print("Enter remarks (optional): ");
        String remarks = scanner.nextLine().trim();

        if (acc.deposit(amount, remarks)) {
            System.out.printf("Deposit successful! Updated balance: $%.2f%n", acc.getBalance());
        }
    }

    private void performWithdrawal() {
        System.out.println("\n---Withdraw Funds ---");
        Account acc = promptForAccount();
        if (acc == null)
            return;

        System.out.printf("Current available balance: $%.2f%n", acc.getBalance());
        double amount = readDoubleMin("Enter withdrawal amount ($): ", 0.01);
        System.out.print("Enter remarks (optional): ");
        String remarks = scanner.nextLine().trim();

        if (acc.withdraw(amount, remarks)) {
            System.out.printf(" Withdrawal successful! Remaining balance: $%.2f%n", acc.getBalance());
        }
    }

    private void checkBalanceAndDetails() {
        System.out.println("\n--- Check Balance & Account Details ---");
        Account acc = promptForAccount();
        if (acc == null)
            return;

        acc.displayAccountDetails();
    }

    private void viewTransactionHistory() {
        System.out.println("\n--- View Transaction Statement ---");
        Account acc = promptForAccount();
        if (acc == null)
            return;

        acc.displayTransactionHistory();
    }

    private void transferFunds() {
        System.out.println("\n--- Transfer Funds ---");
        System.out.print("Enter Sender ");
        Account sender = promptForAccount();
        if (sender == null)
            return;

        System.out.print("Enter Beneficiary ");
        Account receiver = promptForAccount();
        if (receiver == null)
            return;

        if (sender.getAccountNumber().equalsIgnoreCase(receiver.getAccountNumber())) {
            System.out.println("Cannot transfer funds to the same account!");
            return;
        }

        System.out.printf("Sender available balance: $%.2f%n", sender.getBalance());
        double amount = readDoubleMin("Enter transfer amount ($): ", 0.01);

        if (amount > sender.getBalance()) {
            System.out.println("Transfer failed! Insufficient funds in sender account.");
            return;
        }

        sender.transferOut(amount, receiver.getAccountNumber());
        receiver.transferIn(amount, sender.getAccountNumber());

        System.out.printf(" Successfully transferred $%.2f from %s to %s!%n",
                amount, sender.getAccountNumber(), receiver.getAccountNumber());
        System.out.printf("Sender new balance: $%.2f%n", sender.getBalance());
    }

    private void listAllAccounts() {
        System.out.println("\n--- All Registered Accounts ---");
        if (accounts.isEmpty()) {
            System.out.println("No accounts registered in system.");
            return;
        }
        System.out.println("+---------------+------------------------+------------+----------------+");
        System.out.println("| Account No    | Account Holder         | Type       | Balance ($)    |");
        System.out.println("+---------------+------------------------+------------+----------------+");
        for (Account a : accounts.values()) {
            System.out.printf("| %-13s | %-22s | %-10s | %14.2f |%n",
                    a.getAccountNumber(), a.getAccountHolderName(), a.getAccountType(), a.getBalance());
        }
        System.out.println("+---------------+------------------------+------------+----------------+");
        System.out.println("Total Accounts: " + accounts.size());
    }

    private Account promptForAccount() {
        System.out.print("Account Number (e.g. ACC-1001): ");
        String accNo = scanner.nextLine().trim();
        Account acc = accounts.get(accNo);
        if (acc == null) {
            // try case-insensitive
            for (Map.Entry<String, Account> entry : accounts.entrySet()) {
                if (entry.getKey().equalsIgnoreCase(accNo)) {
                    return entry.getValue();
                }
            }
            System.out.println("Account not found: " + accNo);
            return null;
        }
        return acc;
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int val = readInt(prompt);
            if (val >= min && val <= max)
                return val;
            System.out.println(" Please enter a number between " + min + " and " + max + ".");
        }
    }

    private double readDoubleMin(String prompt, double min) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double val = Double.parseDouble(input);
                if (val < min) {
                    System.out.printf("Amount must be at least %.2f%n", min);
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println(" Invalid amount! Please enter a valid decimal number (e.g. 150.00).");
            }
        }
    }
}
