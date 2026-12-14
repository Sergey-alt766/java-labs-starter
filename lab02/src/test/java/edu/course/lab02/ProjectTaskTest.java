package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProjectTaskTest {

    @Test
    void createsTaskWithValidParameters() {
        ProjectTask task = new ProjectTask("T1", "Prepare release", TaskStatus.OPEN, 10);
        assertEquals("T1", task.getId());
        assertEquals("Prepare release", task.getTitle());
        assertEquals(TaskStatus.OPEN, task.getStatus());
        assertEquals(10, task.getEstimatedHours());
        assertFalse(task.isCompleted());
    }

    @Test
    void throwsOnNullId() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask(null, "Title", TaskStatus.OPEN, 5));
    }

    @Test
    void throwsOnEmptyId() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("", "Title", TaskStatus.OPEN, 5));
    }

    @Test
    void throwsOnNullTitle() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("T1", null, TaskStatus.OPEN, 5));
    }

    @Test
    void throwsOnEmptyTitle() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("T1", "", TaskStatus.OPEN, 5));
    }

    @Test
    void throwsOnNegativeEstimatedHours() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("T1", "Title", TaskStatus.OPEN, -1));
    }

    @Test
    void changeStatusToOpen() {
        ProjectTask task = new ProjectTask("T1", "Task", TaskStatus.CLOSED, 5);
        task.changeStatus(TaskStatus.OPEN);
        assertTrue(task.isCompleted() == false);
    }

    @Test
    void changeStatusToClosed() {
        ProjectTask task = new ProjectTask("T1", "Task", TaskStatus.OPEN, 3);
        task.changeStatus(TaskStatus.CLOSED);
        assertTrue(task.isCompleted());
    }

    @Test
    void increaseEstimatedHours() {
        ProjectTask task = new ProjectTask("T1", "Task", TaskStatus.OPEN, 10);
        task.increaseEstimatedHours(5);
        assertEquals(15, task.getEstimatedHours());
    }

    @Test
    void throwsOnNegativeIncreaseHours() {
        ProjectTask task = new ProjectTask("T1", "Task", TaskStatus.OPEN, 10);
        assertThrows(IllegalArgumentException.class, () -> task.increaseEstimatedHours(-1));
    }

    @Test
    void throwsOnZeroIncreaseHours() {
        ProjectTask task = new ProjectTask("T1", "Task", TaskStatus.OPEN, 10);
        assertThrows(IllegalArgumentException.class, () -> task.increaseEstimatedHours(0));
    }

    @Test
    void equalityByIdTitleStatusHours() {
        ProjectTask task1 = new ProjectTask("T1", "Task", TaskStatus.OPEN, 10);
        ProjectTask task2 = new ProjectTask("T1", "Task", TaskStatus.OPEN, 10);
        assertEquals(task1, task2);
        assertEquals(task1.hashCode(), task2.hashCode());
    }

    @Test
    void inequalityDifferentId() {
        ProjectTask task1 = new ProjectTask("T1", "Task", TaskStatus.OPEN, 10);
        ProjectTask task2 = new ProjectTask("T2", "Task", TaskStatus.OPEN, 10);
        assertNotEquals(task1, task2);
    }
}