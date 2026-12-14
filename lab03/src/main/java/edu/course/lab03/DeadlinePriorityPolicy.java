package edu.course.lab03;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DeadlinePriorityPolicy implements PriorityPolicy {

    @Override
    public int calculatePriority(ProjectTask task) {
        LocalDate now = LocalDate.now();
        long daysUntilDeadline = ChronoUnit.DAYS.between(now, task.getDueDate());

        if (daysUntilDeadline < 0) {
            return Integer.MAX_VALUE / 2;
        }

        return (int) daysUntilDeadline;
    }
}