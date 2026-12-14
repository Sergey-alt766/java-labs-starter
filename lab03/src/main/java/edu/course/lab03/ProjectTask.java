package edu.course.lab03;

import java.time.LocalDate;

public class ProjectTask {

    private final String id;
    private final String title;
    private final LocalDate dueDate;
    private TaskStatus status;
    private int estimatedHours;

    public ProjectTask(String id, String title, TaskStatus status, int estimatedHours) {
        this(id, title, status, estimatedHours, LocalDate.now().plusWeeks(2));
    }

    public ProjectTask(String id, String title, TaskStatus status, int estimatedHours, LocalDate dueDate) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Identifier cannot be null or empty");
        }
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        if (estimatedHours < 0) {
            throw new IllegalArgumentException("Estimated hours cannot be negative");
        }
        this.id = id;
        this.title = title;
        this.dueDate = dueDate;
        this.status = status;
        this.estimatedHours = estimatedHours;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public boolean isCompleted() {
        return status == TaskStatus.CLOSED;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public void increaseEstimatedHours(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Hours must be positive");
        }
        this.estimatedHours += hours;
    }

    public static int compareByEffort(ProjectTask a, ProjectTask b) {
        return Integer.compare(a.estimatedHours, b.estimatedHours);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProjectTask)) return false;
        ProjectTask that = (ProjectTask) o;
        return estimatedHours == that.estimatedHours &&
                id.equals(that.id) &&
                title.equals(that.title) &&
                status == that.status;
    }

    @Override
    public int hashCode() {
        int result = id.hashCode();
        result = 31 * result + title.hashCode();
        result = 31 * result + status.hashCode();
        result = 31 * result + estimatedHours;
        return result;
    }

    @Override
    public String toString() {
        return "ProjectTask{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", dueDate=" + dueDate +
                ", status=" + status +
                ", estimatedHours=" + estimatedHours +
                '}';
    }
}