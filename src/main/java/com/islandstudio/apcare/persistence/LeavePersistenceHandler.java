/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.entity.domain.Leave;
import com.islandstudio.apcare.utils.DataUtil;
import java.io.File;
import java.time.LocalDate;

/**
 * Handles Leave records in a text file.
 */
public final class LeavePersistenceHandler extends BasePersistenceHandler<Leave>
{
    public LeavePersistenceHandler(File persistenceFile)
    {
        super(persistenceFile);
    }

    @Override
    protected String getId(Leave entity)
    {
        return entity.getLeaveId();
    }

    @Override
    protected int getDataColumnLength()
    {
        return 9;
    }

    @Override
    protected Leave fromDataRow(String[] dataRow)
    {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength()))
        {
            return null;
        }

        Leave leave = new Leave(
                getValueFromString(dataRow[0]), // leaveId
                getValueFromString(dataRow[1], null, LocalDate::parse), // startDate
                getValueFromString(dataRow[2], null, LocalDate::parse), // endDate
                getValueFromString(dataRow[3]), // leaveType
                getValueFromString(dataRow[4]), // leaveReason
                getValueFromString(dataRow[5]), // leaveStatus
                getValueFromString(dataRow[6]), // medicalManagerId
                getValueFromString(dataRow[7]) // doctorId
        );
        leave.setDeleted(getValueFromString(dataRow[8], false, Boolean::parseBoolean)); // isDeleted

        return leave;
    }

    @Override
    protected String toDataRow(Leave entity)
    {
        return constructDataRow(
                getValueAsString(entity.getLeaveId()),
                getValueAsString(entity.getStartDate()),
                getValueAsString(entity.getEndDate()),
                getValueAsString(entity.getLeaveType()),
                getValueAsString(entity.getLeaveReason()),
                getValueAsString(entity.getLeaveStatus()),
                getValueAsString(entity.getMedicalManagerId()),
                getValueAsString(entity.getDoctorId()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(Leave entity)
    {
    }
}
