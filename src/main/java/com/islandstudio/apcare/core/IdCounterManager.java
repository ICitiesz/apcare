package com.islandstudio.apcare.core;

import com.islandstudio.apcare.persistence.*;

import java.util.Comparator;
import java.util.concurrent.atomic.AtomicInteger;

public final class IdCounterManager {
    private static final int MAX_SEQUENCE_DIGIT = 5; // 00001 ~ 99999

    private static final String USER_ID_PREFIX = "USR";
    private static final String PATIENT_ID_PREFIX = "PAT";
    private static final String DOCTOR_ID_PREFIX = "DOC";
    private static final String MEDICAL_MANAGER_ID_PREFIX = "MGR";
    private static final String DEPARTMENT_ID_PREFIX = "DPT";
    private static final String APPOINTMENT_ID_PREFIX = "AP";
    private static final String FEEDBACK_ID_PREFIX = "FB";
    private static final String PAYMENT_ID_PREFIX = "PYM";
    private static final String ROSTER_ID_PREFIX = "ROS";
    private static final String ROOM_ID_PREFIX = "RMM";
    private static final String INSURANCE_COMPANY_ID_PREFIX = "INS";

    private final AtomicInteger userIdCounter = new AtomicInteger(1);
    private final AtomicInteger medicalManagerIdCounter = new AtomicInteger(1);
    private final AtomicInteger doctorIdCounter = new AtomicInteger(1);
    private final AtomicInteger patientIdCounter = new AtomicInteger(1);
    private final AtomicInteger departmentIdCounter = new AtomicInteger(1);
    private final AtomicInteger appointmentIdCounter = new AtomicInteger(1);
    private final AtomicInteger feedbackIdCounter = new AtomicInteger(1);
    private final AtomicInteger paymentIdCounter = new AtomicInteger(1);
    private final AtomicInteger rosterIdCounter = new AtomicInteger(1);
    private final AtomicInteger roomIdCounter = new AtomicInteger(1);
    private final AtomicInteger insuranceCompanyIdCounter = new AtomicInteger(1);

    /* Persistence Handlers */
    private final UserPersistenceHandler userPersistenceHandler;
    private final PatientPersistenceHandler patientPersistenceHandler;
    private final DoctorPersistenceHandler doctorPersistenceHandler;
    private final MedicalManagerPersistenceHandler medicalManagerPersistenceHandler;
    private final AppointmentPersistenceHandler appointmentPersistenceHandler;
    private final FeedbackPersistenceHandler feedbackPersistenceHandler;
    private final PaymentPersistenceHandler paymentPersistenceHandler;
    private final DepartmentPersistenceHandler departmentPersistenceHandler;
    private final RosterPersistenceHandler rosterPersistenceHandler;
    private final RoomPersistenceHandler roomPersistenceHandler;
    private final InsuranceCompanyPersistenceHandler insuranceCompanyPersistenceHandler;

    public IdCounterManager(
        UserPersistenceHandler userPersistenceHandler,
        PatientPersistenceHandler patientPersistenceHandler,
        DoctorPersistenceHandler doctorPersistenceHandler,
        MedicalManagerPersistenceHandler medicalManagerPersistenceHandler,
        AppointmentPersistenceHandler appointmentPersistenceHandler,
        FeedbackPersistenceHandler feedbackPersistenceHandler,
        PaymentPersistenceHandler paymentPersistenceHandler,
        DepartmentPersistenceHandler departmentPersistenceHandler,
        RosterPersistenceHandler rosterPersistenceHandler,
        RoomPersistenceHandler roomPersistenceHandler,
        InsuranceCompanyPersistenceHandler insuranceCompanyPersistenceHandler
    ) {
        this.userPersistenceHandler = userPersistenceHandler;
        this.patientPersistenceHandler = patientPersistenceHandler;
        this.doctorPersistenceHandler = doctorPersistenceHandler;
        this.medicalManagerPersistenceHandler = medicalManagerPersistenceHandler;
        this.appointmentPersistenceHandler = appointmentPersistenceHandler;
        this.feedbackPersistenceHandler = feedbackPersistenceHandler;
        this.paymentPersistenceHandler = paymentPersistenceHandler;
        this.departmentPersistenceHandler = departmentPersistenceHandler;
        this.rosterPersistenceHandler = rosterPersistenceHandler;
        this.roomPersistenceHandler = roomPersistenceHandler;
        this.insuranceCompanyPersistenceHandler = insuranceCompanyPersistenceHandler;

        initializeCounter();
    }

