package com.lld.solid.lsp.example;

import java.util.List;

/**
 * ✅ GOOD: refund is only promised by types that can actually refund.
 * Every subtype keeps every promise of its parent type.
 */
public class Good {

    interface Payment {
        void pay(double amount);
    }

    interface RefundablePayment extends Payment {
        void refund(double amount);
    }

    static class CardPayment implements RefundablePayment {
        public void pay(double amount) { System.out.println("Card paid " + amount); }
        public void refund(double amount) { System.out.println("Card refunded " + amount); }
    }

    static class GiftCardPayment implements Payment {   // makes no refund promise
        public void pay(double amount) { System.out.println("Gift card paid " + amount); }
    }

    public static void main(String[] args) {
        List<Payment> payments = List.of(new CardPayment(), new GiftCardPayment());
        payments.forEach(p -> p.pay(100));               // safe for all

        List<RefundablePayment> refundables = List.of(new CardPayment());
        refundables.forEach(p -> p.refund(100));         // safe, enforced by the compiler
    }
}
