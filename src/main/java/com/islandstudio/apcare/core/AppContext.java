package com.islandstudio.apcare.core;

import com.islandstudio.apcare.constant.io.PersistenceFile;
import com.islandstudio.apcare.persistence.DoctorPersistenceHandler;
import com.islandstudio.apcare.persistence.AppointmentPersistenceHandler;
import com.islandstudio.apcare.persistence.LabRequestPersistenceHandler;
import com.islandstudio.apcare.persistence.LeavePersistenceHandler;
import com.islandstudio.apcare.persistence.MedicalRecordPersistenceHandler;
import com.islandstudio.apcare.persistence.MedicinePersistenceHandler;
import com.islandstudio.apcare.persistence.PatientPersistenceHandler;
import com.islandstudio.apcare.persistence.MedicalManagerPersistenceHandler;
import com.islandstudio.apcare.persistence.PrescriptionPersistenceHandler;
import com.islandstudio.apcare.persistence.PrescriptionDetailPersistenceHandler;
import com.islandstudio.apcare.persistence.TestTypePersistenceHandler;
import com.islandstudio.apcare.persistence.UserPersistenceHandler;

/***
 * This is an App Context which contains all singleton services
 */
public final class AppContext {
    private static AppContext context;

    /* Persistence Handlers */
    private final UserPersistenceHandler userPersistenceHandler;
    private final PatientPersistenceHandler patientPersistenceHandler;
    private final DoctorPersistenceHandler doctorPersistenceHandler;
    private final AppointmentPersistenceHandler appointmentPersistenceHandler;
    private final MedicalManagerPersistenceHandler medicalManagerPersistenceHandler;
    private final LabRequestPersistenceHandler labRequestPersistenceHandler;
    private final LeavePersistenceHandler leavePersistenceHandler;
    private final MedicalRecordPersistenceHandler medicalRecordPersistenceHandler;
    private final PrescriptionPersistenceHandler prescriptionPersistenceHandler;
    private final PrescriptionDetailPersistenceHandler prescriptionDetailPersistenceHandler;
    private final MedicinePersistenceHandler medicinePersistenceHandler;
    private final TestTypePersistenceHandler testTypePersistenceHandler;

    private final AuthenticationHandler authenticationHandler;
    private final IdCounterManager idCounterManager;

    private AppContext() {
        this.userPersistenceHandler = new UserPersistenceHandler(PersistenceFile.USER.getPersistenceFile());
        this.patientPersistenceHandler = new PatientPersistenceHandler(PersistenceFile.PATIENT.getPersistenceFile());
        this.doctorPersistenceHandler = new DoctorPersistenceHandler(PersistenceFile.DOCTOR.getPersistenceFile());
        this.appointmentPersistenceHandler = new AppointmentPersistenceHandler(PersistenceFile.APPOINTMENT.getPersistenceFile());
        this.medicalManagerPersistenceHandler = new MedicalManagerPersistenceHandler(PersistenceFile.MEDICAL_MANAGER.getPersistenceFile());
        this.labRequestPersistenceHandler = new LabRequestPersistenceHandler(PersistenceFile.LAB_REQUEST.getPersistenceFile());
        this.leavePersistenceHandler = new LeavePersistenceHandler(PersistenceFile.LEAVE.getPersistenceFile());
        this.medicalRecordPersistenceHandler = new MedicalRecordPersistenceHandler(PersistenceFile.MEDICAL_RECORD.getPersistenceFile());
        this.prescriptionPersistenceHandler = new PrescriptionPersistenceHandler(PersistenceFile.PRESCRIPTION.getPersistenceFile());
        this.prescriptionDetailPersistenceHandler = new PrescriptionDetailPersistenceHandler(PersistenceFile.PRESCRIPTION_DETAIL.getPersistenceFile());
        this.medicinePersistenceHandler = new MedicinePersistenceHandler(PersistenceFile.MEDICINE.getPersistenceFile());
        this.testTypePersistenceHandler = new TestTypePersistenceHandler(PersistenceFile.TEST_TYPE.getPersistenceFile());

        this.idCounterManager = new IdCounterManager(userPersistenceHandler, patientPersistenceHandler, doctorPersistenceHandler,medicalManagerPersistenceHandler);
        this.authenticationHandler = new AuthenticationHandler(userPersistenceHandler, patientPersistenceHandler);
    }

    /* Force to use synchronize as to ensure thread safe singleton instantiation */
    public static synchronized AppContext getContext() {
        if (context == null) {
            context = new AppContext();
        }

        return context;
    }

    public IdCounterManager getIdCounterManager() {
        return idCounterManager;
    }

    public AuthenticationHandler getAuthenticationHandler() {
        return authenticationHandler;
    }

    public UserPersistenceHandler getUserPersistenceHandler() {
        return userPersistenceHandler;
    }

    public PatientPersistenceHandler getPatientPersistenceHandler() {
        return patientPersistenceHandler;
    }

    public DoctorPersistenceHandler getDoctorPersistenceHandler() {
        return doctorPersistenceHandler;
    }

    public AppointmentPersistenceHandler getAppointmentPersistenceHandler()
    {
        return appointmentPersistenceHandler;
    }
    
    public MedicalManagerPersistenceHandler getMedicalManagerPersistenceHandler(){
        return medicalManagerPersistenceHandler;
    }

    public LabRequestPersistenceHandler getLabRequestPersistenceHandler()
    {
        return labRequestPersistenceHandler;
    }

    public LeavePersistenceHandler getLeavePersistenceHandler()
    {
        return leavePersistenceHandler;
    }

    public MedicalRecordPersistenceHandler getMedicalRecordPersistenceHandler()
    {
        return medicalRecordPersistenceHandler;
    }

    public PrescriptionPersistenceHandler getPrescriptionPersistenceHandler()
    {
        return prescriptionPersistenceHandler;
    }

    public PrescriptionDetailPersistenceHandler getPrescriptionDetailPersistenceHandler()
    {
        return prescriptionDetailPersistenceHandler;
    }

    public MedicinePersistenceHandler getMedicinePersistenceHandler()
    {
        return medicinePersistenceHandler;
    }

    public TestTypePersistenceHandler getTestTypePersistenceHandler()
    {
        return testTypePersistenceHandler;
    }
}
