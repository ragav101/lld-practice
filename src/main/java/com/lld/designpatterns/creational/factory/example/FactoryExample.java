package com.lld.designpatterns.creational.factory.example;

public class FactoryExample {

    interface NotificationSender {
        void send(String to, String message);
    }

    static class EmailSender implements NotificationSender {
        public void send(String to, String message) { System.out.println("EMAIL to " + to + ": " + message); }
    }

    static class SmsSender implements NotificationSender {
        public void send(String to, String message) { System.out.println("SMS to " + to + ": " + message); }
    }

    static class PushSender implements NotificationSender {
        public void send(String to, String message) { System.out.println("PUSH to " + to + ": " + message); }
    }

    enum Channel { EMAIL, SMS, PUSH }

    /** The ONLY place that knows the concrete classes. */
    static class NotificationFactory {
        static NotificationSender create(Channel channel) {
            return switch (channel) {
                case EMAIL -> new EmailSender();
                case SMS -> new SmsSender();
                case PUSH -> new PushSender();
            };
        }
    }

    /** The caller only knows the interface. */
    static class OrderService {
        void orderShipped(String userContact, Channel preferred) {
            NotificationSender sender = NotificationFactory.create(preferred);
            sender.send(userContact, "Your order has shipped!");
        }
    }

    public static void main(String[] args) {
        OrderService service = new OrderService();
        service.orderShipped("alice@example.com", Channel.EMAIL);
        service.orderShipped("+91-9999999999", Channel.SMS);
    }
}
