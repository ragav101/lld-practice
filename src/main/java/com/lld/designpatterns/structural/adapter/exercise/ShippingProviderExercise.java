package com.lld.designpatterns.structural.adapter.exercise;

/**
 * EXERCISE: Integrating a new courier (Adapter)
 *
 * Problem:
 * Your order service ships packages through the ShippingProvider interface.
 * The business signed a deal with "QuickShip", whose SDK (below) is
 * completely different:
 *   - weight in GRAMS (you use kilograms)
 *   - address as one pipe-separated string "street|city|pincode"
 *   - returns a numeric code (0 = OK, anything else = error) and a tracking ID via a separate call
 * You can't modify the SDK, and FulfillmentService must not know QuickShip exists.
 *
 * Goal: make QuickShip usable wherever a ShippingProvider is expected.
 */
public class ShippingProviderExercise {

    record Address(String street, String city, String pincode) { }

    /** Your domain interface. Don't change it. */
    interface ShippingProvider {
        /** @return tracking ID */
        String ship(String orderId, double weightKg, Address address);
    }

    /** Third-party SDK. Don't change it. */
    static class QuickShipSdk {
        private String lastTracking;

        int createConsignment(String ref, int grams, String pipeAddress) {
            System.out.println("QuickShip: " + ref + ", " + grams + "g -> " + pipeAddress);
            lastTracking = "QS-" + ref.hashCode();
            return 0;
        }

        String lastTrackingNumber() { return lastTracking; }
    }

    // TODO: Create a QuickShipAdapter that implements ShippingProvider and wraps QuickShipSdk.
    // TODO: Convert kg -> grams and Address -> "street|city|pincode".
    // TODO: Throw an exception if the SDK returns a non-zero code; otherwise return the tracking number.
    // TODO: Pass the adapter into FulfillmentService in main() (replace the null).
    static class FulfillmentService {
        private final ShippingProvider provider;
        FulfillmentService(ShippingProvider provider) { this.provider = provider; }

        void fulfil(String orderId) {
            String tracking = provider.ship(orderId, 1.25, new Address("12 MG Road", "Bengaluru", "560001"));
            System.out.println("Shipped " + orderId + ", tracking " + tracking);
        }
    }

    public static void main(String[] args) {
        ShippingProvider provider = null;   // TODO: replace with your adapter
        if (provider == null) {
            System.out.println("No ShippingProvider yet: implement QuickShipAdapter first.");
            return;
        }
        new FulfillmentService(provider).fulfil("ORD-99");
    }
}
