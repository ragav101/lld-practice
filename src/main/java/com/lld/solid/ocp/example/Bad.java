package com.lld.solid.ocp.example;

/**
 * ❌ BAD: every new customer type means editing this class
 * and risking a bug in the types that already work.
 */
public class Bad {

    static class DiscountCalculator {
        double apply(String customerType, double amount) {
            if (customerType.equals("REGULAR")) {
                return amount;
            } else if (customerType.equals("PREMIUM")) {
                return amount * 0.90;
            } else if (customerType.equals("VIP")) {
                return amount * 0.80;
            }
            // New type "EMPLOYEE"? Edit this method again...
            throw new IllegalArgumentException("Unknown type: " + customerType);
        }
    }

    public static void main(String[] args) {
        DiscountCalculator calc = new DiscountCalculator();
        System.out.println("VIP pays: " + calc.apply("VIP", 1000));
    }
}
