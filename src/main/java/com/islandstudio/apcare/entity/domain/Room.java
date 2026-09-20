package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.RoomStatus;
import com.islandstudio.apcare.persistence.SoftDeletable;

import java.util.ArrayList;

public class Room implements SoftDeletable {
    private final String roomId;
    private String roomType;
    private RoomStatus roomStatus;
    private ArrayList<String> equipments;

    private boolean isDeleted;

    public Room(String roomId, String roomType, RoomStatus roomStatus, ArrayList<String> equipments, boolean isDeleted) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.roomStatus = roomStatus;
        this.equipments = equipments;
        this.isDeleted = isDeleted;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public RoomStatus getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(RoomStatus roomStatus) {
        this.roomStatus = roomStatus;
    }

    public ArrayList<String> getEquipments() {
        return equipments;
    }

    public void setEquipments(ArrayList<String> equipments) {
        this.equipments = equipments;
    }

    @Override
    public boolean isDeleted() {
        return isDeleted;
    }

    @Override
    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }
}
