
package com.bankx.service;

import com.bankx.model.Transaction;
import com.bankx.model.TransactionType;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionService {

    private final Map<String, List<Transaction>> history =
            new HashMap<>();

    private static int transactionCounter = 10000;

    private synchronized String generateTransactionId() {
        transactionCounter++;
        return "TX-" + transactionCounter;
    }

    public synchronized Transaction recordTransaction(
            String accountNumber,
            TransactionType type,
            BigDecimal amount,
            String description) {

        String transactionId = generateTransactionId();

        Transaction transaction = new Transaction(
                transactionId,
                accountNumber,
                type,
                amount,
                description
        );

        history.computeIfAbsent(
                accountNumber,
                key -> new ArrayList<>()
        ).add(transaction);

        return transaction;
    }

    public synchronized List<Transaction> getTransactionHistory(
            String accountNumber) {

        List<Transaction> transactions =
                history.get(accountNumber);

        if (transactions == null) {
            return new ArrayList<>();
        }

        return new ArrayList<>(transactions);
    }

    public synchronized void displayTransactionHistory(
            String accountNumber) {

        List<Transaction> transactions =
                getTransactionHistory(accountNumber);

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("===== TRANSACTION HISTORY =====");

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
            System.out.println("-----------------------------");
        }
    }
}
