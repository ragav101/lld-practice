package com.lld.solid.lsp.example;

import java.util.List;

/**
 * ❌ BAD: GiftCardPayment IS-A Payment on paper, but it breaks the
 * refund() contract. Code that works for Payment crashes on it.
 */
public class Bad {

    static class Payment {
        void pay(double amount) { System.out.println("Paid " + amount); }
        void refund(double amount) { System.out.println("Refunded " + amount); }
    }

    static class CardPayment extends Payment { }

    static class GiftCardPayment extends Payment {
        @Override
        void refund(double amount) {
            throw new UnsupportedOperationException("Gift cards are non-refundable");
        }
    }

    public static void main(String[] args) {
        List<Payment> payments = List.of(new CardPayment(), new GiftCardPayment());
        for (Payment p : payments) {
            p.refund(100);   // 💥 crashes on GiftCardPayment
        }
    }
}
