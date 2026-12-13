package edu.practice.payments.method;

public class CardPayment extends AbstractPayment implements Refundable {
    public CardPayment() {
        super("картка");
    }

    @Override
    protected void execute(double amount) {
        System.out.println("Оплата " + money(amount) + " карткою");
    }

    @Override
    public void refund(double amount) {
        checkAmount(amount);
        System.out.println("Повернення " + money(amount) + " на картку");
    }
}