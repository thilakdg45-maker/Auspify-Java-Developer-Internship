package task4;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single financial transaction performed on a bank account.
 */
public class Transaction {
    public enum Type {
        DEPOSIT,
        WITHDRAWAL,
        TRANSFER_IN,
        TRANSFER_OUT
    }

    private final String timestamp;
    private final Type type;
    private final double amount;
    private final double balanceAfter;
    private final String remarks;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Transaction(Type type, double amount, double balanceAfter, String remarks) {
        this.timestamp = LocalDateTime.now().format(FORMATTER);
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.remarks = remarks;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public Type getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public String getRemarks() {
        return remarks;
    }

    @Override
    public String toString() {
        return String.format("| %-19s | %-12s | %10.2f | %12.2f | %-25s |",
                timestamp, type, amount, balanceAfter, remarks);
    }
}
