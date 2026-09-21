package com.islandstudio.apcare.constant;

public enum RoomStatus {
    AVAILABLE,
    OCCUPIED,
    MAINTENANCE;

    @Override
    public String toString() {
        return this.name().toLowerCase().transform(s ->
                s.replace(s.charAt(0), Character.toUpperCase(s.charAt(0)))
        );
    }
}
