package edu.course.lab04;

/**
 * SampleId class for use as HashMap key.
 */
public class SampleId {
    private String id;

    public SampleId() {
    }

    public SampleId(String id) {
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
        SampleId sampleId = (SampleId) o;
        return id != null ? id.equals(sampleId.id) : sampleId.id == null;
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}