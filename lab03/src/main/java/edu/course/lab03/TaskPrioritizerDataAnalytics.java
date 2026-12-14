package edu.course.lab03;

import java.util.List;
import java.util.stream.Collectors;

public class TaskPrioritizerDataAnalytics {

    private final TaskPrioritizer prioritizer;

    public TaskPrioritizerDataAnalytics(TaskPrioritizer prioritizer) {
        this.prioritizer = prioritizer;
    }

    public List<ProjectTask> sortByPriority(List<ProjectTask> tasks) {
        List<ProjectTask> sorted = new java.util.ArrayList<>(tasks);
        sorted.sort((a, b) -> {
            ProjectTask selected = prioritizer.selectMorePriority(a, b);
            return selected.equals(a) ? -1 : 1;
        });
        return sorted;
    }

    public static List<ProjectTask> sortByPriority(List<ProjectTask> tasks, PriorityPolicy... policies) {
        TaskPrioritizer prioritizer = new TaskPrioritizer(policies);
        TaskPrioritizerDataAnalytics analytics = new TaskPrioritizerDataAnalytics(prioritizer);
        return analytics.sortByPriority(tasks);
    }
}