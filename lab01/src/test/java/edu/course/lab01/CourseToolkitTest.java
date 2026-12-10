package edu.course.lab01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
    void returnsFalseForNegativeOddNumber() {
        boolean result = CourseToolkit.isEven(-7);

        assertFalse(result);
    }

    @Test
    void returnsFalseForNumberLessTwoIsNotPrime() {
        boolean result = CourseToolkit.isPrime(1);

        assertFalse(result);
    }

    @Test
    void returnsFalseForNumberOneIsNotPrime() {
        boolean result = CourseToolkit.isPrime(1);

        assertFalse(result);
    }

    @Test
    void returnsTrueForNumberTwoIsPrime() {
        boolean result = CourseToolkit.isPrime(2);

        assertTrue(result);
    }

    @Test
    void returnsTrueForNumberThreeIsPrime() {
        boolean result = CourseToolkit.isPrime(3);

        assertTrue(result);
    }

    @Test
    void returnsFalseForNumberFourIsNotPrime() {
        boolean result = CourseToolkit.isPrime(4);

        assertFalse(result);
    }

    @Test
    void returnsTrueForNumberSevenIsPrime() {
        boolean result = CourseToolkit.isPrime(7);

        assertTrue(result);
    }

    @Test
    void returnsTrueForEvenPalindrome() {
        boolean result = CourseToolkit.isPalindrome("anna");

        assertTrue(result);
    }

    @Test
    void returnsTrueForOddLengthPalindrome() {
        boolean result = CourseToolkit.isPalindrome("level");

        assertTrue(result);
    }

    @Test
    void returnsFalseForNonPalindrome() {
        boolean result = CourseToolkit.isPalindrome("test");

        assertFalse(result);
    }

    @Test
    void returnsTrueForSingleCharacterPalindrome() {
        boolean result = CourseToolkit.isPalindrome("a");

        assertTrue(result);
    }

    @Test
    void returnsFalseForEmptyStringPalindrome() {
        boolean result = CourseToolkit.isPalindrome("");

        assertFalse(result);
    }

    @Test
    void throwsIllegalArgumentExceptionForNullPalindrome() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.isPalindrome(null));
    }

    @Test
    void throwsIllegalArgumentExceptionForNullAverage() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.average(null));
    }

    @Test
    void returnsCorrectAverage() {
        double result = CourseToolkit.average(new int[]{1, 2, 3, 4, 5});

        assertTrue(result == 3.0);
    }

    @Test
    void returnsAverageForSingleElement() {
        double result = CourseToolkit.average(new int[]{5});

        assertTrue(result == 5.0);
    }

    @Test
    void returnsZeroAverageForEmptyArray() {
        double result = CourseToolkit.average(new int[]{});

        assertTrue(result == 0.0);
    }
}