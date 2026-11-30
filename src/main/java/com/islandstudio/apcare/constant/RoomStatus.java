package com.islandstudio.apcare.constant;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum RoomStatus {
    AVAILABLE,
    OCCUPIED,
    MAINTENANCE;

    @Override
    public String toString() {
        return Arrays.stream(this.name()
                        .toLowerCase()
                        .split("_"))
                .map(s -> Character.toUpperCase(s.charAt(0)) + s.substring(1))
                .collect(Collectors.joining(" "));
    }

    public static RoomStatus fromString(String roomStatus) {
        if (roomStatus == null || roomStatus.isEmpty()) {
            return null;
        }

        try {
            return RoomStatus.valueOf(roomStatus.toUpperCase().replace(' ', '_'));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
