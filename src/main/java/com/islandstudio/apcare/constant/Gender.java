package com.islandstudio.apcare.constant;

public enum Gender {
    MALE,
    FEMALE,
    PREFER_NOT_TO_SAY;

    @Override
    public String toString() {
        return this.name()
                .toLowerCase()
                .replace('_', ' ')
                .transform(s -> Character.toUpperCase(s.charAt(0)) + s.substring(1));
    }

    public static Gender fromString(String gender) {
        if (gender == null || gender.isEmpty()) {
            return null;
        }

        try {
            return Gender.valueOf(gender.toUpperCase().replace(' ', '_'));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
