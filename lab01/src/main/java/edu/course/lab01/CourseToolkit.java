package edu.course.lab01;

/**
 * �?��+�?�>�?�?��� �?��'�?�?�< �?�>�? ����?�?�?�� �>���+�?�'�<.
 */
public final class CourseToolkit {

    private CourseToolkit() {
        // �?�'��>��'���?�?�<�� ��>���?�? �?�� �?�?�>���? �����?���>�?�?�?�?. �?>"
    }

    /**
     * �'�?���?�?���%����' true, ��?�>�� �ؐ�?�>�? �ؐ�'�?�?��.
     */
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    /**
     * �'�?���?�?���%����' true, если number — простое число, false в противном случае.
     * Числа меньше 2 не являются простыми.
     */
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * �'�?���?�?���%����' true, если text — палиндром (читается одинаково с обеих сторон),
     * false в противном случае. null считается ошибкой.
     */
    public static boolean isPalindrome(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (text.isEmpty()) {
            return false;
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * �?��?��?�>�?�%����' среднее арифметическое значение элементов массива values.
     * null считается ошибкой.
     */
    public static double average(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Values array cannot be null");
        }
        if (values.length == 0) {
            return 0.0;
        }
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return (double) sum / values.length;
    }
}