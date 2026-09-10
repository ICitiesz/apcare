package com.islandstudio.apcare.entity;

/**
 *
 * @param <T> Domain entity
 * @param <U> Data entity
 */
@Deprecated(forRemoval = true)
public abstract class BaseDomainEntityConfiguration<T, U> {
    public abstract T toDomainEntity(U dataEntity);
}
