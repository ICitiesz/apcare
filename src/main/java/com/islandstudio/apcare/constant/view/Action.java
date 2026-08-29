package com.islandstudio.apcare.constant.view;

public final class Action {
    public static final String TOGGLE_NAV_DRAWER = "toggle-nav-drawer";
    public static final String LOGIN_AS_PATIENT = "login-as-patient";
    public static final String LOGIN_AS_STAFF = "login-as-staff";
    public static final String RENDER_USER_MANAGEMENT_VIEW = "render-user-management-view";

    public static boolean validateAction(String receivedAction, String targetAction) {
        return receivedAction.equals(targetAction);
    }
}
