package edu.course.lab03;

/**
 * Project task class for lab03.
 */
public class ProjectTask {
    private String id;
    private String title;
    private String status;
    private int estimatedHours;

    public ProjectTask() {
        this.status = "NEW";
    }

    public ProjectTask(String id, String title, String status, int estimatedHours) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.estimatedHours = estimatedHours;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public void setEstimatedHours(int estimatedHours) {
        this.estimatedHours = estimatedHours;
    }
}