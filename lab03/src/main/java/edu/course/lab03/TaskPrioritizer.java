package edu.course.lab03;

import java.util.ArrayList;
import java.util.List;

public class TaskPrioritizer {

    private final List<PriorityPolicy> policies;

    public TaskPrioritizer(PriorityPolicy... policies) {
        this.policies = new ArrayList<>();
        for (PriorityPolicy policy : policies) {
            this.policies.add(policy);
        }
    }

    public TaskPrioritizer() {
        this.policies = new ArrayList<>();
    }

    public void addPolicy(PriorityPolicy policy) {
        this.policies.add(policy);
    }

    public ProjectTask selectMorePriority(ProjectTask a, ProjectTask b) {
        for (PriorityPolicy policy : policies) {
            int priorityA = policy.calculatePriority(a);
            int priorityB = policy.calculatePriority(b);
            if (priorityA != priorityB) {
                return priorityA > priorityB ? a : b;
            }
        }
        return a;
    }
}