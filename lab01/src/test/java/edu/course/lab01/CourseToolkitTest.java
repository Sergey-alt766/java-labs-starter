package edu.course.lab01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseToolkitTest {

    @Test
    void returnsTrueForEvenNumber() {
        boolean result = CourseToolkit.isEven(8);

        assertTrue(result);
    }

    @Test
    void returnsFalseForOddNumber() {
        boolean result = CourseToolkit.isEven(7);

        assertFalse(result);
    }

    @Test
    void returnsTrueForNegativeEvenNumber() {
        boolean result = CourseToolkit.isEven(-8);

        assertTrue(result);
    }

    @Test
    void returnsFalseForNumberLessThanTwo() {
        boolean result = CourseToolkit.isPrime(1);

        assertFalse(result);
    }

    @Test
    void returnsTrueForTwo() {
        boolean result = CourseToolkit.isPrime(2);

        assertTrue(result);
    }

    @Test
    void returnsFalseForEvenNumberGreaterThanTwo() {
        boolean result = CourseToolkit.isPrime(4);

        assertFalse(result);
    }

    @Test
    void returnsTrueForPrimeNumber() {
        boolean result = CourseToolkit.isPrime(7);

        assertTrue(result);
    }

    @Test
    void returnsFalseForCompositeNumber() {
        boolean result = CourseToolkit.isPrime(9);

        assertFalse(result);
    }

    @Test
    void returnsFalseForSquareOfPrime() {
        boolean result = CourseToolkit.isPrime(49);

        assertFalse(result);
    }

    @Test
    void returnsTrueForPalindrome() {
        boolean result = CourseToolkit.isPalindrome("radar");

        assertTrue(result);
    }

    @Test
    void returnsFalseForNonPalindrome() {
        boolean result = CourseToolkit.isPalindrome("hello");

        assertFalse(result);
    }

    @Test
    void throwsIllegalArgumentExceptionForNull() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.isPalindrome(null));
    }

    @Test
    void returnsCorrectAverage() {
        int[] values = {1, 2, 3, 4, 5};
        double result = CourseToolkit.average(values);

        assertEquals(3.0, result, 0.001);
    }

    @Test
    void returnsAverageForNegativeNumbers() {
        int[] values = {-1, -2, -3};
        double result = CourseToolkit.average(values);

        assertEquals(-2.0, result, 0.001);
    }

    @Test
    void throwsIllegalArgumentExceptionForNullArray() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.average(null));
    }

    @Test
    void throwsIllegalArgumentExceptionForEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.average(new int[] {}));
    }

    @Test
    void doesNotModifyInputArray() {
        int[] original = {1, 2, 3};
        int[] copy = original.clone();
        CourseToolkit.average(original);
        assertArrayEquals(copy, original);
    }

    @Test
    void returnsMinValue() {
        int[] values = {5, 3, 8, 1, 9};
        int min = CourseToolkit.min(values);
        assertEquals(1, min);
    }

    @Test
    void returnsMaxValue() {
        int[] values = {5, 3, 8, 1, 9};
        int max = CourseToolkit.max(values);
        assertEquals(9, max);
    }

    @Test
    void returnsMinForNegativeNumbers() {
        int[] values = {-5, -3, -1, -10};
        int min = CourseToolkit.min(values);
        assertEquals(-10, min);
    }

    @Test
    void returnsMaxForNegativeNumbers() {
        int[] values = {-5, -3, -1, -10};
        int max = CourseToolkit.max(values);
        assertEquals(-1, max);
    }

    @Test
    void throwsIllegalArgumentExceptionForNullArrayInMin() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.min(null));
    }

    @Test
    void throwsIllegalArgumentExceptionForEmptyArrayInMin() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.min(new int[] {}));
    }

    @Test
    void throwsIllegalArgumentExceptionForNullArrayInMax() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.max(null));
    }

    @Test
    void throwsIllegalArgumentExceptionForEmptyArrayInMax() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.max(new int[] {}));
    }

    @Test
    void returnsTrueForPerfectNumber() {
        assertTrue(CourseToolkit.isPerfect(6), "6 = 1 + 2 + 3");
        assertTrue(CourseToolkit.isPerfect(28), "28 = 1 + 2 + 4 + 7 + 14");
    }

    @Test
    void returnsFalseForNonPerfectNumber() {
        assertFalse(CourseToolkit.isPerfect(12));
        assertFalse(CourseToolkit.isPerfect(7));
    }

    @Test
    void throwsForPerfectNumberLessThanTwo() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.isPerfect(1));
    }

    @Test
    void throwsForPerfectNumberZero() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.isPerfect(0));
    }
}