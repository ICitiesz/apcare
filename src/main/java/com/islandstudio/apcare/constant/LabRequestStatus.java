package com.islandstudio.apcare.constant;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum LabRequestStatus {
    PENDING,
    APPROVED,
    REJECTED,
    COMPLETED;

    @Override
    public String toString() {
        return Arrays.stream(this.name()
                        .toLowerCase()
                        .split("_"))
                .map(s -> Character.toUpperCase(s.charAt(0)) + s.substring(1))
                .collect(Collectors.joining(" "));
    }

    public static LabRequestStatus fromString(String labRequestStatus) {
        if (labRequestStatus == null || labRequestStatus.isEmpty()) return null;

        try {
            return LabRequestStatus.valueOf(labRequestStatus.toUpperCase().replace(' ', '_'));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
