package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.Room;

public interface RoomResult {
    sealed interface CreateRoomResult {
        record Success(Room room) implements CreateRoomResult {}
        record RoomAlreadyExists() implements CreateRoomResult {}
        record Error(String message) implements CreateRoomResult {}
    }

    sealed interface UpdateRoomResult {
        record Success(Room room) implements UpdateRoomResult {}
        record RoomNotFound(String roomId) implements UpdateRoomResult {}
        record Error(String message) implements UpdateRoomResult {}
    }
}
