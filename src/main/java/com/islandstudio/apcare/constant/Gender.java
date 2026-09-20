package com.islandstudio.apcare.constant;

public enum Gender {
    MALE,
    FEMALE,
    PREFER_NOT_TO_SAY;

    @Override
    public String toString() {
        return this.name().toLowerCase().transform(s ->
                s.replace(s.charAt(0), Character.toUpperCase(s.charAt(0)))
        ).replace('_', ' ');
    }

    public static Gender fromString(String gender) {
        if (gender == null) {
            return null;
        }

        return Gender.valueOf(gender.toUpperCase().replace(' ', '_'));
    }
}
