package com.islandstudio.apcare.constant.io;

import java.io.File;

public enum DataDirectory {
    /* This enum is to store data directory entry */
    APP_DIRECTORY(new File("APCare")),
    LOG_DIRECTORY(new File(DataDirectory.APP_DIRECTORY.directory, "logs")),
    PERSISTENCE_DIRECTORY(new File(DataDirectory.APP_DIRECTORY.directory, "persistence"));

    private final File directory;

    DataDirectory(File directory) {
        this.directory = directory;
    }

    public File getDirectory() {
        return this.directory;
    }
}