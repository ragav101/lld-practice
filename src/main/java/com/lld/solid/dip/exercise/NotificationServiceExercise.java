package com.lld.solid.dip.exercise;

/**
 * EXERCISE: Payment confirmation (DIP)
 *
 * Problem:
 * After a successful payment, PaymentConfirmationService calls Razorpay to
 * fetch the receipt and sends a confirmation email via SMTP. Both are
 * created with "new" inside the service. The team now wants to:
 *   1) switch from Razorpay to Stripe for some regions
 *   2) unit test the service without hitting real APIs
 * Neither is possible right now.
 *
 * Goal: make the service depend on abstractions and receive them via the constructor.
 */
public class NotificationServiceExercise {

    static class RazorpayClient {
        String fetchReceipt(String paymentId) { return "Razorpay receipt for " + paymentId; }
    }

    static class SmtpEmailClient {
        void send(String to, String body) { System.out.println("SMTP -> " + to + ": " + body); }
    }

    // TODO: Introduce a PaymentGateway interface (fetchReceipt) and an EmailClient interface (send).
    // TODO: Make RazorpayClient and SmtpEmailClient implement them.
    // TODO: Inject both into PaymentConfirmationService through its constructor (final fields).
    // TODO: Add a StripeClient and use it from main() without changing the service.
    static class PaymentConfirmationService {
        private final RazorpayClient gateway = new RazorpayClient();
        private final SmtpEmailClient emailClient = new SmtpEmailClient();

        void confirm(String paymentId, String customerEmail) {
            String receipt = gateway.fetchReceipt(paymentId);
            emailClient.send(customerEmail, "Payment successful. " + receipt);
        }
    }

    public static void main(String[] args) {
        new PaymentConfirmationService().confirm("PAY-42", "carol@example.com");
    }
}
