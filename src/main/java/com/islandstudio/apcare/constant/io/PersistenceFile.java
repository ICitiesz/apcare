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
    INSURANCE_COMPANY(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "insurance_company.txt")),
    LAB_REQUEST(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "lab_request.txt")),
    MEDICAL_RECORD(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "medical_record.txt")),
    PRESCRIPTION(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "prescription.txt")),
    PRESCRIPTION_DETAIL(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "prescription_detail.txt")),
    MEDICINE(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "medicine.txt")),
    TEST_TYPE(new File(DataDirectory.PERSISTENCE_DIRECTORY.getDirectory(), "test_type.txt"))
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
                File parentDirectory = persistenceFile.getPersistenceFile().getParentFile();
                if (parentDirectory != null && !parentDirectory.exists()) {
                    parentDirectory.mkdirs();
                }
                persistenceFile.getPersistenceFile().createNewFile();
            } catch (IOException e) {
                System.out.println("There was a error while creating the persistence file");
            }
        }
    }
}
