package com.lld.designpatterns.structural.decorator.exercise;

/**
 * EXERCISE: Checkout price pipeline (Decorator)
 *
 * Problem:
 * The final price of a cart is computed by one class with boolean flags:
 * applyCoupon, applyGst, addShipping, addGiftWrap. Every new rule
 * (festival discount, COD fee, ...) adds another flag and another if, and the
 * ORDER of rules matters (discount must come before tax) but is buried in the code.
 *
 * Goal: make each pricing rule a decorator you can stack in any combination and order.
 */
public class PriceCalculatorExercise {

    // TODO: Create a PriceCalculator interface with double calculate().
    // TODO: Create a BasePrice implementation that returns the cart subtotal.
    // TODO: Create decorators: CouponDiscount(percent), Gst(18%), ShippingFee(flat), GiftWrap(flat).
    // TODO: In main(), build the same price as below by stacking decorators.
    // TODO: Add a CodFee decorator without modifying any existing class.
    static class CheckoutPriceCalculator {

        double calculate(double subtotal, boolean applyCoupon, boolean applyGst,
                         boolean addShipping, boolean addGiftWrap) {
            double price = subtotal;
            if (applyCoupon) {
                price = price * 0.90;          // 10% coupon
            }
            if (applyGst) {
                price = price * 1.18;          // 18% GST
            }
            if (addShipping) {
                price = price + 49;
            }
            if (addGiftWrap) {
                price = price + 25;
            }
            return price;
        }
    }

    public static void main(String[] args) {
        double total = new CheckoutPriceCalculator().calculate(1000, true, true, true, false);
        System.out.printf("Total: %.2f%n", total);
    }
}
