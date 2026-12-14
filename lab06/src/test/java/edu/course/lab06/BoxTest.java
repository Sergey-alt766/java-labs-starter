package edu.course.lab06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoxTest {

    @Test
    void boxWithString() {
        Box<String> box = new Box<>("Hello");
        assertEquals("Hello", box.get());
        box.set("World");
        assertEquals("World", box.get());
    }

    @Test
    void boxWithInteger() {
        Box<Integer> box = new Box<>(42);
        assertEquals(Integer.valueOf(42), box.get());
        box.set(100);
        assertEquals(Integer.valueOf(100), box.get());
    }
}
