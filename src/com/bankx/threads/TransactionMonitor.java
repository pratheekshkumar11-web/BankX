
package com.bankx.threads;

public class TransactionMonitor implements Runnable {

    private final String monitorName;

    public TransactionMonitor(String monitorName) {
        this.monitorName = monitorName;
    }

    @Override
    public void run() {

        System.out.println(
                monitorName + " started."
        );

        try {

            for (int i = 1; i <= 5; i++) {

                System.out.println(
                        monitorName
                                + " checking transaction activity..."
                );

                Thread.sleep(1000);
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    monitorName + " interrupted."
            );
        }

        System.out.println(
                monitorName + " stopped."
        );
    }
}
