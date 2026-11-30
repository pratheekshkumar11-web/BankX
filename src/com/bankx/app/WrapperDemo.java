
package com.bankx.app;

public class WrapperDemo {

    public static void main(String[] args) {

        // Integer wrapper
        int accountCount = 5;

        Integer wrappedCount = accountCount;

        int unwrappedCount = wrappedCount;

        System.out.println("Account Count: " + wrappedCount);
        System.out.println("Unwrapped Count: " + unwrappedCount);

        // Double wrapper
        double interestRate = 4.5;

        Double wrappedRate = interestRate;

        System.out.println("Interest Rate: " + wrappedRate);

        // Boolean wrapper
        boolean accountActive = true;

        Boolean wrappedActive = accountActive;

        System.out.println("Account Active: " + wrappedActive);

        // Character wrapper
        char accountCategory = 'S';

        Character wrappedCategory = accountCategory;

        System.out.println("Account Category: " + wrappedCategory);
    }
}
