package edu.course.lab03;

/**
 * Priority policy based on task status.
 */
public class StatusPriorityPolicy implements PriorityPolicy {
    @Override
    public int calculatePriority(ProjectTask task) {
        return switch (task.getStatus()) {
            case "NEW" -> 1;
            case "IN_PROGRESS" -> 2;
            case "DONE" -> 3;
            default -> 2;
        };
    }
}