    private synchronized void initializeCounter() {
        /* Get all latest numeric ids */
        int latestUserNumericId = userPersistenceHandler.getAll().stream()
                .filter(user -> user.getUserId().startsWith(USER_ID_PREFIX))
                .map(user -> extractNumericId(user.getUserId(), USER_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0) + 1;

        int latestPatientNumericId = patientPersistenceHandler.getAll().stream()
                .filter(patientData -> patientData.getPatientId().startsWith(PATIENT_ID_PREFIX))
                .map(patientData -> extractNumericId(patientData.getPatientId(), PATIENT_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0) + 1;

        int latestDoctorNumericId = doctorPersistenceHandler.getAll().stream()
                .filter(doctorData -> doctorData.getDoctorId().startsWith(DOCTOR_ID_PREFIX))
                .map(doctorData -> extractNumericId(doctorData.getDoctorId(), DOCTOR_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0) + 1;

         int latestMedicalManagerNumericId = medicalManagerPersistenceHandler.getAll().stream()
                .filter(medicalManager -> medicalManager.getMedicalManagerId().startsWith(MEDICAL_MANAGER_ID_PREFIX))
                .map(medicalManager -> extractNumericId(medicalManager.getMedicalManagerId(), MEDICAL_MANAGER_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0) + 1;

         int latestDepartmentNumericId = departmentPersistenceHandler.getAll().stream()
                .filter(department -> department.getDepartmentId().startsWith(DEPARTMENT_ID_PREFIX))
                .map(department -> extractNumericId(department.getDepartmentId(), DEPARTMENT_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0) + 1;
         
         int latestRosterNumericId = rosterPersistenceHandler.getAll().stream()
                .filter(roster -> roster.getRosterId().startsWith(ROSTER_ID_PREFIX))
                .map(roster -> extractNumericId(roster.getRosterId(), ROSTER_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0) + 1;

        int latestAppointmentNumericId = appointmentPersistenceHandler.getAll().stream()
                .filter(appointmentData -> appointmentData.getAppointmentId().startsWith(APPOINTMENT_ID_PREFIX))
                .map(appointmentData -> extractNumericId(appointmentData.getAppointmentId(), APPOINTMENT_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0) + 1;

        int latestFeedbackNumericId = feedbackPersistenceHandler.getAll().stream()
                .filter(feedbackData -> feedbackData.getFeedbackID().startsWith(FEEDBACK_ID_PREFIX))
                .map(feedbackData -> extractNumericId(feedbackData.getFeedbackID(), FEEDBACK_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0) + 1;

        int latestPaymentNumericId = paymentPersistenceHandler.getAll().stream()
                .filter(paymentData -> paymentData.getPaymentId().startsWith(PAYMENT_ID_PREFIX))
                .map(paymentData -> extractNumericId(paymentData.getPaymentId(), PAYMENT_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0) + 1;

        int latestRoomNumericId = roomPersistenceHandler.getAll().stream()
                .filter(room -> room.getRoomId().startsWith(ROOM_ID_PREFIX))
                .map(room -> extractNumericId(room.getRoomId(), ROOM_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0) + 1;

        int latestInsuranceCompanyNumericId = insuranceCompanyPersistenceHandler.getAll().stream()
                .filter(insuranceCompanyData -> insuranceCompanyData.getInsuranceCompanyId().startsWith(INSURANCE_COMPANY_ID_PREFIX))
                .map(insuranceCompanyData -> extractNumericId(insuranceCompanyData.getInsuranceCompanyId(), INSURANCE_COMPANY_ID_PREFIX))
                .max(Comparator.naturalOrder())
                .orElse(0) + 1;

        /* Assign the numeric id based on the latest value */
        userIdCounter.set(latestUserNumericId);
        patientIdCounter.set(latestPatientNumericId);
        doctorIdCounter.set(latestDoctorNumericId);
        medicalManagerIdCounter.set(latestMedicalManagerNumericId);
        appointmentIdCounter.set(latestAppointmentNumericId);
        feedbackIdCounter.set(latestFeedbackNumericId);
        paymentIdCounter.set(latestPaymentNumericId);
        departmentIdCounter.set(latestDepartmentNumericId);
        rosterIdCounter.set(latestRosterNumericId);
        roomIdCounter.set(latestRoomNumericId);
        insuranceCompanyIdCounter.set(latestInsuranceCompanyNumericId);
    }

    public String getNextSequenceUserId() {
        int nextSequence = userIdCounter.getAndIncrement();

        return formatIdSequence(USER_ID_PREFIX, nextSequence);
    }

    public String getNextSequencePatientId() {
        int nextSequence = patientIdCounter.getAndIncrement();

        return formatIdSequence(PATIENT_ID_PREFIX, nextSequence);
    }

    public String getNextSequenceDoctorId() {
        int nextSequence = doctorIdCounter.getAndIncrement();

        return formatIdSequence(DOCTOR_ID_PREFIX, nextSequence);
    }

    public String getNextSequenceMedicalManagerId() {
        int nextSequence = medicalManagerIdCounter.getAndIncrement();

        return formatIdSequence(MEDICAL_MANAGER_ID_PREFIX, nextSequence);
    }

    public String getNextSequenceDepartmentId() {
        int nextSequence = departmentIdCounter.getAndIncrement();

        return formatIdSequence(DEPARTMENT_ID_PREFIX, nextSequence);
    }
    
    public String getNextSequenceRosterId() {
        int nextSequence = rosterIdCounter.getAndIncrement();

        return formatIdSequence(ROSTER_ID_PREFIX, nextSequence);
    }

    public String getNextSequenceAppointmentId() {
        int nextSequence = appointmentIdCounter.getAndIncrement();

        return formatIdSequence(APPOINTMENT_ID_PREFIX, nextSequence);
    }

    public String getNextSequenceFeedbackId() {
        int nextSequence = feedbackIdCounter.getAndIncrement();

        return formatIdSequence(FEEDBACK_ID_PREFIX, nextSequence);
    }

    public String getNextSequencePaymentId(){
        int nextSequence = paymentIdCounter.getAndIncrement();

        return formatIdSequence(PAYMENT_ID_PREFIX, nextSequence);
    }

    public String getNextSequenceRoomId() {
        int nextSequence = roomIdCounter.getAndIncrement();

        return formatIdSequence(ROOM_ID_PREFIX, nextSequence);
    }

    public String getNextSequenceInsuranceCompanyId(){
        int nextSequence = insuranceCompanyIdCounter.getAndIncrement();

        return formatIdSequence(INSURANCE_COMPANY_ID_PREFIX, nextSequence);
    }

    private String formatIdSequence(String prefix, int nextSequence) {
        String formattedIdSequence = prefix + "%0" + MAX_SEQUENCE_DIGIT + "d";

        return formattedIdSequence.formatted(nextSequence);
    }

    private int extractNumericId(String idValue, String prefix) {
        return Integer.parseInt(idValue.substring(prefix.length()));
    }
}
