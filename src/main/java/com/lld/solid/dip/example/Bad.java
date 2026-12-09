package com.lld.solid.dip.example;

/**
 * ❌ BAD: the high-level OrderService creates its own low-level dependencies.
 * You can't switch to Postgres/SMS or test it without a real DB and email server.
 */
public class Bad {

    static class MySqlOrderRepository {
        void save(String orderId) { System.out.println("MySQL: saved " + orderId); }
    }

    static class EmailNotifier {
        void notify(String msg) { System.out.println("Email: " + msg); }
    }

    static class OrderService {
        private final MySqlOrderRepository repository = new MySqlOrderRepository(); // tight coupling
        private final EmailNotifier notifier = new EmailNotifier();                  // tight coupling

        void placeOrder(String orderId) {
            repository.save(orderId);
            notifier.notify("Order " + orderId + " placed");
        }
    }

    public static void main(String[] args) {
        new OrderService().placeOrder("ORD-1");
    }
}
