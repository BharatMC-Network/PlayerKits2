package net.bharatmc.sync.api;

import java.util.Optional;

/**
 * Result of a transaction operation (Provided by BharatCore for external plugins)
 */
public class TransactionResult {
    private final boolean success;
    private final String message;
    private final double newBalance;
    private final double amount;
    private final String transactionId;

    public TransactionResult(boolean success, String message, double newBalance, double amount, String transactionId) {
        this.success = success;
        this.message = message;
        this.newBalance = newBalance;
        this.amount = amount;
        this.transactionId = transactionId;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public double getNewBalance() {
        return newBalance;
    }

    public double getAmount() {
        return amount;
    }

    public Optional<String> getTransactionId() {
        return Optional.ofNullable(transactionId);
    }
}
