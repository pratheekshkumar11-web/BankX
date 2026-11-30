
package com.bankx.exception;

public class InsufficientBalanceException
        extends BankingException {

    public InsufficientBalanceException(String message) {
        super(message);
    }

    public InsufficientBalanceException(
            String message,
            Throwable cause) {

        super(message, cause);
    }
}
