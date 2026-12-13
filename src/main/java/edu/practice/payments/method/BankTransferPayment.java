package edu.practice.payments.method;

public class BankTransferPayment extends AbstractPayment implements Refundable {
    public BankTransferPayment() {
        super("банківський переказ");
    }

    @Override
    protected void execute(double amount) {
        System.out.println("Оплата " + money(amount) + " банківським переказом");
    }

    @Override
    public void refund(double amount) {
        checkAmount(amount);
        System.out.println("Повернення " + money(amount) + " на банківський рахунок");
    }
}