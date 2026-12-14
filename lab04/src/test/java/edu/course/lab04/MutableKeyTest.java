package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MutableKeyTest {

    @Test
    void changingKeyFieldAfterPutBreaksLookup() {
        MutableKey key = new MutableKey(1);
        Map<MutableKey, String> map = new HashMap<>();
        map.put(key, "value");
        assertEquals("value", map.get(key));

        key.setId(2);

        assertNull(map.get(key));
        assertFalse(map.containsKey(key));
        assertEquals(1, map.size());
    }

    private static final class MutableKey {

        private int id;

        private MutableKey(int id) {
            this.id = id;
        }

        private void setId(int id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof MutableKey)) {
                return false;
            }
            MutableKey that = (MutableKey) o;
            return id == that.id;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(id);
        }
    }
}
