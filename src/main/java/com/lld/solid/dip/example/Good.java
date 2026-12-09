package com.lld.solid.dip.example;

/**
 * ✅ GOOD: OrderService depends on interfaces, and implementations are injected
 * through the constructor. This is exactly what Spring does for you.
 */
public class Good {

    interface OrderRepository { void save(String orderId); }
    interface Notifier { void notify(String msg); }

    static class PostgresOrderRepository implements OrderRepository {
        public void save(String orderId) { System.out.println("Postgres: saved " + orderId); }
    }

    static class SmsNotifier implements Notifier {
        public void notify(String msg) { System.out.println("SMS: " + msg); }
    }

    static class OrderService {
        private final OrderRepository repository;
        private final Notifier notifier;

        OrderService(OrderRepository repository, Notifier notifier) {   // constructor injection
            this.repository = repository;
            this.notifier = notifier;
        }

        void placeOrder(String orderId) {
            repository.save(orderId);
            notifier.notify("Order " + orderId + " placed");
        }
    }

    public static void main(String[] args) {
        // In Spring the container does this wiring. In a test you'd pass fakes or mocks.
        OrderService service = new OrderService(new PostgresOrderRepository(), new SmsNotifier());
        service.placeOrder("ORD-1");
    }
}
