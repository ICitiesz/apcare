package com.islandstudio.apcare.constant.io;

import java.io.File;

public enum PersistenceFile {
    /* This enum is to store persistence file entry */
    USER(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "user.txt")),
    PATIENT(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "patient.txt"))
    ;

    private final File persistenceFile;

    PersistenceFile(File persistenceFile) {
        this.persistenceFile = persistenceFile;
    }

    public File getPersistenceFile() {
        return this.persistenceFile;
    }
}
