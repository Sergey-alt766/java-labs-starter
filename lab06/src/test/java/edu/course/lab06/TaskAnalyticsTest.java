package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TaskAnalyticsTest {

    private final TaskAnalytics analytics = new TaskAnalytics();

    @Test
    void emptyListProducesEmptyResults() {
        List<ProjectTask> tasks = List.of();

        assertTrue(analytics.countByStatus(tasks).isEmpty());
        assertTrue(analytics.uniqueCategories(tasks).isEmpty());
        assertTrue(analytics.sortedByHoursAndId(tasks).isEmpty());
    }

    @Test
    void countsTasksByStatus() {
        List<ProjectTask> tasks = List.of(
                task("T-1", "backend", 8, TaskStatus.READY),
                task("T-2", "backend", 4, TaskStatus.READY),
                task("T-3", "frontend", 2, TaskStatus.IN_PROGRESS),
                task("T-4", "docs", 1, TaskStatus.DONE)
        );

        Map<TaskStatus, Long> counts = analytics.countByStatus(tasks);

        assertEquals(2L, counts.get(TaskStatus.READY));
        assertEquals(1L, counts.get(TaskStatus.IN_PROGRESS));
        assertEquals(1L, counts.get(TaskStatus.DONE));
        assertEquals(3, counts.size());
    }

    @Test
    void uniqueCategoriesKeepFirstAppearanceOrder() {
        List<ProjectTask> tasks = List.of(
                task("T-1", "backend", 8, TaskStatus.READY),
                task("T-2", "frontend", 2, TaskStatus.READY),
                task("T-3", "backend", 4, TaskStatus.DONE)
        );

        Set<String> categories = analytics.uniqueCategories(tasks);

        assertEquals(List.of("backend", "frontend"), new ArrayList<>(categories));
        assertEquals(Set.of("backend", "frontend"), categories);
    }

    @Test
    void sortsByHoursThenByIdWithoutChangingInput() {
        List<ProjectTask> tasks = List.of(
                task("T-3", "backend", 8, TaskStatus.READY),
                task("T-2", "frontend", 2, TaskStatus.READY),
                task("T-1", "backend", 2, TaskStatus.DONE),
                task("T-4", "docs", 4, TaskStatus.IN_PROGRESS)
        );

        List<ProjectTask> sorted = analytics.sortedByHoursAndId(tasks);

        List<String> ids = new ArrayList<>();
        for (ProjectTask task : sorted) {
            ids.add(task.getId());
        }
        assertEquals(List.of("T-1", "T-2", "T-4", "T-3"), ids);

        List<String> originalIds = new ArrayList<>();
        for (ProjectTask task : tasks) {
            originalIds.add(task.getId());
        }
        assertEquals(List.of("T-3", "T-2", "T-1", "T-4"), originalIds);
    }

    private static ProjectTask task(String id, String category, int hours, TaskStatus status) {
        return new ProjectTask(id, "Task " + id, category, hours, status);
    }
}
