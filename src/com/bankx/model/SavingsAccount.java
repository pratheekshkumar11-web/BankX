
package com.bankx.model;

import java.math.BigDecimal;

public class SavingsAccount extends BankAccount {

    private final BigDecimal minimumBalance;

    public SavingsAccount(String accountNumber,
                          Customer customer,
                          BigDecimal initialBalance,
                          BigDecimal minimumBalance) {

        super(accountNumber, customer, initialBalance);

        this.minimumBalance = minimumBalance;
    }

    @Override
    public synchronized void withdraw(BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive"
            );
        }

        BigDecimal remainingBalance = balance.subtract(amount);

        if (remainingBalance.compareTo(minimumBalance) < 0) {
            throw new IllegalArgumentException(
                    "Minimum balance requirement not satisfied"
            );
        }

        balance = remainingBalance;
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}
