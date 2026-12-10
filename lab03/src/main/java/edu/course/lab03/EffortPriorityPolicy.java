package edu.course.lab03;

/**
 * Priority policy based on estimated effort/hours.
 */
public class EffortPriorityPolicy implements PriorityPolicy {
    @Override
    public int calculatePriority(ProjectTask task) {
        int hours = task.getEstimatedHours();
        if (hours <= 2) {
            return 1; // High priority - small task
        } else if (hours <= 5) {
            return 2; // Medium priority
        } else {
            return 3; // Low priority - large task
        }
    }
}