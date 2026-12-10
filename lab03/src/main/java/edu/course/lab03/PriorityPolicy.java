package edu.course.lab03;

/**
 * Priority policy interface for calculating task priority.
 */
public interface PriorityPolicy {
    int calculatePriority(ProjectTask task);
}