package com.islandstudio.apcare.entity;

public abstract class BaseDomainEntityConfiguration<T, U> {
    public abstract T toDomainEntity(U dataEntity);
}
