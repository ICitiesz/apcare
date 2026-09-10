package com.islandstudio.apcare.entity;

/**
 *
 * @param <T> Domain entity
 * @param <U> Data entity
 */
@Deprecated
public abstract class BaseDomainEntityConfiguration<T, U> {
    public abstract T toDomainEntity(U dataEntity);
}
