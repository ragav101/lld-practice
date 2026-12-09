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
    // TODO: Create one implementation per payment type (Card, Upi, NetBanking).
    // TODO: Change PaymentProcessor to depend on PaymentMethod instead of a String.
    // TODO: Add a WalletPayment class and check that PaymentProcessor did not change.
    static class PaymentProcessor {

        void process(String type, double amount) {
            switch (type) {
                case "CARD" -> System.out.println("Charging card: " + amount);
                case "UPI" -> System.out.println("Sending UPI collect request: " + amount);
                case "NET_BANKING" -> System.out.println("Redirecting to bank: " + amount);
                default -> throw new IllegalArgumentException("Unsupported: " + type);
            }
        }
    }

    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.process("CARD", 499);
        processor.process("UPI", 199);
    }
}
