package com.islandstudio.apcare.core;

import com.islandstudio.apcare.constant.io.PersistenceFile;
import com.islandstudio.apcare.persistence.AppointmentPersistenceHandler;
import com.islandstudio.apcare.persistence.DoctorPersistenceHandler;
import com.islandstudio.apcare.persistence.FeedbackPersistenceHandler;
import com.islandstudio.apcare.persistence.PatientPersistenceHandler;
import com.islandstudio.apcare.persistence.PaymentPersistenceHandler;
import com.islandstudio.apcare.persistence.UserPersistenceHandler;
import com.islandstudio.apcare.persistence.MedicalManagerPersistenceHandler;

/***
 * This is an App Context which contains all singleton services
 */
public final class AppContext {
    private static AppContext context;

    /* Persistence Handlers */
    private final UserPersistenceHandler userPersistenceHandler;
    private final PatientPersistenceHandler patientPersistenceHandler;
    private final DoctorPersistenceHandler doctorPersistenceHandler;
    private final MedicalManagerPersistenceHandler medicalManagerPersistenceHandler;
    private final AppointmentPersistenceHandler appointmentPersistenceHandler;
    private final FeedbackPersistenceHandler feedbackPersistenceHandler;
    private final PaymentPersistenceHandler paymentPersistenceHandler;
    private final DepartmentPersistenceHandler departmentPersistenceHandler;

    private final AuthenticationHandler authenticationHandler;
    private final IdCounterManager idCounterManager;

    private AppContext() {
        this.userPersistenceHandler = new UserPersistenceHandler(PersistenceFile.USER.getPersistenceFile());
        this.patientPersistenceHandler = new PatientPersistenceHandler(PersistenceFile.PATIENT.getPersistenceFile());
        this.doctorPersistenceHandler = new DoctorPersistenceHandler(PersistenceFile.DOCTOR.getPersistenceFile());
        this.medicalManagerPersistenceHandler = new MedicalManagerPersistenceHandler(PersistenceFile.MEDICAL_MANAGER.getPersistenceFile());
        this.appointmentPersistenceHandler = new AppointmentPersistenceHandler(PersistenceFile.APPOINTMENT.getPersistenceFile());
        this.feedbackPersistenceHandler = new FeedbackPersistenceHandler(PersistenceFile.FEEDBACK.getPersistenceFile());
        this.paymentPersistenceHandler = new PaymentPersistenceHandler(PersistenceFile.PAYMENT.getPersistenceFile());
        this.departmentPersistenceHandler = new DepartmentPersistenceHandler(PersistenceFile.DEPARTMENT.getPersistenceFile());


        this.idCounterManager = new IdCounterManager(userPersistenceHandler, patientPersistenceHandler, doctorPersistenceHandler, medicalManagerPersistenceHandler, appointmentPersistenceHandler, feedbackPersistenceHandler, paymentPersistenceHandler, departmentPersistenceHandler);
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

    public AppointmentPersistenceHandler getAppointmentPersistenceHandler(){
        return appointmentPersistenceHandler;
    }

    public FeedbackPersistenceHandler getFeedbackPersistenceHandler(){
        return feedbackPersistenceHandler;
    }

    public PaymentPersistenceHandler getPaymentPersistenceHandler(){
        return paymentPersistenceHandler;
    }

    public MedicalManagerPersistenceHandler getMedicalManagerPersistenceHandler(){
        return medicalManagerPersistenceHandler;
    }

    public DepartmentPersistenceHandler getDepartmentPersistenceHandler(){
        return departmentPersistenceHandler;
    }
}
