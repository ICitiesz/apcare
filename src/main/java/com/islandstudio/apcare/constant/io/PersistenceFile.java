package com.islandstudio.apcare.constant.io;

import java.io.File;
import java.io.IOException;

public enum PersistenceFile {
    /* This enum is to store persistence file entry */
    USER(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "user.txt")),
    MEDICAL_MANAGER(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "medical_manager.txt")),
    DOCTOR(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "doctor.txt")),
    PATIENT(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "patient.txt")),
    APPOINTMENT(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "appointment.txt")),
    FEEDBACK(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "feedback.txt")),
    DEPARTMENT(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "department.txt")),
    PAYMENT(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(),"payment.txt")),
    ROSTER(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "roster.txt")),
    ROOM(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "room.txt")),
    INSURANCE_COMPANY(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "insurance_company.txt"))
    ;

    private final File persistenceFile;

    PersistenceFile(File persistenceFile) {
        this.persistenceFile = persistenceFile;
    }

    public File getPersistenceFile() {
        return this.persistenceFile;
    }

    public static void initPersistenceFile() {
        for (PersistenceFile persistenceFile : PersistenceFile.values()) {
            if (persistenceFile.getPersistenceFile().exists()) continue;

            try {
                persistenceFile.getPersistenceFile().createNewFile();
            } catch (IOException e) {
                System.out.println("There was a error while creating the persistence file");
            }
        }
    }
}
