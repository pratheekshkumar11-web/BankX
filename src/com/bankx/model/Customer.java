
package com.bankx.model;

public class Customer {

    private static int customerCounter = 1000;

    private final int customerId;
    private String name;
    private String email;
    private String phone;

    public Customer(String name, String email, String phone) {

        this.customerId = ++customerCounter;

        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public Customer(String name, String email) {
        this(name, email, "Not Provided");
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void displayCustomerDetails() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerId
                + ", Name: " + name
                + ", Email: " + email;
    }
}
