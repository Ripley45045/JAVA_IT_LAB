
package edu.course.lab06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoxTest {

    @Test
    void shouldStoreString() {
        Box<String> box = new Box<>("Hello");

        assertEquals("Hello", box.get());

        box.set("Java");

        assertEquals("Java", box.get());
    }

    @Test
    void shouldStoreInteger() {
        Box<Integer> box = new Box<>(100);

        assertEquals(100, box.get());

        box.set(200);

        assertEquals(200, box.get());
    }

    // Не скомпилируется: Box<String> box = new Box<>(123);
}
