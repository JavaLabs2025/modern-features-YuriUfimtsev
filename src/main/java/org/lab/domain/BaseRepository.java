package org.lab.domain;

import java.util.List;
import java.util.Optional;

public interface BaseRepository<Id, T> {

    Optional<T> findById(Id id);

    List<T> findAll();

    void save(T entity);
}
