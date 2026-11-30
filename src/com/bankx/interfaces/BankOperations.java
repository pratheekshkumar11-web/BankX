
package com.bankx.interfaces;

import java.math.BigDecimal;

public interface BankOperations {

    void deposit(String accountNumber, BigDecimal amount);

    void withdraw(String accountNumber, BigDecimal amount);

    void transfer(String fromAccount,
                  String toAccount,
                  BigDecimal amount);

    default void printBankName() {
        System.out.println("Welcome to Bank X");
    }

    static String getBankCode() {
        return "BANKX001";
    }

    private void validateAmount(BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Invalid transaction amount"
            );
        }
    }
}
