package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskFileLoaderTest {

    private static final String HEADER = "id;title;category;estimatedHours;status";

    private final TaskFileLoader loader = new TaskFileLoader();

    @TempDir
    Path tempDir;

    @Test
    void loadsCorrectFile() throws Exception {
        LoadResult result = loader.load(resource("correct.txt"));

        assertTrue(result.getErrors().isEmpty(), () -> "Unexpected errors: " + result.getErrors());
        assertEquals(2, result.getValidObjects().size());

        ProjectTask first = result.getValidObjects().get(0);
        assertEquals("T1", first.getId());
        assertEquals("Prepare release", first.getTitle());
        assertEquals("backend", first.getCategory());
        assertEquals(8, first.getEstimatedHours());
        assertEquals(TaskStatus.READY, first.getStatus());

        ProjectTask second = result.getValidObjects().get(1);
        assertEquals("T2", second.getId());
        assertEquals(TaskStatus.IN_PROGRESS, second.getStatus());
    }

    @Test
    void readsCyrillicText() throws Exception {
        Path file = writeFile("cyrillic.txt",
                HEADER,
                "T-201;Подготовить релиз;бэкенд;8;READY");

        LoadResult result = loader.load(file);

        assertTrue(result.getErrors().isEmpty(), () -> "Unexpected errors: " + result.getErrors());
        assertEquals(1, result.getValidObjects().size());
        assertEquals("Подготовить релиз", result.getValidObjects().get(0).getTitle());
        assertEquals("бэкенд", result.getValidObjects().get(0).getCategory());
    }

    @Test
    void reportsEmptyRequiredField() throws Exception {
        Path file = writeFile("empty-field.txt",
                HEADER,
                "T-1;;backend;8;READY",
                "T-2;Title;backend;;READY");

        LoadResult result = loader.load(file);

        assertTrue(result.getValidObjects().isEmpty());
        assertEquals(2, result.getErrors().size());

        assertEquals("title", result.getErrors().get(0).getField());
        assertEquals(2, result.getErrors().get(0).getLineNumber());

        assertEquals("estimatedHours", result.getErrors().get(1).getField());
        assertEquals(3, result.getErrors().get(1).getLineNumber());
    }

    @Test
    void reportsInvalidNumber() throws Exception {
        Path file = writeFile("bad-number.txt",
                HEADER,
                "T-1;Prepare release;backend;eight;READY");

        LoadResult result = loader.load(file);

        assertTrue(result.getValidObjects().isEmpty());
        assertEquals(1, result.getErrors().size());
        ValidationError error = result.getErrors().get(0);
        assertEquals(2, error.getLineNumber());
        assertEquals("estimatedHours", error.getField());
        assertTrue(error.getMessage().contains("eight"));
    }

    @Test
    void reportsUnknownStatus() throws Exception {
        Path file = writeFile("bad-status.txt",
                HEADER,
                "T-1;Prepare release;backend;8;BLOCKED");

        LoadResult result = loader.load(file);

        assertTrue(result.getValidObjects().isEmpty());
        assertEquals(1, result.getErrors().size());
        ValidationError error = result.getErrors().get(0);
        assertEquals(2, error.getLineNumber());
        assertEquals("status", error.getField());
        assertTrue(error.getMessage().contains("BLOCKED"));
    }

    @Test
    void reportsWrongNumberOfFields() throws Exception {
        Path tooFew = writeFile("too-few.txt",
                HEADER,
                "T-1;Only three;fields");
        Path tooMany = writeFile("too-many.txt",
                HEADER,
                "T-1;Title;backend;8;READY;extra");

        LoadResult fewResult = loader.load(tooFew);
        LoadResult manyResult = loader.load(tooMany);

        assertTrue(fewResult.getValidObjects().isEmpty());
        assertEquals(1, fewResult.getErrors().size());
        assertEquals("fields", fewResult.getErrors().get(0).getField());

        assertTrue(manyResult.getValidObjects().isEmpty());
        assertEquals(1, manyResult.getErrors().size());
        assertEquals("fields", manyResult.getErrors().get(0).getField());
    }

    @Test
    void keepsValidRowsAndReportsBrokenOnes() throws Exception {
        Path file = writeFile("mixed.txt",
                HEADER,
                "T-1;Prepare release;backend;8;READY",
                "T-2;Broken hours;backend;abc;READY",
                "T-3;Unknown status;backend;4;BLOCKED",
                "T-4;Too few fields;backend",
                "T-5;Ship it;frontend;2;DONE");

        LoadResult result = loader.load(file);

        assertEquals(2, result.getValidObjects().size());
        List<String> validIds = new ArrayList<>();
        for (ProjectTask task : result.getValidObjects()) {
            validIds.add(task.getId());
        }
        assertEquals(List.of("T-1", "T-5"), validIds);

        assertEquals(3, result.getErrors().size());
        List<Integer> errorLines = new ArrayList<>();
        for (ValidationError error : result.getErrors()) {
            errorLines.add(error.getLineNumber());
        }
        assertEquals(List.of(3, 4, 5), errorLines);
    }

    @Test
    void missingFileThrowsDataLoadingExceptionWithCause() {
        Path missing = tempDir.resolve("does-not-exist.txt");

        DataLoadingException exception =
                assertThrows(DataLoadingException.class, () -> loader.load(missing));

        assertTrue(exception.getMessage().contains("does-not-exist.txt"));
        assertNotNull(exception.getCause());
        assertInstanceOf(IOException.class, exception.getCause());
    }

    @Test
    void invalidHeaderThrowsDataLoadingException() throws Exception {
        Path file = writeFile("bad-header.txt",
                "id;name;category;estimatedHours;status",
                "T-1;Title;backend;8;READY");

        DataLoadingException exception =
                assertThrows(DataLoadingException.class, () -> loader.load(file));

        assertTrue(exception.getMessage().toLowerCase().contains("header"));
    }

    @Test
    void rejectsNonPositiveEstimatedHours() throws Exception {
        Path file = writeFile("non-positive.txt",
                HEADER,
                "T-1;Prepare release;backend;-8;READY");

        LoadResult result = loader.load(file);

        assertTrue(result.getValidObjects().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals("estimatedHours", result.getErrors().get(0).getField());
    }

    @Test
    void supportsQuotedFieldWithSeparator() throws Exception {
        LoadResult result = loader.load(resource("quoted.txt"));

        assertTrue(result.getErrors().isEmpty(), () -> "Unexpected errors: " + result.getErrors());
        assertEquals(1, result.getValidObjects().size());
        assertEquals("Cat;Test", result.getValidObjects().get(0).getCategory());
    }

    @Test
    void supportsQuotedFieldWithSeveralSeparators() throws Exception {
        LoadResult result = loader.load(resource("quoted_with_separator.txt"));

        assertTrue(result.getErrors().isEmpty(), () -> "Unexpected errors: " + result.getErrors());
        assertEquals(1, result.getValidObjects().size());
        assertEquals("Cat;Test;More", result.getValidObjects().get(0).getCategory());
    }

    @Test
    void skipsBlankLines() throws Exception {
        Path file = writeFile("blank-lines.txt",
                HEADER,
                "",
                "T-1;Prepare release;backend;8;READY",
                "   ",
                "T-2;Ship it;frontend;2;DONE");

        LoadResult result = loader.load(file);

        assertTrue(result.getErrors().isEmpty(), () -> "Unexpected errors: " + result.getErrors());
        assertEquals(2, result.getValidObjects().size());
        assertFalse(result.getValidObjects().isEmpty());
    }

    private Path writeFile(String name, String... lines) throws Exception {
        Path file = tempDir.resolve(name);
        Files.write(file, List.of(lines), StandardCharsets.UTF_8);
        return file;
    }

    private static Path resource(String name) throws Exception {
        URL url = TaskFileLoaderTest.class.getResource("/lab05/" + name);
        assertNotNull(url, "Test resource not found: " + name);
        return Path.of(url.toURI());
    }
}
