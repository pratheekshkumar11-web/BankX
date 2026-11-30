
package com.bankx.app;

import com.bankx.exception.BankingException;
import com.bankx.exception.InvalidAmountException;

public class ExceptionDemo {

    public static void main(String[] args) {

        System.out.println("===== EXCEPTION DEMO =====");

        // 1. try and catch
        try {

            int result = 100 / 0;
            System.out.println(result);

        } catch (ArithmeticException e) {

            System.out.println(
                    "Arithmetic error: " + e.getMessage()
            );
        }

        // 2. Multiple catch clauses
        try {

            String accountNumber = null;
            System.out.println(accountNumber.length());

        } catch (NullPointerException e) {

            System.out.println("Account number is null.");

        } catch (Exception e) {

            System.out.println("General error occurred.");
        }

        // 3. Nested try
        try {

            System.out.println("Outer try started.");

            try {

                int[] balances = {1000, 2000};
                System.out.println(balances[5]);

            } catch (ArrayIndexOutOfBoundsException e) {

                System.out.println("Invalid balance index.");
            }

        } catch (Exception e) {

            System.out.println("Outer exception handled.");
        }

        // 4. throw and throws
        try {

            validateAmount(new java.math.BigDecimal("-100"));

        } catch (InvalidAmountException e) {

            System.out.println(e.getMessage());
        }

        // 5. finally
        try {

            System.out.println("Processing transaction.");

        } catch (Exception e) {

            System.out.println("Transaction error.");

        } finally {

            System.out.println("Transaction process completed.");
        }

        // 6. Catch parent custom exception
        try {

            throw new InvalidAmountException(
                    "Invalid banking amount"
            );

        } catch (BankingException e) {

            System.out.println(
                    "Banking error: " + e.getMessage()
            );
        }
    }

    public static void validateAmount(
            java.math.BigDecimal amount)
            throws InvalidAmountException {

        if (amount.compareTo(
                java.math.BigDecimal.ZERO) <= 0) {

            throw new InvalidAmountException(
                    "Amount must be greater than zero"
            );
        }
    }
}
