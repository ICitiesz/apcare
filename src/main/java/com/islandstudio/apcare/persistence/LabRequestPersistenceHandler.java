/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.entity.domain.LabRequest;
import com.islandstudio.apcare.utils.DataUtil;
import java.io.File;
import java.time.LocalDate;

/**
 * Handles LabRequest records in a text file.
 */
public final class LabRequestPersistenceHandler extends BasePersistenceHandler<LabRequest>
{
    public LabRequestPersistenceHandler(File persistenceFile)
    {
        super(persistenceFile);
    }

    @Override
    protected String getId(LabRequest entity)
    {
        return entity.getRequestId();
    }

    @Override
    protected int getDataColumnLength()
    {
        return 11;
    }

    @Override
    protected LabRequest fromDataRow(String[] dataRow)
    {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength()))
        {
            return null;
        }

        LabRequest labRequest = new LabRequest(
                getValueFromString(dataRow[0]), // requestId
                getValueFromString(dataRow[1], null, LocalDate::parse), // requestDate
                getValueFromString(dataRow[2]), // priority
                getValueFromString(dataRow[3]), // reason
                getValueFromString(dataRow[4]), // requestStatus
                getValueFromString(dataRow[5]), // patientId
                getValueFromString(dataRow[6]), // doctorId
                getValueFromString(dataRow[7]), // testTypeId
                getValueFromString(dataRow[8]), // recordId
                getValueFromString(dataRow[9]) // roomId
        );
        labRequest.setDeleted(getValueFromString(dataRow[10], false, Boolean::parseBoolean)); // isDeleted

        return labRequest;
    }

    @Override
    protected String toDataRow(LabRequest entity)
    {
        return constructDataRow(
                getValueAsString(entity.getRequestId()),
                getValueAsString(entity.getRequestDate()),
                getValueAsString(entity.getPriority()),
                getValueAsString(entity.getReason()),
                getValueAsString(entity.getRequestStatus()),
                getValueAsString(entity.getPatientId()),
                getValueAsString(entity.getDoctorId()),
                getValueAsString(entity.getTestTypeId()),
                getValueAsString(entity.getRecordId()),
                getValueAsString(entity.getRoomId()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(LabRequest entity)
    {
        if (entity.getRecordId() == null || entity.getRecordId().isBlank())
        {
            throw new IllegalArgumentException("A lab request must have a Record ID.");
        }

        boolean anotherRequestForRecord = getAll().stream()
                .filter(request -> !request.getRequestId().equals(entity.getRequestId()))
                .anyMatch(request -> entity.getRecordId().equals(request.getRecordId()));
        if (anotherRequestForRecord)
        {
            throw new IllegalArgumentException(
                    "Record ID " + entity.getRecordId() + " already has a lab request.");
        }
    }
}
