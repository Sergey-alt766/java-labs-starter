package edu.course.lab03;

/**
 * Percentage discount policy.
 */
public class PercentDiscount implements DiscountPolicy {
    private final int percentage;

    public PercentDiscount(int percentage) {
        this.percentage = percentage;
    }

    @Override
    public double apply(double price) {
        return price * (100 - percentage) / 100.0;
    }
}