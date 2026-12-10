package edu.course.lab02;

public class DataSample {
    private String id;
    private String label;
    private SampleStatus status;
    private double[] features;

    public DataSample() {
        this.status = SampleStatus.READY;
    }

    public DataSample(String id, String label, SampleStatus status, double[] features) {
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

    public SampleStatus getStatus() {
        return status;
    }

    public void setStatus(SampleStatus status) {
        this.status = status;
    }

    public double[] getFeatures() {
        return features;
    }

    public void setFeatures(double[] features) {
        this.features = features;
    }
}