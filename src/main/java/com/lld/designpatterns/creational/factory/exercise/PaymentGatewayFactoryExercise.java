package com.lld.designpatterns.creational.factory.exercise;

/**
 * EXERCISE: Region-based payment gateway (Factory)
 *
 * Problem:
 * Your e-commerce backend serves India, the US and Europe. Each region uses a
 * different gateway (Razorpay, Stripe, Adyen). Today CheckoutService AND
 * RefundService both contain the same if/else that picks and creates the gateway.
 * Adding Brazil (with a "PagSeguro" gateway) means editing both services, and
 * someone already forgot to update RefundService once.
 *
 * Goal: put gateway creation in one factory, so services depend only on an interface.
 */
public class PaymentGatewayFactoryExercise {

    static class RazorpayGateway {
        void charge(double amount) { System.out.println("Razorpay charged INR " + amount); }
        void refund(double amount) { System.out.println("Razorpay refunded INR " + amount); }
    }

    static class StripeGateway {
        void charge(double amount) { System.out.println("Stripe charged USD " + amount); }
        void refund(double amount) { System.out.println("Stripe refunded USD " + amount); }
    }

    static class AdyenGateway {
        void charge(double amount) { System.out.println("Adyen charged EUR " + amount); }
        void refund(double amount) { System.out.println("Adyen refunded EUR " + amount); }
    }

    // TODO: Create a PaymentGateway interface (charge, refund) and make all gateways implement it.
    // TODO: Create a PaymentGatewayFactory with a method like create(String region).
    // TODO: Replace the duplicated if/else in both services with a call to the factory.
    // TODO: Add a PagSeguroGateway for "BR" and confirm only the factory changes.
    static class CheckoutService {
        void checkout(String region, double amount) {
            if (region.equals("IN")) {
                new RazorpayGateway().charge(amount);
            } else if (region.equals("US")) {
                new StripeGateway().charge(amount);
            } else if (region.equals("EU")) {
                new AdyenGateway().charge(amount);
            } else {
                throw new IllegalArgumentException("Unsupported region " + region);
            }
        }
    }

    static class RefundService {
        void refund(String region, double amount) {
            if (region.equals("IN")) {
                new RazorpayGateway().refund(amount);
            } else if (region.equals("US")) {
                new StripeGateway().refund(amount);
            } else {
                throw new IllegalArgumentException("Unsupported region " + region);   // bug: EU forgotten
            }
        }
    }

    public static void main(String[] args) {
        new CheckoutService().checkout("EU", 120);
        new RefundService().refund("US", 50);
    }
}
