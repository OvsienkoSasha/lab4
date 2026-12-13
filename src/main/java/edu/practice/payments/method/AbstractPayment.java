package edu.practice.payments.method;

import java.util.Locale;

public abstract class AbstractPayment implements PaymentMethod {
    private final String name;

    protected AbstractPayment(String name) {
        this.name = name;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public final void pay(double amount) {
        checkAmount(amount);
        execute(amount);
    }

    protected abstract void execute(double amount);

    protected void checkAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сума має бути додатною: " + amount);
        }
    }

    protected String money(double amount) {
        return String.format(Locale.US, "%.2f", amount);
    }
}