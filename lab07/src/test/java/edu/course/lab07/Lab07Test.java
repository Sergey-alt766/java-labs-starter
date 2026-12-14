package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class Lab07Test {

    @Test
    void preparatoryTest() {
        List<String> original = Arrays.asList("java", "", "git", "maven", "api");

        List<String> copy = List.copyOf(original);

        List<String> result = original.stream()
                .filter(s -> !s.isEmpty())
                .map(String::toUpperCase)
                .sorted(Comparator.comparingInt(String::length).thenComparing(String::compareTo))
                .collect(Collectors.toList());

        assertEquals(Arrays.asList("API", "GIT", "JAVA", "MAVEN"), result,
                "Результат Stream-операций должен совпадать с ожидаемым");

        assertEquals(copy, original, "Исходный список не должен изменяться");
    }

    @Test
    void filterByStatus() {
        List<Record> records = Arrays.asList(
                new Record("1", "backend", "READY", 10),
                new Record("2", "frontend", "IN_PROGRESS", 20),
                new Record("3", "ui", "READY", 30)
        );

        List<Record> ready = DataAnalytics.filterByStatus(records, "READY");
        assertEquals(2, ready.size());
        assertTrue(ready.stream().allMatch(r -> "READY".equals(r.status())));
    }

    @Test
    void sortedNormalizedCategories() {
        List<Record> records = Arrays.asList(
                new Record("1", "Web", "READY", 10),
                new Record("2", " mobile ", "IN_PROGRESS", 20),
                new Record("3", "WEB", "DONE", 30)
        );

        List<String> sorted = DataAnalytics.sortedNormalizedCategories(records);
        assertEquals(2, sorted.size());
        assertTrue(sorted.contains("MOBILE"));
        assertTrue(sorted.contains("WEB"));
    }

    @Test
    void countByCategory() {
        List<Record> records = Arrays.asList(
                new Record("1", "backend", "READY", 10),
                new Record("2", "frontend", "IN_PROGRESS", 20),
                new Record("3", "backend", "DONE", 30)
        );

        java.util.Map<String, Long> counts = DataAnalytics.countByCategory(records);
        assertEquals(2, counts.size());
        assertEquals(Long.valueOf(2L), counts.get("backend"));
        assertEquals(Long.valueOf(1L), counts.get("frontend"));
    }

    @Test
    void maxByValue() {
        List<Record> records = Arrays.asList(
                new Record("1", "a", "READY", 10),
                new Record("2", "b", "IN_PROGRESS", 20),
                new Record("3", "c", "DONE", 30)
        );

        Optional<Record> max = DataAnalytics.maxByValue(records);
        assertTrue(max.isPresent());
        assertEquals(Integer.valueOf(30), max.get().value());

        Optional<Record> emptyMax = DataAnalytics.maxByValue(List.of());
        assertTrue(emptyMax.isEmpty());
    }

    @Test
    void sortedByTwoKeys() {
        List<Record> records = Arrays.asList(
                new Record("1", "alpha", "READY", 5),
                new Record("2", "alpha", "IN_PROGRESS", 10),
                new Record("3", "beta", "READY", 3)
        );

        List<Record> sorted = DataAnalytics.sortedByTwoKeys(records);
        assertEquals(3, sorted.size(), "Должно быть 3 элемента в отсортированном списке");
        assertEquals("alpha", sorted.get(0).category());
        assertEquals("alpha", sorted.get(1).category());
        assertEquals(Integer.valueOf(10), sorted.get(0).value());
        assertEquals(Integer.valueOf(5), sorted.get(1).value());
        assertEquals("beta", sorted.get(2).category());
        assertEquals(Integer.valueOf(3), sorted.get(2).value());
    }

    @Test
    void emptyList() {
        List<Record> empty = List.of();
        assertTrue(DataAnalytics.filterByStatus(empty, "READY").isEmpty());
        assertTrue(DataAnalytics.sortedNormalizedCategories(empty).isEmpty());
        assertTrue(DataAnalytics.countByCategory(empty).isEmpty());
        assertTrue(DataAnalytics.maxByValue(empty).isEmpty());
        assertTrue(DataAnalytics.sortedByTwoKeys(empty).isEmpty());
    }

    @Test
    void oneElement() {
        List<Record> single = List.of(new Record("1", "test", "READY", 42));
        assertEquals(1, DataAnalytics.filterByStatus(single, "READY").size());
        assertTrue(DataAnalytics.maxByValue(single).isPresent());
        assertEquals(Integer.valueOf(42), DataAnalytics.maxByValue(single).get().value());
    }

    @Test
    void multipleStatusesAndGroups() {
        List<Record> records = Arrays.asList(
                new Record("1", "a", "READY", 5),
                new Record("2", "b", "IN_PROGRESS", 10),
                new Record("3", "a", "DONE", 15),
                new Record("4", "b", "READY", 8)
        );

        var counts = DataAnalytics.countByCategory(records);
        assertEquals(2, counts.size());
        assertEquals(Long.valueOf(2L), counts.get("a"));
        assertEquals(Long.valueOf(2L), counts.get("b"));

        var ready = DataAnalytics.filterByStatus(records, "READY");
        assertEquals(2, ready.size());

        var sorted = DataAnalytics.sortedByTwoKeys(records);
        assertEquals(4, sorted.size());
    }

    @Test
    void equalPrimarySortKeys() {
        List<Record> records = Arrays.asList(
                new Record("1", "same", "READY", 5),
                new Record("2", "same", "IN_PROGRESS", 10),
                new Record("3", "same", "DONE", 3)
        );

        var sorted = DataAnalytics.sortedByTwoKeys(records);
        assertEquals(Integer.valueOf(10), sorted.get(0).value());
        assertEquals(Integer.valueOf(5), sorted.get(1).value());
        assertEquals(Integer.valueOf(3), sorted.get(2).value());
    }

    @Test
    void absenceOfMaximumElement() {
        assertTrue(DataAnalytics.maxByValue(List.of()).isEmpty());
    }

    @Test
    void noModificationOfInputList() {
        List<Record> original = Arrays.asList(
                new Record("1", "a", "READY", 1),
                new Record("2", "b", "IN_PROGRESS", 2)
        );
        List<Record> copyBefore = List.copyOf(original);

        DataAnalytics.filterByStatus(original, "READY");
        DataAnalytics.sortedNormalizedCategories(original);
        DataAnalytics.countByCategory(original);
        DataAnalytics.maxByValue(original);
        DataAnalytics.sortedByTwoKeys(original);

        assertEquals(copyBefore, original, "Входной список не должен модифицироваться");
    }
}
