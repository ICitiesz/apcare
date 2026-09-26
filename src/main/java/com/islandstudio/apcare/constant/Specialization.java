package com.islandstudio.apcare.constant;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum Specialization {
    CARDIOLOGY,
    GENERAL_MEDICINE,
    DERMATOLOGY,
    ENDOCRINOLOGY,
    GASTROENTEROLOGY,
    NEUROLOGY,
    ONCOLOGY,
    HEMATOLOGY,
    OPHTHALMOLOGY,
    PODIATRY,
    RADIOLOGY;

    @Override
    public String toString() {
        return Arrays.stream(this.name()
                .toLowerCase()
                .split("_"))
                .map(s -> Character.toUpperCase(s.charAt(0)) + s.substring(1))
                .collect(Collectors.joining(" "));
    }

    public static Specialization fromString(String specialization) {
        if (specialization == null || specialization.isEmpty()) return null;

        try {
            return Specialization.valueOf(specialization.toUpperCase().replace(' ', '_'));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
