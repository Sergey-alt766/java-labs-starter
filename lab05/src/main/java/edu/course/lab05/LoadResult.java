package edu.course.lab05;

import java.util.ArrayList;
import java.util.List;

public class LoadResult {

    private final List<ProjectTask> validObjects;
    private final List<ValidationError> errors;

    public LoadResult() {
        this.validObjects = new ArrayList<>();
        this.errors = new ArrayList<>();
    }

    public LoadResult(List<ProjectTask> validObjects, List<ValidationError> errors) {
        this.validObjects = validObjects != null ? validObjects : new ArrayList<>();
        this.errors = errors != null ? errors : new ArrayList<>();
    }

    public List<ProjectTask> getValidObjects() {
        return validObjects;
    }

    public List<ValidationError> getErrors() {
        return errors;
    }

    public void addValid(ProjectTask task) {
        validObjects.add(task);
    }

    public void addError(ValidationError error) {
        errors.add(error);
    }

    @Override
    public String toString() {
        return "LoadResult{valid=" + validObjects + ", errors=" + errors + '}';
    }
}
