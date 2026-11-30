
package com.bankx.model;

import java.math.BigDecimal;

public class CurrentAccount extends BankAccount {

    private final BigDecimal overdraftLimit;

    public CurrentAccount(String accountNumber,
                          Customer customer,
                          BigDecimal initialBalance,
                          BigDecimal overdraftLimit) {

        super(accountNumber, customer, initialBalance);

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public synchronized void withdraw(BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive"
            );
        }

        BigDecimal remainingBalance = balance.subtract(amount);

        BigDecimal allowedBalance = overdraftLimit.negate();

        if (remainingBalance.compareTo(allowedBalance) < 0) {
            throw new IllegalArgumentException(
                    "Overdraft limit exceeded"
            );
        }

        balance = remainingBalance;
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }
}
