package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IssueRegistryTest {

    @Test
    void twoDifferentInstancesOfEqualKeyFindSameValue() {
        IssueId key1 = new IssueId("PROJ", 1);
        IssueId key2 = new IssueId("PROJ", 1);
        ProjectTask task = new ProjectTask("Write tests");
        IssueRegistry registry = new IssueRegistry();

        registry.addOrReplace(key1, task);

        assertEquals(task, registry.get(key2));
    }

    @Test
    void repeatedAddWithSameKeyReplacesValueAndDoesNotIncreaseSize() {
        IssueId key = new IssueId("PROJ", 1);
        IssueRegistry registry = new IssueRegistry();

        registry.addOrReplace(key, new ProjectTask("First"));
        registry.addOrReplace(key, new ProjectTask("Second"));

        assertEquals(new ProjectTask("Second"), registry.get(key));
        assertEquals(1, registry.size());
    }

    @Test
    void twoUnequalKeysWithSameHashCodePreserveDifferentValues() {
        IssueId key1 = new IssueId("Aa", 1);
        IssueId key2 = new IssueId("BB", 1);
        IssueRegistry registry = new IssueRegistry();

        assertEquals(key1.hashCode(), key2.hashCode());
        assertNotEquals(key1, key2);

        registry.addOrReplace(key1, new ProjectTask("First"));
        registry.addOrReplace(key2, new ProjectTask("Second"));

        assertEquals(new ProjectTask("First"), registry.get(key1));
        assertEquals(new ProjectTask("Second"), registry.get(key2));
        assertEquals(2, registry.size());
    }

    @Test
    void comparisonWithNullAndOtherTypeReturnsFalse() {
        IssueId key = new IssueId("PROJ", 1);

        assertTrue(key.equals(new IssueId("PROJ", 1)));
        assertFalse(key.equals(null));
        assertFalse(key.equals("PROJ:1"));
    }

    @Test
    void removeReturnsValueAndClearsKey() {
        IssueId key = new IssueId("PROJ", 1);
        ProjectTask task = new ProjectTask("Remove me");
        IssueRegistry registry = new IssueRegistry();
        registry.addOrReplace(key, task);

        assertTrue(registry.containsKey(key));
        assertEquals(task, registry.remove(key));
        assertFalse(registry.containsKey(key));
        assertNull(registry.get(key));
        assertEquals(0, registry.size());
    }

    @Test
    void missingKeyReturnsNull() {
        IssueRegistry registry = new IssueRegistry();

        assertNull(registry.get(new IssueId("PROJ", 1)));
        assertNull(registry.remove(new IssueId("PROJ", 1)));
    }
}
