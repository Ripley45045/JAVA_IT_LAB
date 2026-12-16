package edu.course.lab04;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * Хеш-таблица задач проектов с методом цепочек.
 * Ключ — IssueId, значение — ProjectTask.
 */
public class ChainedHashTable {

    // Массив списков для хранения элементов с одинаковым индексом.
    private final List<Entry>[] buckets;
    private int size;

    // Пара ключ-значение.
    private static class Entry {
        IssueId key;
        ProjectTask value;

        Entry(IssueId key, ProjectTask value) {
            this.key = key;
            this.value = value;
        }
    }

    // Создание таблицы с заданным количеством корзин.
    @SuppressWarnings("unchecked")
    public ChainedHashTable(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        buckets = (List<Entry>[]) new List<?>[capacity];

        for (int i = 0; i < capacity; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    // Вычисление индекса корзины.
    private int index(IssueId key) {
        if (key == null) {
            throw new IllegalArgumentException("Key must not be null");
        }
        return Math.floorMod(key.hashCode(), buckets.length);
    }

    // Добавление элемента или замена существующего.
    public void put(IssueId key, ProjectTask value) {
        if (value == null) {
            throw new IllegalArgumentException("Value must not be null");
        }

        int index = index(key);

        for (Entry entry : buckets[index]) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        buckets[index].add(new Entry(key, value));
        size++;
    }

    // Получение значения по ключу.
    public ProjectTask get(IssueId key) {
        int index = index(key);

        for (Entry entry : buckets[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    // Удаление элемента по ключу.
    public boolean remove(IssueId key) {
        int index = index(key);
        Iterator<Entry> iterator = buckets[index].iterator();

        while (iterator.hasNext()) {
            if (iterator.next().key.equals(key)) {
                iterator.remove();
                size--;
                return true;
            }
        }
        return false;
    }

    // Проверка наличия ключа.
    public boolean containsKey(IssueId key) {
        return get(key) != null;
    }

    // Количество элементов в таблице.
    public int size() {
        return size;
    }
}