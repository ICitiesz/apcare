package com.islandstudio.apcare.constant;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum LabRequestPriority {
    LOW,
    NORMAL,
    HIGH;

    @Override
    public String toString() {
        return Arrays.stream(this.name()
                        .toLowerCase()
                        .split("_"))
                .map(s -> Character.toUpperCase(s.charAt(0)) + s.substring(1))
                .collect(Collectors.joining(" "));
    }

    public static LabRequestPriority fromString(String labRequestPriority) {
        if (labRequestPriority == null || labRequestPriority.isEmpty()) return null;

        try {
            return LabRequestPriority.valueOf(labRequestPriority.toUpperCase().replace(' ', '_'));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
