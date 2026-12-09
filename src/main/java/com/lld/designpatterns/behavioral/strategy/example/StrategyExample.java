package com.lld.designpatterns.behavioral.strategy.example;

import java.util.Map;

public class StrategyExample {

    /** The strategy interface: one algorithm, many implementations */
    interface ShippingCostStrategy {
        double cost(double weightKg);
    }

    static class StandardShipping implements ShippingCostStrategy {
        public double cost(double weightKg) { return 40 + 10 * weightKg; }
    }

    static class ExpressShipping implements ShippingCostStrategy {
        public double cost(double weightKg) { return 100 + 20 * weightKg; }
    }

    static class SameDayShipping implements ShippingCostStrategy {
        public double cost(double weightKg) { return 250 + 30 * weightKg; }
    }

    /** Context: uses a strategy without knowing which one */
    static class ShippingService {
        private final Map<String, ShippingCostStrategy> strategies;   // in Spring: inject Map<String, Bean>

        ShippingService(Map<String, ShippingCostStrategy> strategies) { this.strategies = strategies; }

        double quote(String deliveryType, double weightKg) {
            ShippingCostStrategy strategy = strategies.get(deliveryType);
            if (strategy == null) throw new IllegalArgumentException("Unknown delivery type " + deliveryType);
            return strategy.cost(weightKg);
        }
    }

    public static void main(String[] args) {
        ShippingService service = new ShippingService(Map.of(
                "STANDARD", new StandardShipping(),
                "EXPRESS", new ExpressShipping(),
                "SAME_DAY", new SameDayShipping()));

        for (String type : new String[]{"STANDARD", "EXPRESS", "SAME_DAY"}) {
            System.out.println(type + " for 2kg = " + service.quote(type, 2));
        }
    }
}
