package com.islandstudio.apcare.constant;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum Role {
    ADMIN,
    MEDICAL_MANAGER,
    DOCTOR,
    PATIENT;

    @Override
    public String toString() {
        return Arrays.stream(this.name().toLowerCase()
                .split("_"))
                .map(s -> s.replace(s.charAt(0), Character.toUpperCase(s.charAt(0))))
                .collect(Collectors.joining(" "));
    }
}
