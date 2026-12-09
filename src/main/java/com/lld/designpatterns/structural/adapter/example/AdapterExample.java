package com.lld.designpatterns.structural.adapter.example;

public class AdapterExample {

    /** Target: the interface OUR code is written against. */
    interface PaymentGateway {
        boolean pay(String orderId, double amountInRupees);
    }

    /** Adaptee: a third-party SDK we can't change. Different method name, amount in paise, string status. */
    static class LegacyPaySdk {
        String makeTransaction(String reference, long amountInPaise) {
            System.out.println("LegacyPaySdk: txn " + reference + " for " + amountInPaise + " paise");
            return "SUCCESS";
        }
    }

    /** Adapter: implements our interface and translates each call to the SDK. */
    static class LegacyPayAdapter implements PaymentGateway {
        private final LegacyPaySdk sdk;

        LegacyPayAdapter(LegacyPaySdk sdk) { this.sdk = sdk; }

        @Override
        public boolean pay(String orderId, double amountInRupees) {
            long paise = Math.round(amountInRupees * 100);           // translate units
            String status = sdk.makeTransaction(orderId, paise);     // translate the method
            return "SUCCESS".equals(status);                          // translate the result
        }
    }

    /** The client only knows PaymentGateway. Switching vendors doesn't touch this class. */
    static class CheckoutService {
        private final PaymentGateway gateway;
        CheckoutService(PaymentGateway gateway) { this.gateway = gateway; }

        void checkout(String orderId, double amount) {
            System.out.println("Payment " + (gateway.pay(orderId, amount) ? "succeeded" : "failed"));
        }
    }

    public static void main(String[] args) {
        new CheckoutService(new LegacyPayAdapter(new LegacyPaySdk())).checkout("ORD-7", 499.50);
    }
}
