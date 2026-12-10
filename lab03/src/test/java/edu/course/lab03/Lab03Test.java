package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class Lab03Test {

    @Test
    void testNoDiscount() {
        DiscountPolicy policy = new NoDiscount();
        PriceCalculator calculator = new PriceCalculator(policy);

        assertEquals(100.0, calculator.calculate(100.0));
    }

    @Test
    void testPercentDiscount() {
        DiscountPolicy policy = new PercentDiscount(20);
        PriceCalculator calculator = new PriceCalculator(policy);

        assertEquals(80.0, calculator.calculate(100.0));
    }

    @Test
    void testEffortPriorityPolicy() {
        ProjectTask task = new ProjectTask("1", "Task", "IN_PROGRESS", 3);
        PriorityPolicy policy = new EffortPriorityPolicy();
        TaskPrioritizer prioritizer = new TaskPrioritizer(policy);

        assertEquals(2, prioritizer.calculatePriority(task));
    }

    @Test
    void testStatusPriorityPolicy() {
        ProjectTask task = new ProjectTask("2", "Task", "NEW", 5);
        PriorityPolicy policy = new StatusPriorityPolicy();
        TaskPrioritizer prioritizer = new TaskPrioritizer(policy);

        assertEquals(1, prioritizer.calculatePriority(task));
    }

    @Test
    void testMinMaxNormalization() {
        NormalizationStrategy strategy = new MinMaxNormalization();
        FeatureProcessor processor = new FeatureProcessor(strategy);

        double[] values = {1.0, 2.0, 3.0, 4.0, 5.0};
        double[] normalized = processor.process(values);

        assertEquals(0.0, normalized[0], 0.001);
        assertEquals(1.0, normalized[4], 0.001);
    }

    @Test
    void testMeanCenteringNormalization() {
        NormalizationStrategy strategy = new MeanCenteringNormalization();
        FeatureProcessor processor = new FeatureProcessor(strategy);

        double[] values = {1.0, 2.0, 3.0, 4.0, 5.0};
        double[] normalized = processor.process(values);

        assertEquals(-2.0, normalized[0], 0.001);
        assertEquals(0.0, normalized[2], 0.001);
        assertEquals(2.0, normalized[4], 0.001);
    }
}