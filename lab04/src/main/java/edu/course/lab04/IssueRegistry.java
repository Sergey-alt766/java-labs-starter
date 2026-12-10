package edu.course.lab04;

import java.util.HashMap;

/**
 * Registry for Issue objects using HashMap with IssueId as key.
 */
public class IssueRegistry {
    private final ChainedHashTable<IssueId, ProjectTask> registry;

    public IssueRegistry() {
        this.registry = new ChainedHashTable<>();
    }

    public void add(IssueId id, ProjectTask task) {
        registry.put(id, task);
    }

    public ProjectTask get(IssueId id) {
        return registry.get(id);
    }

    public boolean contains(IssueId id) {
        return registry.get(id) != null;
    }

    public void remove(IssueId id) {
        registry.remove(id);
    }

    public int size() {
        return registry.size();
    }
}