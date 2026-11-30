
package com.bankx.model;

import java.math.BigDecimal;

public abstract class BankAccount {

    private final String accountNumber;
    private final Customer customer;

    protected BigDecimal balance;

    public BankAccount(String accountNumber,
                       Customer customer,
                       BigDecimal initialBalance) {

        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public synchronized BigDecimal getBalance() {
        return balance;
    }

    public synchronized void deposit(BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be positive"
            );
        }

        balance = balance.add(amount);
    }

    public abstract void withdraw(BigDecimal amount);

    public abstract String getAccountType();

    public void displayAccountDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Account Type: " + getAccountType());
        System.out.println("Balance: " + balance);
    }

    @Override
    public String toString() {

        return "Account Number: " + accountNumber
                + ", Balance: " + balance
                + ", Type: " + getAccountType();
    }
}
