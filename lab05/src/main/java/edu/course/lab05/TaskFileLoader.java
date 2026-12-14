package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileLoader {

    private static final int EXPECTED_FIELDS = 5;
    private static final List<String> EXPECTED_HEADER =
            List.of("id", "title", "category", "estimatedHours", "status");

    public LoadResult load(Path path) {
        List<String> lines;
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataLoadingException("Cannot read " + path, e);
        }

        int headerIndex = firstNonBlankLine(lines);
        if (headerIndex == lines.size()) {
            throw new DataLoadingException("File is empty: " + path, null);
        }

        String headerLine = stripBom(lines.get(headerIndex));
        List<String> header = parseLine(headerLine);
        validateHeader(path, headerLine, header);

        LoadResult result = new LoadResult();
        for (int i = headerIndex + 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line == null || line.trim().isEmpty()) {
                continue;
            }
            parseRow(line, i + 1, result);
        }
        return result;
    }

    private static int firstNonBlankLine(List<String> lines) {
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i) != null && !lines.get(i).trim().isEmpty()) {
                return i;
            }
        }
        return lines.size();
    }

    private static String stripBom(String line) {
        if (!line.isEmpty() && line.charAt(0) == '\uFEFF') {
            return line.substring(1);
        }
        return line;
    }

    private static void validateHeader(Path path, String headerLine, List<String> header) {
        boolean valid = header.size() == EXPECTED_FIELDS;
        if (valid) {
            for (int i = 0; i < EXPECTED_FIELDS; i++) {
                if (!EXPECTED_HEADER.get(i).equalsIgnoreCase(header.get(i).trim())) {
                    valid = false;
                    break;
                }
            }
        }
        if (!valid) {
            throw new DataLoadingException("Invalid header in " + path
                    + ": expected '" + String.join(";", EXPECTED_HEADER)
                    + "' but got '" + headerLine + "'", null);
        }
    }

    private static void parseRow(String line, int lineNumber, LoadResult result) {
        List<String> fields = parseLine(line);
        if (fields.size() != EXPECTED_FIELDS) {
            result.addError(new ValidationError(lineNumber, "fields",
                    "Expected " + EXPECTED_FIELDS + " fields, got " + fields.size()));
            return;
        }

        String[] names = {"id", "title", "category", "estimatedHours", "status"};
        String[] values = new String[EXPECTED_FIELDS];
        for (int i = 0; i < EXPECTED_FIELDS; i++) {
            values[i] = fields.get(i).trim();
        }

        for (int i = 0; i < EXPECTED_FIELDS; i++) {
            if (values[i].isEmpty()) {
                result.addError(new ValidationError(lineNumber, names[i],
                        "Field must not be empty"));
                return;
            }
        }

        int estimatedHours;
        try {
            estimatedHours = Integer.parseInt(values[3]);
        } catch (NumberFormatException e) {
            result.addError(new ValidationError(lineNumber, "estimatedHours",
                    "Invalid number: " + values[3]));
            return;
        }
        if (estimatedHours <= 0) {
            result.addError(new ValidationError(lineNumber, "estimatedHours",
                    "Estimated hours must be positive: " + estimatedHours));
            return;
        }

        TaskStatus status;
        try {
            status = TaskStatus.valueOf(values[4]);
        } catch (IllegalArgumentException e) {
            result.addError(new ValidationError(lineNumber, "status",
                    "Unknown status: " + values[4]));
            return;
        }

        result.addValid(new ProjectTask(values[0], values[1], values[2], estimatedHours, status));
    }

    private static List<String> parseLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        boolean quoted = false;
        boolean afterQuote = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        current.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                        afterQuote = true;
                    }
                } else {
                    current.append(c);
                }
            } else if (afterQuote) {
                if (c == ';') {
                    fields.add(current.toString());
                    current.setLength(0);
                    quoted = false;
                    afterQuote = false;
                } else if (c != ' ') {
                    current.append(c);
                    afterQuote = false;
                }
            } else if (c == '"' && current.toString().isBlank()) {
                current.setLength(0);
                inQuotes = true;
                quoted = true;
            } else if (c == ';') {
                fields.add(quoted ? current.toString() : current.toString().trim());
                current.setLength(0);
                quoted = false;
            } else {
                current.append(c);
            }
        }

        fields.add(quoted ? current.toString() : current.toString().trim());
        return fields;
    }
}
