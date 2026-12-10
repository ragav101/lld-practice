package com.lld.solid.ocp.exercise;

/**
 * EXERCISE: Payment processing (OCP)
 *
 * Problem:
 * PaymentProcessor handles CARD, UPI and NET_BANKING with a switch.
 * The business now wants to add WALLET and later CRYPTO payments.
 * Each new method means editing and re-testing this class.
 *
 * Goal: make it possible to add a payment method WITHOUT modifying PaymentProcessor.
 */
public class PaymentProcessingExercise {

    // TODO: Create a PaymentMethod interface with a pay(double amount) method.
    public interface PaymentMethod {
        public void pay(double amount);
    }

    // TODO: Create one implementation per payment type (Card, Upi, NetBanking).
    public static class CardPayment implements PaymentMethod {

        @Override
        public void pay(double amount) {
            System.out.println("Charging card: " + amount);
        }
    }

    public static class UpiPayment implements PaymentMethod {

        @Override
        public void pay(double amount) {
            System.out.println("Sending UPI collect request: " + amount);
        }
    }

    public static class NetBankingPayment implements PaymentMethod {

        @Override
        public void pay(double amount) {
            System.out.println("Redirecting to bank: " + amount);
        }
    }

    // TODO: Change PaymentProcessor to depend on PaymentMethod instead of a String.
    static class PaymentProcessor {
        void process(PaymentMethod paymentMethod, double amount) {
            paymentMethod.pay(amount);
        }
    }

    // TODO: Add a WalletPayment class and check that PaymentProcessor did not change.
    public static class WalletPayment implements PaymentMethod {

        @Override
        public void pay(double amount) {
            System.out.println("Charging through Wallet: " + amount);
        }
    }

    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.process(new CardPayment(), 499);
        processor.process(new UpiPayment(), 199);
        processor.process(new WalletPayment(), 932);
    }
}
