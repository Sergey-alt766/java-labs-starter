package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    @Test
    void testPushPopPeekWithStrings() {
        Stack<String> stack = new Stack<>();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());

        stack.push("first");
        assertFalse(stack.isEmpty());
        assertEquals(1, stack.size());
        assertEquals("first", stack.peek());

        stack.push("second");
        assertEquals(2, stack.size());
        assertEquals("second", stack.peek());
        assertEquals("second", stack.pop());
        assertEquals(1, stack.size());
        assertEquals("first", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void testPushPopPeekWithIntegers() {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        assertEquals(20, stack.pop().intValue());
        assertEquals(10, stack.pop().intValue());
        assertTrue(stack.isEmpty());
    }

    @Test
    void testPopAndPeekOnEmptyThrowException() {
        Stack<String> stack = new Stack<>();
        assertThrows(NoSuchElementException.class, stack::pop);
        assertThrows(NoSuchElementException.class, stack::peek);
    }

    @Test
    void testNullRejected() {
        Stack<String> stack = new Stack<>();
        assertThrows(IllegalArgumentException.class, () -> stack.push(null));
    }
}
