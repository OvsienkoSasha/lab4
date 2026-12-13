package edu.practice.payments;

import edu.practice.payments.method.BankTransferPayment;
import edu.practice.payments.method.CardPayment;
import edu.practice.payments.method.CryptoPayment;
import edu.practice.payments.method.PayPalPayment;
import edu.practice.payments.notifier.EmailNotifier;
import edu.practice.payments.notifier.SmsNotifier;
import edu.practice.payments.service.PaymentService;

public class Main {
    public static void main(String[] args) {
        run("Картка + Email", new PaymentService(new CardPayment(), new EmailNotifier()));
        run("PayPal + SMS", new PaymentService(new PayPalPayment(), new SmsNotifier()));
        run("Криптовалюта + Email", new PaymentService(new CryptoPayment(), new EmailNotifier()));
        run("Картка + SMS", new PaymentService(new CardPayment(), new SmsNotifier()));
        run("Банківський переказ + SMS", new PaymentService(new BankTransferPayment(), new SmsNotifier()));
    }

    private static void run(String title, PaymentService service) {
        System.out.println("=== " + title + " ===");
        service.pay(500.00);
        service.refund(200.00);
        System.out.println();
    }
}