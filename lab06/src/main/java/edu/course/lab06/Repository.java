
package edu.course.lab06;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Repository<ID, T> {

    private final Map<ID, T> storage = new LinkedHashMap<>();

    public void save(ID id, T value) {
        if (id == null || value == null) {
            throw new NullPointerException("ID and value cannot be null");
        }
        storage.put(id, value);
    }

    public T findById(ID id) {
        return storage.get(id);
    }

    public boolean containsId(ID id) {
        return storage.containsKey(id);
    }

    public T delete(ID id) {
        return storage.remove(id);
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    public int size() {
        return storage.size();
    }
}
