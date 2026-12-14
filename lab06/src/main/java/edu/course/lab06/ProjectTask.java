package edu.course.lab06;

import java.util.Objects;

public final class ProjectTask {

    private final String id;
    private final String title;
    private final String category;
    private final int estimatedHours;
    private final TaskStatus status;

    public ProjectTask(String id, String title, String category,
                       int estimatedHours, TaskStatus status) {
        this.id = Objects.requireNonNull(id, "id");
        this.title = Objects.requireNonNull(title, "title");
        this.category = Objects.requireNonNull(category, "category");
        if (estimatedHours < 0) {
            throw new IllegalArgumentException("estimatedHours must be non-negative");
        }
        this.estimatedHours = estimatedHours;
        this.status = Objects.requireNonNull(status, "status");
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public TaskStatus getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectTask)) {
            return false;
        }
        ProjectTask that = (ProjectTask) o;
        return estimatedHours == that.estimatedHours
                && id.equals(that.id)
                && title.equals(that.title)
                && category.equals(that.category)
                && status == that.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, category, estimatedHours, status);
    }

    @Override
    public String toString() {
        return "ProjectTask{id='" + id + "', category='" + category
                + "', hours=" + estimatedHours + ", status=" + status + '}';
    }
}
