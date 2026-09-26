package com.islandstudio.apcare.constant;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum AppointmentStatus {
    PENDING_APPROVAL,
    APPROVED,
    REJECTED,
    COMPLETED,
    CANCELLED;

    @Override
    public String toString() {
        return Arrays.stream(this.name()
                        .toLowerCase()
                        .split("_"))
                .map(s -> Character.toUpperCase(s.charAt(0)) + s.substring(1))
                .collect(Collectors.joining(" "));
    }

    public static AppointmentStatus fromString(String appointmentStatus) {
        if (appointmentStatus == null || appointmentStatus.isEmpty()) {
            return null;
        }

        try {
            return AppointmentStatus.valueOf(appointmentStatus.toUpperCase().replace(' ', '_'));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
