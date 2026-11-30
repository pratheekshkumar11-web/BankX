
package com.bankx.util;

public class BankResponse<T> {

    private final boolean success;
    private final String message;
    private final T data;

    public BankResponse(
            boolean success,
            String message,
            T data) {

        this.success = success;
        this.message = message;
        this.data = data;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    @Override
    public String toString() {

        return "Success: " + success
                + "\nMessage: " + message
                + "\nData: " + data;
    }
}
