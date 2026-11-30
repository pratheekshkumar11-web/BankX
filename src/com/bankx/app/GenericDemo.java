
package com.bankx.app;

import com.bankx.model.AccountType;
import com.bankx.util.BankResponse;
import com.bankx.util.BankPair;

import java.math.BigDecimal;

public class GenericDemo {

    public static void main(String[] args) {

        // Generic class with one type parameter
        BankResponse<String> response =
                new BankResponse<>(
                        true,
                        "Account created successfully",
                        "BX-SB-10001"
                );

        System.out.println(response);

        System.out.println();

        // Generic class with two type parameters
        BankPair<String, BigDecimal> accountBalance =
                new BankPair<>(
                        "BX-SB-10001",
                        new BigDecimal("5000.00")
                );

        System.out.println("Account Balance:");
        System.out.println(accountBalance);

        System.out.println();

        // Enum values()
        System.out.println("Available Account Types:");

        for (AccountType type : AccountType.values()) {
            System.out.println(type);
        }

        // Enum valueOf()
        AccountType accountType =
                AccountType.valueOf("SAVINGS");

        System.out.println(
                "Selected Type: " + accountType
        );
    }
}
