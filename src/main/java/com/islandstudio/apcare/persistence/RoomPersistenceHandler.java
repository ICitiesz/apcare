package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.constant.RoomStatus;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Room;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

public final class RoomPersistenceHandler extends BasePersistenceHandler<Room> {
    public RoomPersistenceHandler(File persistenceFile) {
        super(persistenceFile);
    }

    public synchronized Room createRoom(String roomType, RoomStatus roomStatus, ArrayList<String> equipments) {
        String roomId = AppContext.getContext().getIdCounterManager().getNextSequenceRoomId();

        Room room = new Room(
                roomId,
                roomType,
                roomStatus,
                equipments,
                false
        );

        save(room, false);

        return room;
    }

    @Override
    protected String getId(Room entity) {
        return entity.getRoomId();
    }

    @Override
    protected int getDataColumnLength() {
        return 5;
    }

    @Override
    protected Room fromDataRow(String[] dataRow) {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return null;

        return new Room(
                getValueFromString(dataRow[0]), // roomId
                getValueFromString(dataRow[1]), // roomType
                getValueFromString(dataRow[2], null, (value) -> RoomStatus.valueOf(value.toUpperCase())), // roomStatus
                getValueFromString(dataRow[3], new ArrayList<>(), (value) -> Arrays.stream(value.split("\\|")).collect(Collectors.toCollection(ArrayList::new))), // equipments
                getValueFromString(dataRow[4], false, Boolean::parseBoolean) // isDeleted
        );
    }

    @Override
    protected String toDataRow(Room entity) {
        return constructDataRow(
                getValueAsString(entity.getRoomId()),
                getValueAsString(entity.getRoomType()),
                getValueAsString(entity.getRoomStatus()),
                getValueAsString(String.join("|", entity.getEquipments())),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(Room entity) {
    }
}
