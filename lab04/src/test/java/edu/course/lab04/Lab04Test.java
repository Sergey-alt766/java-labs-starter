package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Lab04Test {

    @Test
    void testBookEquals() {
        Book book1 = new Book("123", "Title");
        Book book2 = new Book("123", "Different Title");
        Book book3 = new Book("456", "Title");

        assertTrue(book1.equals(book2)); // equal by isbn
        assertTrue(book1.hashCode() == book2.hashCode()); // same hashCode
        // Different isbn - not equal
        assertTrue(!book1.equals(book3));
    }

    @Test
    void testBookNullEquals() {
        Book book = new Book("123", "Title");
        // self-equality
        assertTrue(book.equals(book));
        assertNotNull(book.hashCode());
    }

    @Test
    void testIssueIdEquals() {
        IssueId id1 = new IssueId("1");
        IssueId id2 = new IssueId("1");
        IssueId id3 = new IssueId("2");

        assertEquals(id1, id2);
        assertTrue(id1.hashCode() == id2.hashCode());
        // Different id - not equal
        assertTrue(!id1.equals(id3));
    }

    @Test
    void testSampleIdEquals() {
        SampleId id1 = new SampleId("1");
        SampleId id2 = new SampleId("1");
        SampleId id3 = new SampleId("2");

        assertEquals(id1, id2);
        assertTrue(id1.hashCode() == id2.hashCode());
        // Different id - not equal
        assertTrue(!id1.equals(id3));
    }

    @Test
    void testChainedHashTablePutAndGet() {
        ChainedHashTable<String, String> table = new ChainedHashTable<>();
        table.put("key1", "value1");
        table.put("key2", "value2");

        assertEquals("value1", table.get("key1"));
        assertEquals("value2", table.get("key2"));
        assertEquals(2, table.size());
    }

    @Test
    void testChainedHashTableRemove() {
        ChainedHashTable<String, String> table = new ChainedHashTable<>();
        table.put("key1", "value1");

        table.remove("key1");
        assertNull(table.get("key1"));
        assertEquals(0, table.size());
    }

    @Test
    void testIssueRegistry() {
        IssueRegistry registry = new IssueRegistry();
        ProjectTask task = new ProjectTask("1", "Task", "NEW", 5);
        IssueId id = new IssueId("issue1");

        registry.add(id, task);
        assertTrue(registry.contains(id));
        assertEquals(task, registry.get(id));
    }

    @Test
    void testSampleRegistry() {
        SampleRegistry registry = new SampleRegistry();
        DataSample sample = new DataSample("s1", "Label", "READY", new double[]{1.0, 2.0});
        SampleId id = new SampleId("sample1");

        registry.add(id, sample);
        assertTrue(registry.contains(id));
        assertEquals(sample, registry.get(id));
    }

    @Test
    void testBookHashCodeContract() {
        Book book1 = new Book("123", "Title");
        Book book2 = new Book("123", "Title");

        // HashCode contract: if two objects are equal, their hashCodes must be equal
        assertTrue(book1.equals(book2));
        assertTrue(book1.hashCode() == book2.hashCode());
    }

    @Test
    void testBookSymmetricEquals() {
        Book book1 = new Book("123", "Title");
        Book book2 = new Book("123", "Title");

        // Symmetric: if a.equals(b) then b.equals(a)
        assertTrue(book1.equals(book2));
        assertTrue(book2.equals(book1));
    }

    @Test
    void testBookTransitiveEquals() {
        Book book1 = new Book("123", "Title");
        Book book2 = new Book("123", "Title");
        Book book3 = new Book("123", "Title");

        // Transitive: if a.equals(b) and b.equals(c) then a.equals(c)
        assertTrue(book1.equals(book2));
        assertTrue(book2.equals(book3));
        assertTrue(book1.equals(book3));
    }

    @Test
    void testBookNullNotEqual() {
        Book book = new Book("123", "Title");
        assertTrue(!book.equals(null));
    }

    @Test
    void testIssueIdHashMap() {
        java.util.HashMap<IssueId, String> map = new java.util.HashMap<>();
        IssueId id1 = new IssueId("1");
        IssueId id2 = new IssueId("1");

        map.put(id1, "value1");
        assertEquals("value1", map.get(id2));
    }

    @Test
    void testSampleIdHashMap() {
        java.util.HashMap<SampleId, String> map = new java.util.HashMap<>();
        SampleId id1 = new SampleId("1");
        SampleId id2 = new SampleId("1");

        map.put(id1, "value1");
        assertEquals("value1", map.get(id2));
    }
}