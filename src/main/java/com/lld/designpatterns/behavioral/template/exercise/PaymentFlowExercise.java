package com.lld.designpatterns.behavioral.template.exercise;

/**
 * EXERCISE: Payment processing flow (Template Method)
 *
 * Problem:
 * Card and UPI payments follow the SAME steps:
 *   1. validate the request   2. check fraud   3. execute the payment (differs)
 *   4. save the transaction   5. send a receipt
 * The two classes below copy-paste this flow. They have already drifted apart:
 * UpiPaymentFlow forgot the fraud check! A NetBanking flow is coming next.
 *
 * Goal: put the fixed sequence in ONE place and let each payment type supply only what differs.
 */
public class PaymentFlowExercise {

    // TODO: Create an abstract PaymentFlow with a final process(String userId, double amount) template method.
    // TODO: Move the common steps (validate, fraudCheck, saveTransaction, sendReceipt) into it.
    // TODO: Make executePayment(...) abstract, so each subclass implements only that step.
    // TODO: Add an optional hook (e.g. applyConvenienceFee) that only CardPaymentFlow overrides.
    // TODO: Add NetBankingPaymentFlow and confirm it automatically gets the fraud check.
    static class CardPaymentFlow {
        void process(String userId, double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Invalid amount");
            System.out.println("Fraud check for " + userId);
            double fee = amount * 0.02;
            System.out.println("Charging card " + (amount + fee) + " (incl. 2% fee)");
            System.out.println("Saved transaction for " + userId);
            System.out.println("Receipt sent to " + userId);
        }
    }

    static class UpiPaymentFlow {
        void process(String userId, double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Invalid amount");
            // BUG: fraud check missing, the copy-paste drifted
            System.out.println("Sending UPI collect request for " + amount);
            System.out.println("Saved transaction for " + userId);
            System.out.println("Receipt sent to " + userId);
        }
    }

    public static void main(String[] args) {
        new CardPaymentFlow().process("USR-1", 1000);
        System.out.println("---");
        new UpiPaymentFlow().process("USR-2", 500);
    }
}
