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
        return Arrays.stream(this.name()
                        .toLowerCase()
                        .split("_"))
                .map(s -> Character.toUpperCase(s.charAt(0)) + s.substring(1))
                .collect(Collectors.joining(" "));
    }

    public static Role fromString(String role) {
        if (role == null || role.isEmpty()) {
            return null;
        }

        try {
            return Role.valueOf(role.toUpperCase().replace(' ', '_'));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
