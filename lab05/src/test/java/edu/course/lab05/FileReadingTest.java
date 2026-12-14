package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FileReadingTest {

    @TempDir
    Path tempDir;

    @Test
    void readsUtf8FileLineByLine() throws Exception {
        Path file = tempDir.resolve("numbers.txt");
        Files.write(file, List.of("10", "bad", "20"), StandardCharsets.UTF_8);

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertEquals(List.of("10", "bad", "20"), lines);
    }

    @Test
    void convertsLinesToIntegers() throws Exception {
        Path file = tempDir.resolve("numbers.txt");
        Files.write(file, List.of("10", "20"), StandardCharsets.UTF_8);

        List<Integer> numbers = new ArrayList<>();
        for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
            numbers.add(Integer.parseInt(line));
        }

        assertEquals(List.of(10, 20), numbers);
    }

    @Test
    void badLineThrowsNumberFormatException() throws Exception {
        Path file = tempDir.resolve("numbers.txt");
        Files.write(file, List.of("10", "bad", "20"), StandardCharsets.UTF_8);

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertThrows(NumberFormatException.class, () -> {
            for (String line : lines) {
                Integer.parseInt(line);
            }
        });
    }

    @Test
    void readsUnicodeTextInUtf8() throws Exception {
        Path file = tempDir.resolve("unicode.txt");
        Files.write(file, List.of("Подготовить релиз", "бэкенд"), StandardCharsets.UTF_8);

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertEquals(List.of("Подготовить релиз", "бэкенд"), lines);
    }
}
