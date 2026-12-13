package edu.practice.payments.method;

public class PayPalPayment extends AbstractPayment implements Refundable {
    public PayPalPayment() {
        super("PayPal");
    }

    @Override
    protected void execute(double amount) {
        System.out.println("Оплата " + money(amount) + " через PayPal");
    }

    @Override
    public void refund(double amount) {
        checkAmount(amount);
        System.out.println("Повернення " + money(amount) + " на рахунок PayPal");
    }
}