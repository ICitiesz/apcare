package com.islandstudio.apcare.constant.io;

import java.io.File;

public enum PersistenceFile {
    /* This enum is to store persistence file entry */
    USER(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "user.txt")),
    MEDICAL_MANAGER(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "medical_manager.txt")),
    DOCTOR(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "doctor.txt")),
    PATIENT(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "patient.txt")),
    APPOINTMENT(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "appointment.txt")),
    FEEDBACK(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "feedback.txt")),
    DEPARTMENT(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "department.txt"))
    ;

    private final File persistenceFile;

    PersistenceFile(File persistenceFile) {
        this.persistenceFile = persistenceFile;
    }

    public File getPersistenceFile() {
        return this.persistenceFile;
    }
}
