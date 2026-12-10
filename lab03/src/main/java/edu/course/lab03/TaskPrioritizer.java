package edu.course.lab03;

/**
 * Task prioritizer using a priority policy.
 */
public class TaskPrioritizer {
    private final PriorityPolicy priorityPolicy;

    public TaskPrioritizer(PriorityPolicy priorityPolicy) {
        this.priorityPolicy = priorityPolicy;
    }

    public int calculatePriority(ProjectTask task) {
        return priorityPolicy.calculatePriority(task);
    }
}