package com.islandstudio.apcare.constant.view;

public final class ActionCommand {
    public static final String TOGGLE_NAV_DRAWER = "toggle-nav-drawer";
    public static final String LOGIN_AS_PATIENT = "login-as-patient";
    public static final String LOGIN_AS_STAFF = "login-as-staff";
    public static final String REGISTER_AS_PATIENT = "register-as-patient";
    public static final String LOGOUT = "logout";
    public static final String UPDATE_GENERAL_USER_INFO = "update-general-user-info";
    public static final String UPDATE_PASSWORD = "update-password";
    public static final String UPDATE_PATIENT_INFO = "update-patient-info";
    public static final String UPDATE_DOCTOR_INFO = "update-doctor-info";

    /* Admin */
    public static final String RENDER_ADMIN_HOME_VIEW = "render-admin-home-view";
    public static final String RENDER_USER_MANAGEMENT_VIEW = "render-user-management-view";
    public static final String RENDER_DOCTOR_MANAGEMENT_VIEW = "render-doctor-management-view";
    public static final String RENDER_MEDICAL_MANAGER_MANAGEMENT_VIEW = "render-medical-manager-management-view";
    public static final String RENDER_PATIENT_MANAGEMENT_VIEW = "render-patient-management-view";
    public static final String RENDER_INSURANCE_COMPANY_MANAGEMENT_VIEW = "render-insurance-company-management-view";
    public static final String RENDER_ROOM_MANAGEMENT_VIEW = "render-room-management-view";
    public static final String RENDER_PAYMENT_MANAGEMENT_VIEW = "render-payment-management-view";
    public static final String RENDER_ASSIGN_MEDICAL_MANAGER_VIEW = "render-assign-medical-manager-view";
    public static final String RENDER_LAB_REQUEST_APPROVAL_VIEW = "render-lab-request-approval-view";
    public static final String ADD_USER = "add-user";
    public static final String REMOVE_USER = "remove-user";
    public static final String ADD_INSURANCE_COMPANY = "add-insurance-company";
    public static final String CREATE_PAYMENT = "create-payment";
    public static final String ADD_ROOM = "add-room";
    public static final String UPDATE_ROOM = "update-room";
    public static final String MARK_LAB_REQUEST_AS_COMPLETED = "mark-lab-request-as-completed";
    public static final String UNASSIGN_LAB_REQUEST = "unassign-lab-request";

    /* Medical Manager */
    public static final String RENDER_MEDICAL_MANAGER_DEPARTMENT_VIEW = "render-medical-manager-department-view";
    public static final String RENDER_STATISTICS_VIEW = "render-statistics-view";
    public static final String RENDER_SHIFT_ROSTER_VIEW = "render-shift-roster-view";

    /* Doctor */
    public static final String RENDER_DIGITAL_PRESCRIPTION_VIEW = "render-digital-prescription-view";
    public static final String RENDER_LAB_REQUEST_VIEW = "render-lab-request-view";
    public static final String RENDER_LOG_VITAL_SIGNS_VIEW = "render-log-vital-signs-view";
    public static final String RENDER_PATIENT_MEDICAL_RECORD_VIEW = "render-patient-medical-record-view";

    /* Patient */
    public static final String RENDER_PATIENT_HOME_VIEW = "render-patient-home-view";
    public static final String RENDER_PATIENT_APPOINTMENT_VIEW = "render-patient-appointment-view";
    public static final String RENDER_PATIENT_FEEDBACK_VIEW = "render-patient-feedback-view";
    public static final String RENDER_PATIENT_PAYMENT_VIEW = "render-patient-payment-view";
    public static final String RENDER_PATIENT_MEDICINE_RECORD_VIEW = "render-patient-medicine-record-view";

    public static boolean validateAction(String receivedAction, String targetAction) {
        return receivedAction.equals(targetAction);
    }
}
