package edu.practice.payments.service;

import edu.practice.payments.method.PaymentMethod;
import edu.practice.payments.method.Refundable;
import edu.practice.payments.notifier.Notifier;

import java.util.Locale;

public class PaymentService {
    private final PaymentMethod method;
    private final Notifier notifier;

    public PaymentService(PaymentMethod method, Notifier notifier) {
        this.method = method;
        this.notifier = notifier;
    }

    public void pay(double amount) {
        method.pay(amount);
        notifier.send("клієнта сповіщено про оплату " + format(amount));
    }

    public void refund(double amount) {
        if (method instanceof Refundable refundable) {
            refundable.refund(amount);
            notifier.send("клієнта сповіщено про повернення " + format(amount));
        } else {
            System.out.println("Спосіб «" + method.name() + "» не підтримує повернення коштів");
        }
    }

    private String format(double amount) {
        return String.format(Locale.US, "%.2f", amount);
    }
}