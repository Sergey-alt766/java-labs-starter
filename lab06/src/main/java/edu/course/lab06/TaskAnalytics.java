package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class TaskAnalytics {

    public Map<TaskStatus, Long> countByStatus(List<ProjectTask> tasks) {
        Map<TaskStatus, Long> counts = new LinkedHashMap<>();
        for (ProjectTask task : tasks) {
            counts.put(task.getStatus(), counts.getOrDefault(task.getStatus(), 0L) + 1);
        }
        return counts;
    }

    public Set<String> uniqueCategories(List<ProjectTask> tasks) {
        Set<String> categories = new LinkedHashSet<>();
        for (ProjectTask task : tasks) {
            categories.add(task.getCategory());
        }
        return categories;
    }

    public List<ProjectTask> sortedByHoursAndId(List<ProjectTask> tasks) {
        List<ProjectTask> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator.comparingInt(ProjectTask::getEstimatedHours)
                .thenComparing(ProjectTask::getId));
        return sorted;
    }
}
