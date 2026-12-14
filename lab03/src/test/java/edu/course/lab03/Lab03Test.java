package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

class Lab03Test {

    @Test
    void noDiscountReturnsSamePrice() {
        DiscountPolicy policy = new NoDiscount();
        PriceCalculator calculator = new PriceCalculator(policy);
        assertEquals(100.0, calculator.calculate(100.0), 0.001);
        assertEquals(50.0, calculator.calculate(50.0), 0.001);
    }

    @Test
    void percentDiscountCalculatedCorrectly() {
        DiscountPolicy policy20 = new PercentDiscount(20);
        PriceCalculator calculator20 = new PriceCalculator(policy20);
        assertEquals(80.0, calculator20.calculate(100.0), 0.001);
        DiscountPolicy policy10 = new PercentDiscount(10);
        PriceCalculator calculator10 = new PriceCalculator(policy10);
        assertEquals(180.0, calculator10.calculate(200.0), 0.001);
    }

    @Test
    void percentDiscountRange() {
        DiscountPolicy zero = new PercentDiscount(0);
        assertEquals(100.0, new PriceCalculator(zero).calculate(100.0), 0.001);
        DiscountPolicy hundred = new PercentDiscount(100);
        assertEquals(0.0, new PriceCalculator(hundred).calculate(100.0), 0.001);
    }

    @Test
    void percentDiscountThrowsOnNegative() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(-1));
    }

    @Test
    void percentDiscountThrowsOnGreaterThan100() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(101));
    }

    @Test
    void priceCalculatorThrowsOnNegativePrice() {
        DiscountPolicy policy = new PercentDiscount(10);
        PriceCalculator calculator = new PriceCalculator(policy);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(-10.0));
    }

    @Test
    void effortPriorityPolicyCalculatesHours() {
        EffortPriorityPolicy policy = new EffortPriorityPolicy();
        ProjectTask task1 = new ProjectTask("T1", "Task1", TaskStatus.OPEN, 5);
        ProjectTask task2 = new ProjectTask("T2", "Task2", TaskStatus.OPEN, 10);
        assertEquals(5, policy.calculatePriority(task1));
        assertEquals(10, policy.calculatePriority(task2));
    }

    @Test
    void statusPriorityPolicyCalculatesStatus() {
        StatusPriorityPolicy policy = new StatusPriorityPolicy();
        ProjectTask openTask = new ProjectTask("T1", "Task1", TaskStatus.OPEN, 0);
        ProjectTask closedTask = new ProjectTask("T2", "Task2", TaskStatus.CLOSED, 0);
        assertEquals(1, policy.calculatePriority(openTask));
        assertEquals(0, policy.calculatePriority(closedTask));
    }

    @Test
    void selectsTaskWithHigherEffortPriority() {
        PriorityPolicy effortPolicy = new EffortPriorityPolicy();
        TaskPrioritizer prioritizer = new TaskPrioritizer(effortPolicy);
        ProjectTask lowEffort = new ProjectTask("T1", "Task1", TaskStatus.OPEN, 2);
        ProjectTask highEffort = new ProjectTask("T2", "Task2", TaskStatus.OPEN, 8);
        ProjectTask selected = prioritizer.selectMorePriority(lowEffort, highEffort);
        assertEquals(highEffort, selected);
    }

    @Test
    void selectsTaskWithHigherStatusPriority() {
        PriorityPolicy statusPolicy = new StatusPriorityPolicy();
        TaskPrioritizer prioritizer = new TaskPrioritizer(statusPolicy);
        ProjectTask openTask = new ProjectTask("T1", "Task1", TaskStatus.OPEN, 1);
        ProjectTask closedTask = new ProjectTask("T2", "Task2", TaskStatus.CLOSED, 1);
        ProjectTask selected = prioritizer.selectMorePriority(openTask, closedTask);
        assertEquals(openTask, selected);
    }

    @Test
    void selectsFirstTaskWhenPrioritiesEqual() {
        PriorityPolicy effortPolicy = new EffortPriorityPolicy();
        TaskPrioritizer prioritizer = new TaskPrioritizer(effortPolicy);
        ProjectTask task1 = new ProjectTask("T1", "Task1", TaskStatus.OPEN, 5);
        ProjectTask task2 = new ProjectTask("T2", "Task2", TaskStatus.OPEN, 5);
        ProjectTask selected = prioritizer.selectMorePriority(task1, task2);
        assertEquals(task1, selected);
    }

    @Test
    void selectsTaskWithComposition() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(
                new EffortPriorityPolicy(),
                new StatusPriorityPolicy()
        );
        ProjectTask taskWithHighEffortLowStatus = new ProjectTask("T1", "Task1", TaskStatus.OPEN, 10);
        ProjectTask taskWithLowEffortHighStatus = new ProjectTask("T2", "Task2", TaskStatus.CLOSED, 1);

        ProjectTask selected1 = prioritizer.selectMorePriority(
                taskWithHighEffortLowStatus,
                taskWithLowEffortHighStatus
        );
        assertEquals(taskWithHighEffortLowStatus, selected1,
                "EffortPriorityPolicy should be tried first");
    }

    @Test
    void selectsTaskWithMethodReference() {
        PriorityPolicy effortPolicy2 = (ProjectTask t) -> t.getEstimatedHours();
        TaskPrioritizer prioritizer = new TaskPrioritizer(effortPolicy2);
        ProjectTask task1 = new ProjectTask("T1", "Task1", TaskStatus.OPEN, 5);
        ProjectTask task2 = new ProjectTask("T2", "Task2", TaskStatus.OPEN, 8);
        ProjectTask selected = prioritizer.selectMorePriority(task1, task2);
        assertEquals(task2, selected, "Task with higher estimatedHours should be selected");
    }

    @Test
    void clientCanUseDifferentPolicies() {
        PriorityPolicy effort = new EffortPriorityPolicy();
        PriorityPolicy status = new StatusPriorityPolicy();
        TaskPrioritizer prioritizerEffort = new TaskPrioritizer(effort);
        TaskPrioritizer prioritizerStatus = new TaskPrioritizer(status);

        ProjectTask taskA = new ProjectTask("A", "Task A", TaskStatus.OPEN, 10);
        ProjectTask taskB = new ProjectTask("B", "Task B", TaskStatus.CLOSED, 3);

        ProjectTask selectedEffort = prioritizerEffort.selectMorePriority(taskA, taskB);
        ProjectTask selectedStatus = prioritizerStatus.selectMorePriority(taskA, taskB);

        assertEquals(taskA, selectedEffort, "Effort policy should select task with higher estimatedHours");
        assertEquals(taskA, selectedStatus, "Status policy should select OPEN task");
    }

    @Test
    void deadlinePriorityPolicyCalculatesDays() {
        LocalDate nearDeadline = LocalDate.now().plusDays(3);
        LocalDate farDeadline = LocalDate.now().plusDays(10);

        ProjectTask urgentTask = new ProjectTask("T1", "Urgent Task", TaskStatus.OPEN, 5, nearDeadline);
        ProjectTask regularTask = new ProjectTask("T2", "Regular Task", TaskStatus.OPEN, 5, farDeadline);

        DeadlinePriorityPolicy deadlinePolicy = new DeadlinePriorityPolicy();
        int urgentPriority = deadlinePolicy.calculatePriority(urgentTask);
        int regularPriority = deadlinePolicy.calculatePriority(regularTask);

        assertTrue(urgentPriority < regularPriority,
                "Task with nearer deadline should have higher priority (lower number)");
    }
}
