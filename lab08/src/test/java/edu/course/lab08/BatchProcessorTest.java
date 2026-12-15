package edu.course.lab08;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {

    private final BatchProcessor<Integer, Integer> processor =
            new BatchProcessor<>();

    @Test
    void shouldReturnEmptyListForEmptyInput() {
        List<TaskResult<Integer>> results =
                processor.processSequentially(List.of(), x -> x * 2);

        assertTrue(results.isEmpty());
    }

    @Test
    void shouldProcessAllElementsSequentially() {
        List<Integer> inputs = List.of(1, 2, 3);

        List<TaskResult<Integer>> results =
                processor.processSequentially(inputs, x -> x * 10);

        assertEquals(3, results.size());
        assertEquals(10, results.get(0).value());
        assertEquals(20, results.get(1).value());
        assertEquals(30, results.get(2).value());
    }

    @Test
    void shouldPreserveInputOrderConcurrently() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        CountDownLatch latch = new CountDownLatch(1);

        try {
            List<Integer> inputs = List.of(1, 2, 3);

            List<TaskResult<Integer>> results =
                    processor.processConcurrently(inputs, x -> {
                        if (x == 1) {
                            if (!latch.await(2, TimeUnit.SECONDS)) {
                                throw new IllegalStateException(
                                        "Timeout waiting for third task");
                            }
                        }

                        if (x == 3) {
                            latch.countDown();
                        }

                        return x * 10;
                    }, executor);

            assertEquals(10, results.get(0).value());
            assertEquals(20, results.get(1).value());
            assertEquals(30, results.get(2).value());

            assertEquals(0, results.get(0).index());
            assertEquals(1, results.get(1).index());
            assertEquals(2, results.get(2).index());

        } finally {
            executor.shutdown();
        }
    }

    @Test
    void shouldKeepSuccessfulResultsWhenOneTaskFails() {
        List<Integer> inputs = List.of(1, 2, 3);

        List<TaskResult<Integer>> results =
                processor.processSequentially(inputs, x -> {
                    if (x == 2) {
                        throw new IllegalArgumentException("Invalid value");
                    }
                    return x * 10;
                });

        assertEquals(3, results.size());

        assertTrue(results.get(0).isSuccess());
        assertFalse(results.get(1).isSuccess());
        assertTrue(results.get(2).isSuccess());

        assertEquals(10, results.get(0).value());
        assertNotNull(results.get(1).error());
        assertEquals(30, results.get(2).value());
    }

    @Test
    void shouldKeepSuccessfulResultsWhenConcurrentTaskFails()
            throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        try {
            List<Integer> inputs = List.of(1, 2, 3);

            List<TaskResult<Integer>> results =
                    processor.processConcurrently(inputs, x -> {
                        if (x == 2) {
                            throw new IllegalArgumentException("Invalid value");
                        }
                        return x * 10;
                    }, executor);

            assertEquals(3, results.size());
            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());
            assertTrue(results.get(2).isSuccess());

        } finally {
            executor.shutdown();
        }
    }

    @Test
    void shouldNotModifyInputList() {
        List<Integer> inputs = new ArrayList<>(List.of(1, 2, 3));
        List<Integer> original = new ArrayList<>(inputs);

        processor.processSequentially(inputs, x -> x * 2);

        assertEquals(original, inputs);
    }

    @Test
    void shouldNotShutdownExecutorItDoesNotOwn()
            throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            processor.processConcurrently(
                    List.of(1, 2, 3), x -> x * 2, executor);

            assertFalse(executor.isShutdown());

        } finally {
            executor.shutdown();
        }

        assertTrue(executor.isShutdown());
    }

    @Test
    void shouldReturnEmptyListForEmptyInputConcurrently()
            throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(1);

        try {
            List<TaskResult<Integer>> results =
                    processor.processConcurrently(List.of(), x -> x * 2, executor);

            assertTrue(results.isEmpty());

        } finally {
            executor.shutdown();
        }
    }

    @Test
    void shouldNotModifyInputListConcurrently() throws InterruptedException {
        List<Integer> inputs = new ArrayList<>(List.of(1, 2, 3));
        List<Integer> original = new ArrayList<>(inputs);

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            processor.processConcurrently(inputs, x -> x * 2, executor);
        } finally {
            executor.shutdown();
        }

        assertEquals(original, inputs);
    }

    @Test
    void shouldStopSequentiallyWhenInterrupted() {
        List<Integer> processed = new ArrayList<>();

        try {
            List<TaskResult<Integer>> results = processor.processSequentially(
                    List.of(1, 2, 3),
                    x -> {
                        if (x == 2) {
                            throw new InterruptedException("stop");
                        }
                        processed.add(x);
                        return x * 10;
                    });

            assertEquals(List.of(1), processed);
            assertEquals(2, results.size());
            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());
            assertInstanceOf(InterruptedException.class, results.get(1).error());
            assertTrue(Thread.currentThread().isInterrupted());

        } finally {
            Thread.interrupted();
        }
    }

    @Test
    void shouldCountRecordsInSeveralFiles(@TempDir Path tempDir)
            throws Exception {

        Path first = tempDir.resolve("first.txt");
        Path second = tempDir.resolve("second.txt");
        Path missing = tempDir.resolve("missing.txt");

        Files.write(first, List.of("alpha", "beta", ""), StandardCharsets.UTF_8);
        Files.write(second, List.of("gamma"), StandardCharsets.UTF_8);

        TaskFunction<Path, Integer> counter = path -> {
            int count = 0;
            for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                if (!line.isBlank()) {
                    count++;
                }
            }
            return count;
        };

        BatchProcessor<Path, Integer> fileProcessor = new BatchProcessor<>();
        List<TaskResult<Integer>> results = fileProcessor.processSequentially(
                List.of(first, missing, second), counter);

        assertEquals(3, results.size());
        assertEquals(2, results.get(0).value());
        assertFalse(results.get(1).isSuccess());
        assertInstanceOf(IOException.class, results.get(1).error());
        assertEquals(1, results.get(2).value());

        assertEquals(0, results.get(0).index());
        assertEquals(1, results.get(1).index());
        assertEquals(2, results.get(2).index());
    }
}
