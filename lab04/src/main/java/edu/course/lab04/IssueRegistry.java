
package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

/**
 * Реестр задач. Использует HashMap.
 */
public class IssueRegistry {
    private final Map<IssueId, ProjectTask> tasks = new HashMap<>();

    /**
     * Добавляет задачу или заменяет существующую.
     */
    public ProjectTask put(IssueId id, ProjectTask task) {
        requireNotNull(id, "id");
        requireNotNull(task, "task");
        return tasks.put(id, task);
    }

    /**
     * Возвращает задачу по идентификатору.
     */
    public ProjectTask get(IssueId id) {
        requireNotNull(id, "id");
        return tasks.get(id);
    }

    /**
     * Удаляет задачу и возвращает её.
     */
    public ProjectTask remove(IssueId id) {
        requireNotNull(id, "id");
        return tasks.remove(id);
    }

    /**
     * Проверяет, существует ли такой идентификатор.
     */
    public boolean containsKey(IssueId id) {
        requireNotNull(id, "id");
        return tasks.containsKey(id);
    }

    /**
     * Возвращает количество задач.
     */
    public int size() {
        return tasks.size();
    }

    // Запрещает передавать null вместо обязательного значения.
    private static void requireNotNull(Object value, String name) {
        if (value == null) {
            throw new IllegalArgumentException(name + " must not be null");
        }
    }
}
