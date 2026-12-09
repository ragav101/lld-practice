package com.lld.designpatterns.creational.singleton.exercise;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * EXERCISE: Order ID generator (Singleton)
 *
 * Problem:
 * The order service generates IDs like "ORD-1", "ORD-2", ... Right now every
 * controller does `new OrderIdGenerator()`, so each one starts from 1 and the
 * DB rejects duplicate IDs. On top of that, the counter isn't thread-safe:
 * under concurrent requests two orders can get the same ID.
 *
 * Goal: guarantee ONE generator per JVM that hands out unique IDs under concurrency.
 */
public class IdGeneratorExercise {

    // TODO: Prevent outside code from creating instances.
    // TODO: Expose a single shared instance (pick holder idiom, double-checked locking, or enum, and say why).
    // TODO: Make nextId() thread-safe (hint: AtomicLong).
    // TODO: Update main() to use the shared instance and check that 1000 IDs are unique.
    static class OrderIdGenerator {
        private long counter = 0;

        String nextId() {
            counter++;
            return "ORD-" + counter;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Set<String> ids = java.util.Collections.synchronizedSet(new HashSet<>());
        ExecutorService pool = Executors.newFixedThreadPool(8);

        for (int i = 0; i < 1000; i++) {
            pool.submit(() -> ids.add(new OrderIdGenerator().nextId()));  // a new generator every time!
        }
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Unique IDs: " + ids.size() + " (expected 1000)");
    }
}
