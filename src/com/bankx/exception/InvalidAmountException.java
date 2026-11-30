
package com.bankx.exception;

public class InvalidAmountException extends BankingException {

    public InvalidAmountException(String message) {
        super(message);
    }

    public InvalidAmountException(
            String message,
            Throwable cause) {

        super(message, cause);
    }
}
