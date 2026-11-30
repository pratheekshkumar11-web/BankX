
package com.bankx.service;

import com.bankx.model.Customer;
import com.bankx.model.BankAccount;
import com.bankx.model.SavingsAccount;
import com.bankx.model.CurrentAccount;
import com.bankx.exception.AccountNotFoundException;
import com.bankx.exception.TransactionFailedException;
import com.bankx.model.Transaction;
import com.bankx.model.TransactionType;
import com.bankx.exception.InvalidAmountException;
import com.bankx.exception.InsufficientBalanceException;

import java.util.List;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class BankService {


    private final TransactionService transactionService =
            new TransactionService();


    public synchronized void deposit(
            String accountNumber,
            BigDecimal amount)
            throws AccountNotFoundException,
            InvalidAmountException {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidAmountException(
                    "Deposit amount must be positive"
            );
        }

        BankAccount account = getAccount(accountNumber);

        account.deposit(amount);

        transactionService.recordTransaction(
                accountNumber,
                TransactionType.DEPOSIT,
                amount,
                "Money deposited"
        );

        System.out.println("Deposit successful.");
    }


    public synchronized void withdraw(
            String accountNumber,
            BigDecimal amount)
            throws AccountNotFoundException,
            InvalidAmountException,
            InsufficientBalanceException {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidAmountException(
                    "Withdrawal amount must be positive"
            );
        }

        BankAccount account = getAccount(accountNumber);

        try {

            account.withdraw(amount);

        } catch (IllegalArgumentException e) {

            throw new InsufficientBalanceException(
                    "Withdrawal failed: " + e.getMessage()
            );
        }

        transactionService.recordTransaction(
                accountNumber,
                TransactionType.WITHDRAWAL,
                amount,
                "Money withdrawn"
        );

        System.out.println("Withdrawal successful.");
    }



    public synchronized void transfer(
            String fromAccountNumber,
            String toAccountNumber,
            BigDecimal amount)
            throws AccountNotFoundException,
            InvalidAmountException,
            InsufficientBalanceException,
            TransactionFailedException {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidAmountException(
                    "Transfer amount must be positive"
            );
        }

        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new InvalidAmountException(
                    "Cannot transfer to the same account"
            );
        }

        BankAccount fromAccount =
                getAccount(fromAccountNumber);

        BankAccount toAccount =
                getAccount(toAccountNumber);

        try {

            fromAccount.withdraw(amount);

            try {

                toAccount.deposit(amount);

            } catch (IllegalArgumentException e) {

                // Refund the sender if receiver deposit fails
                fromAccount.deposit(amount);

                throw new TransactionFailedException(
                        "Transfer failed during receiver deposit",
                        e
                );
            }

        } catch (IllegalArgumentException e) {

            throw new InsufficientBalanceException(
                    "Transfer failed: " + e.getMessage(),
                    e
            );
        }

        transactionService.recordTransaction(
                fromAccountNumber,
                TransactionType.TRANSFER_OUT,
                amount,
                "Transfer to " + toAccountNumber
        );

        transactionService.recordTransaction(
                toAccountNumber,
                TransactionType.TRANSFER_IN,
                amount,
                "Transfer from " + fromAccountNumber
        );

        System.out.println("Transfer successful.");
    }



    public synchronized void displayTransactionHistory(
            String accountNumber)
            throws AccountNotFoundException {

        getAccount(accountNumber);

        transactionService.displayTransactionHistory(
                accountNumber
        );
    }

    public synchronized List<Transaction> getTransactionHistory(
            String accountNumber)
            throws AccountNotFoundException {

        getAccount(accountNumber);

        return transactionService.getTransactionHistory(
                accountNumber
        );
    }

    private final Map<String, BankAccount> accounts =
            new HashMap<>();

    private static int accountCounter = 10000;

    // Create a savings account
    public synchronized BankAccount createSavingsAccount(
            Customer customer,
            BigDecimal initialBalance,
            BigDecimal minimumBalance) {

        validateCustomer(customer);
        validateInitialBalance(initialBalance);
        validateMinimumBalance(minimumBalance);

        if (initialBalance.compareTo(minimumBalance) < 0) {
            throw new IllegalArgumentException(
                    "Initial balance must satisfy minimum balance"
            );
        }

        String accountNumber = generateAccountNumber("SB");

        BankAccount account = new SavingsAccount(
                accountNumber,
                customer,
                initialBalance,
                minimumBalance
        );

        accounts.put(accountNumber, account);

        return account;
    }

    // Create a current account
    public synchronized BankAccount createCurrentAccount(
            Customer customer,
            BigDecimal initialBalance,
            BigDecimal overdraftLimit) {

        validateCustomer(customer);
        validateInitialBalance(initialBalance);
        validateOverdraftLimit(overdraftLimit);

        String accountNumber = generateAccountNumber("CA");

        BankAccount account = new CurrentAccount(
                accountNumber,
                customer,
                initialBalance,
                overdraftLimit
        );

        accounts.put(accountNumber, account);

        return account;
    }

    // Search account by account number
    public synchronized BankAccount getAccount(
            String accountNumber)
            throws AccountNotFoundException {

        BankAccount account = accounts.get(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException(
                    "Account not found: " + accountNumber
            );
        }

        return account;
    }

    // Display all accounts
    public synchronized void displayAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts registered.");
            return;
        }

        System.out.println("===== ALL BANK ACCOUNTS =====");

        for (BankAccount account : accounts.values()) {
            account.displayAccountDetails();
            System.out.println("----------------------------");
        }
    }

    // Return total number of accounts
    public synchronized int getAccountCount() {
        return accounts.size();
    }

    // Generate account number
    private synchronized String generateAccountNumber(
            String accountType) {

        accountCounter++;

        return "BX-" + accountType + "-" + accountCounter;
    }

    // Validate customer
    private void validateCustomer(Customer customer) {

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Customer cannot be null"
            );
        }
    }

    // Validate initial balance
    private void validateInitialBalance(
            BigDecimal initialBalance) {

        if (initialBalance == null ||
                initialBalance.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Initial balance cannot be negative"
            );
        }
    }

    // Validate minimum balance
    private void validateMinimumBalance(
            BigDecimal minimumBalance) {

        if (minimumBalance == null ||
                minimumBalance.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Minimum balance cannot be negative"
            );
        }
    }

    // Validate overdraft limit
    private void validateOverdraftLimit(
            BigDecimal overdraftLimit) {

        if (overdraftLimit == null ||
                overdraftLimit.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Overdraft limit cannot be negative"
            );
        }
    }
}
