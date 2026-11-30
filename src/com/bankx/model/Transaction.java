
package com.bankx.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {

    private final String transactionId;
    private final String accountNumber;
    private final TransactionType transactionType;
    private final BigDecimal amount;
    private final LocalDateTime dateTime;
    private final String description;

    public Transaction(
            String transactionId,
            String accountNumber,
            TransactionType transactionType,
            BigDecimal amount,
            String description) {

        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
        this.dateTime = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {

        return "Transaction ID: " + transactionId
                + "\nAccount Number: " + accountNumber
                + "\nType: " + transactionType
                + "\nAmount: " + amount
                + "\nDate: " + dateTime
                + "\nDescription: " + description;
    }
}
