package com.islandstudio.apcare.constant;

import java.io.File;

public enum PersistenceFile {
    /* This enum is to store persistence file entry */
    ;

    private final File persistenceFile;

    PersistenceFile(File persistenceFile) {
        this.persistenceFile = persistenceFile;
    }

    public File getPersistenceFile() {
        return this.persistenceFile;
    }
}
