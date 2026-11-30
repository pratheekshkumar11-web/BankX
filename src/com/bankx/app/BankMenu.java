
package com.bankx.app;

import com.bankx.model.Customer;
import com.bankx.model.BankAccount;
import com.bankx.service.BankService;
import com.bankx.exception.BankingException;

import java.math.BigDecimal;
import java.util.Scanner;

public class BankMenu {

    private final Scanner scanner = new Scanner(System.in);

    private final BankService bankService =
            new BankService();

    public void start() {

        int choice;

        do {

            displayMenu();

            choice = readInteger("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        createSavingsAccount();
                        break;

                    case 2:
                        createCurrentAccount();
                        break;

                    case 3:
                        viewAccountDetails();
                        break;

                    case 4:
                        depositMoney();
                        break;

                    case 5:
                        withdrawMoney();
                        break;

                    case 6:
                        transferMoney();
                        break;

                    case 7:
                        viewTransactionHistory();
                        break;

                    case 8:
                        bankService.displayAllAccounts();
                        break;

                    case 9:
                        System.out.println(
                                "Thank you for using Bank X!"
                        );
                        break;

                    default:
                        System.out.println(
                                "Invalid choice. Try again."
                        );
                }

            } catch (BankingException e) {

                System.out.println(
                        "Banking Error: " + e.getMessage()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }

            System.out.println();

        } while (choice != 9);
    }

    private void displayMenu() {

        System.out.println("================================");
        System.out.println("             BANK X");
        System.out.println(" Banking and Financial Management");
        System.out.println("================================");

        System.out.println("1. Create Savings Account");
        System.out.println("2. Create Current Account");
        System.out.println("3. View Account Details");
        System.out.println("4. Deposit Money");
        System.out.println("5. Withdraw Money");
        System.out.println("6. Transfer Money");
        System.out.println("7. View Transaction History");
        System.out.println("8. Display All Accounts");
        System.out.println("9. Exit");

        System.out.println("--------------------------------");
    }

    private Customer readCustomerDetails() {

        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        return new Customer(name, email, phone);
    }

    private void createSavingsAccount() {

        System.out.println("Create Savings Account");

        Customer customer = readCustomerDetails();

        BigDecimal initialBalance =
                readMoney("Enter initial deposit: ");

        BigDecimal minimumBalance =
                readMoney("Enter minimum balance: ");

        BankAccount account =
                bankService.createSavingsAccount(
                        customer,
                        initialBalance,
                        minimumBalance
                );

        System.out.println(
                "Savings account created successfully!"
        );

        System.out.println(
                "Account Number: "
                        + account.getAccountNumber()
        );
    }

    private void createCurrentAccount() {

        System.out.println("Create Current Account");

        Customer customer = readCustomerDetails();

        BigDecimal initialBalance =
                readMoney("Enter initial deposit: ");

        BigDecimal overdraftLimit =
                readMoney("Enter overdraft limit: ");

        BankAccount account =
                bankService.createCurrentAccount(
                        customer,
                        initialBalance,
                        overdraftLimit
                );

        System.out.println(
                "Current account created successfully!"
        );

        System.out.println(
                "Account Number: "
                        + account.getAccountNumber()
        );
    }

    private void viewAccountDetails()
            throws BankingException {

        String accountNumber =
                readText("Enter account number: ");

        BankAccount account =
                bankService.getAccount(accountNumber);

        account.displayAccountDetails();
    }

    private void depositMoney()
            throws BankingException {

        String accountNumber =
                readText("Enter account number: ");

        BigDecimal amount =
                readMoney("Enter deposit amount: ");

        bankService.deposit(accountNumber, amount);
    }

    private void withdrawMoney()
            throws BankingException {

        String accountNumber =
                readText("Enter account number: ");

        BigDecimal amount =
                readMoney("Enter withdrawal amount: ");

        bankService.withdraw(accountNumber, amount);
    }

    private void transferMoney()
            throws BankingException {

        String fromAccount =
                readText("Enter sender account number: ");

        String toAccount =
                readText("Enter receiver account number: ");

        BigDecimal amount =
                readMoney("Enter transfer amount: ");

        bankService.transfer(
                fromAccount,
                toAccount,
                amount
        );
    }

    private void viewTransactionHistory()
            throws BankingException {

        String accountNumber =
                readText("Enter account number: ");

        bankService.displayTransactionHistory(
                accountNumber
        );
    }

    private String readText(String message) {

        System.out.print(message);
        return scanner.nextLine();
    }


    private int readInteger(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(
                        scanner.nextLine()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Enter a whole number."
                );
            }
        }
    }


    private BigDecimal readMoney(String message) {

        System.out.print(message);

        return new BigDecimal(
                scanner.nextLine()
        );
    }
}
