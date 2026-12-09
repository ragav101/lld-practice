package com.lld.designpatterns.creational.singleton.example;

import java.util.Properties;

public class SingletonExample {

    /** Lazy and thread-safe without locks: the "Initialization-on-demand holder" idiom. */
    static final class AppConfig {
        private final Properties props = new Properties();

        private AppConfig() {                              // 1. private constructor
            System.out.println("Loading config (happens once)...");
            props.setProperty("db.url", "jdbc:postgresql://localhost:5432/app");
            props.setProperty("payment.timeout.ms", "3000");
        }

        private static class Holder {                      // 2. loaded only on first getInstance()
            private static final AppConfig INSTANCE = new AppConfig();
        }

        static AppConfig getInstance() {                   // 3. global access point
            return Holder.INSTANCE;
        }

        String get(String key) { return props.getProperty(key); }
    }

    /** Simplest option: the JVM guarantees one instance, and it is safe against reflection and serialization. */
    enum MetricsRegistry {
        INSTANCE;

        private int requestCount;

        synchronized void increment() { requestCount++; }
        synchronized int count() { return requestCount; }
    }

    public static void main(String[] args) {
        AppConfig a = AppConfig.getInstance();
        AppConfig b = AppConfig.getInstance();
        System.out.println("Same instance? " + (a == b));
        System.out.println("db.url = " + a.get("db.url"));

        MetricsRegistry.INSTANCE.increment();
        MetricsRegistry.INSTANCE.increment();
        System.out.println("Requests = " + MetricsRegistry.INSTANCE.count());
    }
}
