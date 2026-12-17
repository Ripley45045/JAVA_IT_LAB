
package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RepositoryTest {

    @Test
    void shouldSaveAndFind() {
        Repository<Integer, String> repository = new Repository<>();

        repository.save(1, "Java");

        assertEquals("Java", repository.findById(1));
        assertTrue(repository.containsId(1));
    }

    @Test
    void shouldUpdateExistingValue() {
        Repository<Integer, String> repository = new Repository<>();

        repository.save(1, "Java");
        repository.save(1, "Python");

        assertEquals("Python", repository.findById(1));
        assertEquals(1, repository.size());
    }

    @Test
    void shouldDeleteValue() {
        Repository<Integer, String> repository = new Repository<>();

        repository.save(1, "Java");
        String removed = repository.delete(1);

        assertEquals("Java", removed);
        assertFalse(repository.containsId(1));
    }

    @Test
    void shouldPreserveInsertionOrder() {
        Repository<Integer, String> repository = new Repository<>();

        repository.save(3, "Third");
        repository.save(1, "First");
        repository.save(2, "Second");

        assertEquals(
                List.of("Third", "First", "Second"),
                repository.findAll()
        );
    }

    @Test
    void shouldReturnEmptyListInitially() {
        Repository<Integer, String> repository = new Repository<>();

        assertTrue(repository.findAll().isEmpty());
        assertEquals(0, repository.size());
    }
}
