package com.islandstudio.apcare.service;

import com.islandstudio.apcare.repository.PatientRepository;

import java.util.Comparator;
import java.util.concurrent.atomic.AtomicInteger;

public final class IdCounterService {
    private static final int MAX_SEQUENCE_DIGIT = 5; // 00001 ~ 99999
    private static final String PATIENT_ID_PREFIX = "P";
    private static final String DOCTOR_ID_PREFIX = "D";

    private final AtomicInteger patientIdCounter = new AtomicInteger(1);
    private final AtomicInteger doctorAtomicCounter = new AtomicInteger(1);

    /* Repositories */
    private final PatientRepository patientRepository;

    public IdCounterService(
            PatientRepository patientRepository
    ) {
        this.patientRepository = patientRepository;

        initializeCounter();
    }

    private void initializeCounter() {
        /* Get all latest numeric ids */
        int latestPatientNumericId = patientRepository.findAll().stream()
                .filter(patientData -> patientData.getPatientId().startsWith(PATIENT_ID_PREFIX))
                .map(patientData -> extractNumericId(patientData.getPatientId(), PATIENT_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0);

        /* Assign the numeric id based on the latest value */
        patientIdCounter.set(latestPatientNumericId + 1);
    }

    public String getNextSequencePatientId() {
        int nextSequence = patientIdCounter.getAndIncrement();

        return formatIdSequence(PATIENT_ID_PREFIX, nextSequence);
    }

    private String formatIdSequence(String prefix, int nextSequence) {
        String formattedIdSequence = prefix + "%0" + MAX_SEQUENCE_DIGIT + "d";

        return formattedIdSequence.formatted(nextSequence);
    }

    private int extractNumericId(String idValue, String prefix) {
        return Integer.parseInt(idValue.substring(prefix.length()));
    }
}
