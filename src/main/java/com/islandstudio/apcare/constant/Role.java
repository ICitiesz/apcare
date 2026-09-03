package com.islandstudio.apcare.constant;

public enum Role {
    ADMIN,
    MEDICAL_MANAGER,
    DOCTOR,
    PATIENT;


    @Override
    public String toString() {
        return this.name().toLowerCase().transform((s -> s.replace(s.charAt(0), Character.toUpperCase(s.charAt(0)))));
    }
}
