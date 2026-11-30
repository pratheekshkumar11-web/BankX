
package com.bankx.threads;

public class BankingTask implements Runnable {

    private final String taskName;

    public BankingTask(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {

        System.out.println(
                taskName + " started by "
                        + Thread.currentThread().getName()
        );

        try {

            for (int i = 1; i <= 3; i++) {

                System.out.println(
                        taskName + " processing step " + i
                );

                Thread.sleep(500);
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    taskName + " was interrupted."
            );
        }

        System.out.println(taskName + " completed.");
    }
}
