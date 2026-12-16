package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChainedHashTableTest {

    // Проверяем добавление и получение задачи.
    @Test
    void shouldPutAndGetTask() {
        ChainedHashTable table = new ChainedHashTable(10);

        IssueId id = new IssueId("PROJ", 1);
        ProjectTask task = new ProjectTask(
                "1", "Create website", TaskStatus.NEW, 5
        );

        table.put(id, task);

        assertEquals(task, table.get(id));
        assertEquals(1, table.size());
    }

    // Проверяем поиск по другому, но равному ключу.
    @Test
    void shouldFindTaskByEqualKey() {
        ChainedHashTable table = new ChainedHashTable(10);

        IssueId first = new IssueId("PROJ", 1);
        IssueId second = new IssueId("PROJ", 1);

        ProjectTask task = new ProjectTask(
                "1", "Create website", TaskStatus.NEW, 5
        );

        table.put(first, task);

        assertEquals(task, table.get(second));
    }

    // Проверяем замену значения без увеличения размера.
    @Test
    void shouldReplaceExistingValue() {
        ChainedHashTable table = new ChainedHashTable(10);

        IssueId id = new IssueId("PROJ", 1);

        ProjectTask first = new ProjectTask(
                "1", "First task", TaskStatus.NEW, 5
        );

        ProjectTask second = new ProjectTask(
                "2", "Second task", TaskStatus.IN_PROGRESS, 8
        );

        table.put(id, first);
        table.put(new IssueId("PROJ", 1), second);

        assertEquals(second, table.get(id));
        assertEquals(1, table.size());
    }

    // Проверяем хранение разных ключей.
    @Test
    void shouldStoreDifferentKeys() {
        ChainedHashTable table = new ChainedHashTable(10);

        IssueId first = new IssueId("PROJ", 1);
        IssueId second = new IssueId("PROJ", 2);

        ProjectTask task1 = new ProjectTask(
                "1", "Task one", TaskStatus.NEW, 3
        );

        ProjectTask task2 = new ProjectTask(
                "2", "Task two", TaskStatus.NEW, 4
        );

        table.put(first, task1);
        table.put(second, task2);

        assertEquals(task1, table.get(first));
        assertEquals(task2, table.get(second));
        assertEquals(2, table.size());
    }

    // Проверяем удаление существующего элемента.
    @Test
    void shouldRemoveTask() {
        ChainedHashTable table = new ChainedHashTable(10);

        IssueId id = new IssueId("PROJ", 1);
        ProjectTask task = new ProjectTask(
                "1", "Task", TaskStatus.NEW, 2
        );

        table.put(id, task);

        assertTrue(table.remove(id));
        assertNull(table.get(id));
        assertEquals(0, table.size());
    }

    // Проверяем удаление отсутствующего элемента.
    @Test
    void shouldReturnFalseWhenRemovingMissingKey() {
        ChainedHashTable table = new ChainedHashTable(10);

        assertFalse(table.remove(new IssueId("PROJ", 99)));
        assertEquals(0, table.size());
    }

    // Проверяем наличие ключа.
    @Test
    void shouldCheckKeyPresence() {
        ChainedHashTable table = new ChainedHashTable(10);

        IssueId id = new IssueId("PROJ", 1);
        ProjectTask task = new ProjectTask(
                "1", "Task", TaskStatus.NEW, 2
        );

        table.put(id, task);

        assertTrue(table.containsKey(id));
        assertFalse(table.containsKey(new IssueId("PROJ", 2)));
    }

    // Проверяем обработку некорректной вместимости.
    @Test
    void shouldRejectInvalidCapacity() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ChainedHashTable(0)
        );
    }

    // Проверяем запрет null в качестве ключа.
    @Test
    void shouldRejectNullKey() {
        ChainedHashTable table = new ChainedHashTable(10);

        assertThrows(
                IllegalArgumentException.class,
                () -> table.put(null, new ProjectTask(
                        "1", "Task", TaskStatus.NEW, 2
                ))
        );
    }
}