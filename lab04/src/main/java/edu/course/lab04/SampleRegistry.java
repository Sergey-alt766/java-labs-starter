package edu.course.lab04;

import java.util.HashMap;

/**
 * Registry for DataSample objects using HashMap with SampleId as key.
 */
public class SampleRegistry {
    private final ChainedHashTable<SampleId, DataSample> registry;

    public SampleRegistry() {
        this.registry = new ChainedHashTable<>();
    }

    public void add(SampleId id, DataSample sample) {
        registry.put(id, sample);
    }

    public DataSample get(SampleId id) {
        return registry.get(id);
    }

    public boolean contains(SampleId id) {
        return registry.get(id) != null;
    }

    public void remove(SampleId id) {
        registry.remove(id);
    }

    public int size() {
        return registry.size();
    }
}