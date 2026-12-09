package com.lld.solid.ocp.example;

/**
 * ✅ GOOD: to add a new discount you add a new class.
 * Existing code is never touched.
 */
public class Good {

    interface DiscountPolicy {
        double apply(double amount);
    }

    static class RegularDiscount implements DiscountPolicy {
        public double apply(double amount) { return amount; }
    }

    static class PremiumDiscount implements DiscountPolicy {
        public double apply(double amount) { return amount * 0.90; }
    }

    static class VipDiscount implements DiscountPolicy {
        public double apply(double amount) { return amount * 0.80; }
    }

    // Extension: a new class. No existing class changed.
    static class EmployeeDiscount implements DiscountPolicy {
        public double apply(double amount) { return amount * 0.70; }
    }

    static class DiscountCalculator {               // closed for modification
        double calculate(DiscountPolicy policy, double amount) {
            return policy.apply(amount);
        }
    }

    public static void main(String[] args) {
        DiscountCalculator calc = new DiscountCalculator();
        System.out.println("VIP pays: " + calc.calculate(new VipDiscount(), 1000));
        System.out.println("Employee pays: " + calc.calculate(new EmployeeDiscount(), 1000));
    }
}
