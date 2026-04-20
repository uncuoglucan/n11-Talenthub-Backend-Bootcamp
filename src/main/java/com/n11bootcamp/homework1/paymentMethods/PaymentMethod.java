package com.n11bootcamp.homework1.paymentMethods;

public abstract class PaymentMethod{

    private String name;
    private double amount;

    public PaymentMethod(String name, int amount) {
        this.name = name;
        this.amount = amount;
    }
    public abstract String pay(double amount);

    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
