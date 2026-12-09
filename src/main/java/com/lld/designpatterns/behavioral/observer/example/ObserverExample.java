package com.lld.designpatterns.behavioral.observer.example;

import java.util.ArrayList;
import java.util.List;

public class ObserverExample {

    record OrderPlacedEvent(String orderId, String customerEmail, double amount) { }

    /** Observer */
    interface OrderEventListener {
        void onOrderPlaced(OrderPlacedEvent event);
    }

    /** Subject: knows nothing about email, inventory or analytics */
    static class OrderService {
        private final List<OrderEventListener> listeners = new ArrayList<>();

        void subscribe(OrderEventListener listener) { listeners.add(listener); }

        void placeOrder(String orderId, String email, double amount) {
            System.out.println("Order " + orderId + " saved");
            OrderPlacedEvent event = new OrderPlacedEvent(orderId, email, amount);
            listeners.forEach(l -> l.onOrderPlaced(event));          // notify everyone
        }
    }

    static class EmailListener implements OrderEventListener {
        public void onOrderPlaced(OrderPlacedEvent e) {
            System.out.println("  [Email] confirmation sent to " + e.customerEmail());
        }
    }

    static class InventoryListener implements OrderEventListener {
        public void onOrderPlaced(OrderPlacedEvent e) {
            System.out.println("  [Inventory] stock reserved for " + e.orderId());
        }
    }

    static class AnalyticsListener implements OrderEventListener {
        public void onOrderPlaced(OrderPlacedEvent e) {
            System.out.println("  [Analytics] revenue += " + e.amount());
        }
    }

    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        orderService.subscribe(new EmailListener());
        orderService.subscribe(new InventoryListener());
        orderService.subscribe(new AnalyticsListener());   // add more listeners, and OrderService never changes

        orderService.placeOrder("ORD-101", "alice@example.com", 2499);
    }
}
