package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void booksWithSameIsbnAreEqual() {
        Book book1 = new Book("123-456", "Title");
        Book book2 = new Book("123-456", "Other Title");
        assertEquals(book1, book2);
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book book1 = new Book("111", "Title1");
        Book book2 = new Book("222", "Title2");
        assertNotEquals(book1, book2);
    }

    @Test
    void hashCodeConsistency() {
        Book book = new Book("123", "Title");
        int code1 = book.hashCode();
        int code2 = book.hashCode();
        assertEquals(code1, code2);
    }

    @Test
    void bookCanBeUsedAsHashMapKey() {
        Book book = new Book("123", "Title");
        java.util.HashMap<Book, String> map = new java.util.HashMap<>();
        map.put(book, "Value");
        Book book2 = new Book("123", "Other");
        assertEquals("Value", map.get(book2));
    }

    @Test
    void bookWithNullIsbnThrows() {
        assertThrows(NullPointerException.class, () -> new Book(null, "Title"));
    }

    @Test
    void bookWithNullTitleThrows() {
        assertThrows(NullPointerException.class, () -> new Book("123", null));
    }
}