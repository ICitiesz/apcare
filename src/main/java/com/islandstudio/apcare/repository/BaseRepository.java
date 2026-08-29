package com.islandstudio.apcare.repository;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Interface for the BaseRepository
 * @param <T> Data Entity
 */
public interface BaseRepository<T> {
    Optional<T> findBy(Predicate<T> findPredicate);
    List<T> findListBy(Predicate<T> findPredicate);
    List<T> findAll();
    boolean isExistBy(Predicate<T> predicate);
    void insert(T dataEntity);
    Optional<T> insertAndReturn(T dataEntity);
    int deleteBy(Predicate<T> findPredicate);
}
