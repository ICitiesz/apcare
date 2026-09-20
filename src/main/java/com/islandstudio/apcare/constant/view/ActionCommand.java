package com.islandstudio.apcare.constant.view;

public final class ActionCommand {
    public static final String TOGGLE_NAV_DRAWER = "toggle-nav-drawer";
    public static final String LOGIN_AS_PATIENT = "login-as-patient";
    public static final String LOGIN_AS_STAFF = "login-as-staff";
    public static final String REGISTER_AS_PATIENT = "register-as-patient";
    public static final String LOGOUT = "logout";

    /* Admin */
    public static final String RENDER_ADMIN_HOME_VIEW = "render-admin-home-view";
    public static final String RENDER_USER_MANAGEMENT_VIEW = "render-user-management-view";
    public static final String RENDER_DOCTOR_MANAGEMENT_VIEW = "render-doctor-management-view";
    public static final String RENDER_MEDICAL_MANAGER_MANAGEMENT_VIEW = "render-medical-manager-management-view";
    public static final String RENDER_PATIENT_MANAGEMENT_VIEW = "render-patient-management-view";
    public static final String ADD_USER = "add-user";

    /* Medical Manager */
    public static final String RENDER_MEDICAL_MANAGER_DEPARTMENT_VIEW = "render-medical-manager-department-view";
    public static final String RENDER_STATISTICS_VIEW = "render-statistics-view";
    public static final String RENDER_SHIFT_ROSTER_VIEW = "render-shift-roster-view";

    public static boolean validateAction(String receivedAction, String targetAction) {
        return receivedAction.equals(targetAction);
    }
}
