package edu.course.lab05;

import java.util.Objects;

public class ProjectTask {

    private final String id;
    private final String title;
    private final String category;
    private final int estimatedHours;
    private final TaskStatus status;

    public ProjectTask(String id, String title, String category, int estimatedHours, TaskStatus status) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.estimatedHours = estimatedHours;
        this.status = status;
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
    public String toString() {
        return "ProjectTask{id='" + id + "', title='" + title + "', category='" + category
                + "', hours=" + estimatedHours + ", status=" + status + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectTask)) {
            return false;
        }
        ProjectTask task = (ProjectTask) o;
        return estimatedHours == task.estimatedHours
                && Objects.equals(id, task.id)
                && Objects.equals(title, task.title)
                && Objects.equals(category, task.category)
                && status == task.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, category, estimatedHours, status);
    }
}
