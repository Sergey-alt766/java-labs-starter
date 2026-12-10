package edu.course.lab04;

/**
 * IssueId class for use as HashMap key.
 */
public class IssueId {
    private String id;

    public IssueId() {
    }

    public IssueId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IssueId issueId = (IssueId) o;
        return id != null ? id.equals(issueId.id) : issueId.id == null;
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}