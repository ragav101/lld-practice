package com.lld.designpatterns.behavioral.strategy.exercise;

/**
 * EXERCISE: Retry policy for calls between services (Strategy)
 *
 * Problem:
 * Order-service calls inventory-service and payment-service over HTTP. When a
 * call fails, RemoteCaller retries using a policy chosen by a String in a
 * switch: NONE, FIXED (1s every time) or EXPONENTIAL (1s, 2s, 4s, ...).
 * Ops now wants EXPONENTIAL_WITH_JITTER to avoid thundering herds, and each
 * downstream service should be able to use a different policy.
 *
 * Goal: turn each retry policy into a strategy that can be swapped per caller.
 */
public class RetryPolicyExercise {

    // TODO: Create a RetryPolicy interface, e.g. long delayMs(int attempt) and int maxAttempts().
    // TODO: Implement NoRetry, FixedDelayRetry and ExponentialBackoffRetry.
    // TODO: Inject a RetryPolicy into RemoteCaller's constructor and remove the switch.
    // TODO: Add ExponentialWithJitterRetry without changing RemoteCaller.
    static class RemoteCaller {
        private final String policy;
        RemoteCaller(String policy) { this.policy = policy; }

        void call(String service) {
            int maxAttempts = policy.equals("NONE") ? 1 : 4;
            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                boolean success = attempt == 3;   // simulate: succeeds on 3rd try
                System.out.println("Calling " + service + " (attempt " + attempt + ") -> " + (success ? "OK" : "FAILED"));
                if (success) return;

                long delayMs = switch (policy) {
                    case "NONE" -> 0;
                    case "FIXED" -> 1000;
                    case "EXPONENTIAL" -> 1000L * (1L << (attempt - 1));
                    default -> throw new IllegalArgumentException("Unknown policy " + policy);
                };
                System.out.println("  waiting " + delayMs + "ms before retry");   // (no real sleep, to keep it fast)
            }
        }
    }

    public static void main(String[] args) {
        new RemoteCaller("EXPONENTIAL").call("inventory-service");
        new RemoteCaller("FIXED").call("payment-service");
    }
}
