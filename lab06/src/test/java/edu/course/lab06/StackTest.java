
package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    @Test
    void shouldBeEmptyInitially() {
        Stack<String> stack = new Stack<>();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void shouldPushAndPeek() {
        Stack<String> stack = new Stack<>();
        stack.push("First");
        stack.push("Second");

        assertEquals("Second", stack.peek());
        assertEquals(2, stack.size());
    }

    @Test
    void shouldPopInLifoOrder() {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void shouldRejectNull() {
        Stack<String> stack = new Stack<>();
        assertThrows(NullPointerException.class,
                () -> stack.push(null));
    }

    @Test
    void shouldThrowWhenPoppingEmptyStack() {
        Stack<String> stack = new Stack<>();
        assertThrows(NoSuchElementException.class, stack::pop);
    }

    @Test
    void shouldThrowWhenPeekingEmptyStack() {
        Stack<String> stack = new Stack<>();
        assertThrows(NoSuchElementException.class, stack::peek);
    }
}
