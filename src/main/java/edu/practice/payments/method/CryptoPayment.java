package edu.practice.payments.method;

public class CryptoPayment extends AbstractPayment {
    public CryptoPayment() {
        super("криптовалюта");
    }

    @Override
    protected void execute(double amount) {
        System.out.println("Оплата " + money(amount) + " криптовалютою");
    }
}