package com.islandstudio.apcare.persistence;

public interface SoftDeletable {
    boolean isDeleted();
    void setDeleted(boolean deleted);
}
