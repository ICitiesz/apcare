package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.constant.AppointmentStatus;
import com.islandstudio.apcare.entity.data.AppointmentData;
import com.islandstudio.apcare.utils.DataUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public final class AppointmentPersistenceHandler
{
    private final File persistenceFile;

    public AppointmentPersistenceHandler(File persistenceFile)
    {
        this.persistenceFile = persistenceFile;
    }

    public synchronized List<AppointmentData> getAll()
    {
        List<AppointmentData> appointments = new ArrayList<>();
        AppointmentData.DataEntityConfig config = new AppointmentData.DataEntityConfig();

        try (BufferedReader reader = new BufferedReader(new FileReader(persistenceFile)))
        {
            reader.lines().map(DataUtil::splitDataColumn).map(config::toDataEntity)
                    .filter(java.util.Optional::isPresent).map(java.util.Optional::get)
                    .forEach(appointments::add);
        }
        catch (IOException exception)
        {
            throw new IllegalStateException("Unable to read appointments", exception);
        }
        return appointments;
    }

    public synchronized boolean updateStatus(String appointmentId, AppointmentStatus status)
    {
        try
        {
            List<String> rows = Files.readAllLines(persistenceFile.toPath(), StandardCharsets.UTF_8);
            boolean updated = false;

            for (int index = 0; index < rows.size(); index++)
            {
                String[] columns = DataUtil.splitDataColumn(rows.get(index));
                if (columns.length == 5 && appointmentId.equals(columns[0]))
                {
                    columns[2] = status.name();
                    rows.set(index, String.join(DataUtil.DATA_DELIMITER, columns));
                    updated = true;
                    break;
                }
            }

            if (updated)
            {
                Files.write(persistenceFile.toPath(), rows, StandardCharsets.UTF_8);
            }
            return updated;
        }
        catch (IOException exception)
        {
            throw new IllegalStateException("Unable to update appointment status", exception);
        }
    }
}
