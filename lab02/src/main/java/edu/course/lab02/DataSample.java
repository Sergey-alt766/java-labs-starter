package edu.course.lab02;

public class DataSample {

    private final String id;
    private final String label;
    private final SampleStatus status;
    private final double[] features;

    public DataSample(String id, String label, SampleStatus status, double[] features) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Идентификатор не должен быть null или пустым");
        }
        if (label == null || label.isEmpty()) {
            throw new IllegalArgumentException("Метка не должна быть null или пустой");
        }
        if (status == null) {
            throw new IllegalArgumentException("Статус не должен быть null");
        }
        if (features == null) {
            throw new IllegalArgumentException("Признаки не должны быть null");
        }
        this.id = id;
        this.label = label;
        this.status = status;
        this.features = new double[features.length];
        System.arraycopy(features, 0, this.features, 0, features.length);
    }

    public double[] getFeatures() {
        double[] copy = new double[features.length];
        System.arraycopy(features, 0, copy, 0, features.length);
        return copy;
    }

    public DataSample normalizeFeatures() {
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;

        for (double f : features) {
            if (f < min) min = f;
            if (f > max) max = f;
        }

        double[] normalized = new double[features.length];
        if (min == max) {
            return new DataSample(id, label, status, normalized);
        }

        for (int i = 0; i < features.length; i++) {
            normalized[i] = (features[i] - min) / (max - min);
        }

        return new DataSample(id, label, status, normalized);
    }

    public double[] getAverageFeatures() {
        double sum = 0;
        for (double f : features) {
            sum += f;
        }
        double average = sum / features.length;
        double[] result = new double[features.length];
        java.util.Arrays.fill(result, average);
        return result;
    }

    public String getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public SampleStatus getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DataSample that = (DataSample) o;
        if (!java.util.Arrays.equals(features, that.features)) return false;
        return id.equals(that.id) && label.equals(that.label) && status == that.status;
    }

    @Override
    public int hashCode() {
        int result = id.hashCode();
        result = 31 * result + label.hashCode();
        result = 31 * result + status.hashCode();
        result = 31 * result + java.util.Arrays.hashCode(features);
        return result;
    }

    @Override
    public String toString() {
        return "DataSample{" +
                "id='" + id + '\'' +
                ", label='" + label + '\'' +
                ", status=" + status +
                ", features=" + java.util.Arrays.toString(features) +
                '}';
    }
}
