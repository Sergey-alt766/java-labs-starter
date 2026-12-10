package edu.course.lab04;

/**
 * DataSample class for lab04.
 */
public class DataSample {
    private String id;
    private String label;
    private String status;
    private double[] features;

    public DataSample() {
    }

    public DataSample(String id, String label, String status, double[] features) {
        this.id = id;
        this.label = label;
        this.status = status;
        this.features = features;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double[] getFeatures() {
        return features;
    }

    public void setFeatures(double[] features) {
        this.features = features;
    }
}