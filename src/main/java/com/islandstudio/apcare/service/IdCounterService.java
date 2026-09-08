package com.islandstudio.apcare.service;

import com.islandstudio.apcare.repository.DoctorRepository;
import com.islandstudio.apcare.repository.PatientRepository;

import java.util.Comparator;
import java.util.concurrent.atomic.AtomicInteger;

public final class IdCounterService {
    private static final int MAX_SEQUENCE_DIGIT = 5; // 00001 ~ 99999
    private static final String PATIENT_ID_PREFIX = "P";
    private static final String DOCTOR_ID_PREFIX = "D";
    private static final String MEDICAL_MANAGER_ID_PREFIX = "MM";
    private static final String APPOINTMENT_ID_PREFIX = "AP";
    private static final String FEEDBACK_ID_PREFIX = "FB";
    private static final String PAYMENT_ID_PREFIX = "PYM";

    private final AtomicInteger medicalManagerIdCount = new AtomicInteger(1);
    private final AtomicInteger doctorIdCounter = new AtomicInteger(1);
    private final AtomicInteger patientIdCounter = new AtomicInteger(1);
    private final AtomicInteger appointmentIdCounter = new AtomicInteger(1);
    private final AtomicInteger feedbackIdCounter = new AtomicInteger(1);
    private final AtomicInteger paymentIdCounter = new AtomicInteger(1);

    /* Repositories */
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public IdCounterService(
            PatientRepository patientRepository,
            DoctorRepository doctorRepository
    ) {
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;

        initializeCounter();
    }

    private void initializeCounter() {
        /* Get all latest numeric ids */
        int latestPatientNumericId = patientRepository.findAll().stream()
                .filter(patientData -> patientData.getPatientId().startsWith(PATIENT_ID_PREFIX))
                .map(patientData -> extractNumericId(patientData.getPatientId(), PATIENT_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0);

        int latestDoctorNumericId = doctorRepository.findAll().stream()
                .filter(doctorData -> doctorData.getDoctorId().startsWith(DOCTOR_ID_PREFIX))
                .map(doctorData -> extractNumericId(doctorData.getDoctorId(), DOCTOR_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0);

        /* Assign the numeric id based on the latest value */
        patientIdCounter.set(latestPatientNumericId + 1);
        doctorIdCounter.set(latestDoctorNumericId + 1);
    }

    public String getNextSequencePatientId() {
        int nextSequence = patientIdCounter.getAndIncrement();

        return formatIdSequence(PATIENT_ID_PREFIX, nextSequence);
    }

    public String getNextSequenceDoctorId() {
        int nextSequence = doctorIdCounter.getAndIncrement();

        return formatIdSequence(DOCTOR_ID_PREFIX, nextSequence);
    }

    private String formatIdSequence(String prefix, int nextSequence) {
        String formattedIdSequence = prefix + "%0" + MAX_SEQUENCE_DIGIT + "d";

        return formattedIdSequence.formatted(nextSequence);
    }

    private int extractNumericId(String idValue, String prefix) {
        return Integer.parseInt(idValue.substring(prefix.length()));
    }
}
