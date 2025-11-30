package com.designpatterns.solid.model;

public class Order {
    private String id;
    private double amount;
    private String customerContact;

    public Order(String id, double amount, String customerContact) {
        this.id = id;
        this.amount = amount;
        this.customerContact = customerContact;
    }

    public String getId() { return id; }
    public double getAmount() { return amount; }
    public String getCustomerContact() { return customerContact; }
}