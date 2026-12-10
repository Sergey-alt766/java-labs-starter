package edu.course.lab03;

/**
 * No discount policy - returns the original price.
 */
public class NoDiscount implements DiscountPolicy {
    @Override
    public double apply(double price) {
        return price;
    }
}