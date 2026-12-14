package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {

        public static List<Record> filterByStatus(List<Record> records, String status) {
        return records.stream()
                .filter(r -> status.equals(r.status()))
                .collect(Collectors.toList());
    }

        public static List<String> sortedNormalizedCategories(List<Record> records) {
        return records.stream()
                .map(r -> r.category().toUpperCase().replace(" ", ""))
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

        public static java.util.Map<String, Long> countByCategory(List<Record> records) {
        return records.stream()
                .collect(Collectors.groupingBy(Record::category, Collectors.counting()));
    }

        public static Optional<Record> maxByValue(List<Record> records) {
        if (records.isEmpty()) {
            return Optional.empty();
        }
        return records.stream()
                .max(Comparator.comparingInt(record -> record.value()));
    }

        public static List<Record> sortedByTwoKeys(List<Record> records) {
        return records.stream()
                .sorted(Comparator.comparing(Record::category)
                        .thenComparing((Record r1, Record r2) -> Integer.compare(r2.value(), r1.value())))
                .collect(Collectors.toList());
    }
}