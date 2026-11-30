
package com.bankx.app;

import com.bankx.threads.BankingTask;
import com.bankx.threads.TransactionMonitor;

public class ThreadDemo {

    public static void main(String[] args) {

        System.out.println(
                "Main thread: "
                        + Thread.currentThread().getName()
        );

        // Create tasks
        BankingTask task1 =
                new BankingTask("Deposit Processing");

        BankingTask task2 =
                new BankingTask("Withdrawal Processing");

        TransactionMonitor monitor =
                new TransactionMonitor("Transaction Monitor");

        // Create threads
        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);
        Thread thread3 = new Thread(monitor);

        // Set thread names
        thread1.setName("Banking-Thread-1");
        thread2.setName("Banking-Thread-2");
        thread3.setName("Monitor-Thread");

        // Set priorities
        thread1.setPriority(Thread.NORM_PRIORITY);
        thread2.setPriority(Thread.MAX_PRIORITY);
        thread3.setPriority(Thread.MIN_PRIORITY);

        // Display initial states
        System.out.println(
                "Thread 1 state: " + thread1.getState()
        );

        System.out.println(
                "Thread 2 state: " + thread2.getState()
        );

        // Start threads
        thread1.start();
        thread2.start();
        thread3.start();

        // Check whether threads are alive
        System.out.println(
                "Thread 1 alive: " + thread1.isAlive()
        );

        System.out.println(
                "Thread 2 alive: " + thread2.isAlive()
        );

        try {

            // Wait for threads to complete
            thread1.join();
            thread2.join();
            thread3.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Main thread was interrupted."
            );
        }

        System.out.println(
                "Thread 1 final state: "
                        + thread1.getState()
        );

        System.out.println(
                "Thread 2 final state: "
                        + thread2.getState()
        );

        System.out.println(
                "All banking tasks completed."
        );
    }
}
