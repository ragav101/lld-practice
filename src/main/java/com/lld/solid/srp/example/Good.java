package com.lld.solid.srp.example;

/**
 * ✅ GOOD: each class has ONE job. The service only coordinates them.
 */
public class Good {

    static class InvoiceCalculator {                  // changes when tax rules change
        double calculateTotal(double amount) {
            return amount + amount * 0.18;
        }
    }

    static class InvoiceRepository {                  // changes when storage changes
        void save(double total) {
            System.out.println("INSERT INTO invoices VALUES (" + total + ")");
        }
    }

    static class InvoiceNotifier {                    // changes when email format changes
        void send(String email, double total) {
            System.out.println("Emailing " + email + ": your invoice is " + total);
        }
    }

    static class InvoiceService {                     // coordinates, no real logic of its own
        private final InvoiceCalculator calculator = new InvoiceCalculator();
        private final InvoiceRepository repository = new InvoiceRepository();
        private final InvoiceNotifier notifier = new InvoiceNotifier();

        void createInvoice(String email, double amount) {
            double total = calculator.calculateTotal(amount);
            repository.save(total);
            notifier.send(email, total);
        }
    }

    public static void main(String[] args) {
        new InvoiceService().createInvoice("alice@example.com", 1000);
    }
}
