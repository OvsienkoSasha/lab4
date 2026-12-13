package edu.practice.payments.method;

public interface PaymentMethod {
    String name();

    void pay(double amount);
}