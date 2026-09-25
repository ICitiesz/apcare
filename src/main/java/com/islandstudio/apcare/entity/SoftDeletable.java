package com.islandstudio.apcare.entity;

public interface SoftDeletable {
    boolean isDeleted();
    void setDeleted(boolean deleted);
}
