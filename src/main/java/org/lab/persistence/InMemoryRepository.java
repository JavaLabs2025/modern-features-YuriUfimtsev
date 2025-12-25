package org.lab.persistence;

import org.lab.domain.BaseRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class InMemoryRepository<Id, T>
        implements BaseRepository<Id, T> {

    protected final Map<Id, T> storage = new HashMap<>();

    @Override
    public Optional<T> findById(Id id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<T> findAll() {
        return List.copyOf(storage.values());
    }

    @Override
    public void save(T entity) {
        storage.put(getId(entity), entity);
    }

    protected abstract Id getId(T entity);
}
