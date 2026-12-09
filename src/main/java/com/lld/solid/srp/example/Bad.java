package com.lld.solid.srp.example;

/**
 * ❌ BAD: InvoiceService has THREE reasons to change:
 * tax/pricing rules, storage and email format.
 */
public class Bad {

    static class InvoiceService {
        double calculateTotal(double amount) {
            return amount + amount * 0.18;           // pricing rule
        }

        void saveToDatabase(double total) {
            System.out.println("INSERT INTO invoices VALUES (" + total + ")"); // persistence
        }

        void sendEmail(String email, double total) {
            System.out.println("Emailing " + email + ": your invoice is " + total); // notification
        }
    }

    public static void main(String[] args) {
        InvoiceService service = new InvoiceService();
        double total = service.calculateTotal(1000);
        service.saveToDatabase(total);
        service.sendEmail("alice@example.com", total);
    }
}
