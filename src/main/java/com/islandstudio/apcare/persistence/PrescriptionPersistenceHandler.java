/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.entity.domain.Prescription;
import com.islandstudio.apcare.utils.DataUtil;
import java.io.File;
import java.time.LocalDate;

/**
 * Handles Prescription records in a text file.
 */
public final class PrescriptionPersistenceHandler extends BasePersistenceHandler<Prescription>
{
    public PrescriptionPersistenceHandler(File persistenceFile)
    {
        super(persistenceFile);
    }

    @Override
    protected String getId(Prescription entity)
    {
        return entity.getPrescriptionId();
    }

    @Override
    protected int getDataColumnLength()
    {
        return 6;
    }

    @Override
    protected Prescription fromDataRow(String[] dataRow)
    {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength()))
        {
            return null;
        }

        Prescription prescription = new Prescription(
                getValueFromString(dataRow[0]), // prescriptionId
                getValueFromString(dataRow[1], null, LocalDate::parse), // issueDate
                getValueFromString(dataRow[2]), // recordId
                getValueFromString(dataRow[3]), // patientId
                getValueFromString(dataRow[4]) // doctorId
        );
        prescription.setDeleted(getValueFromString(dataRow[5], false, Boolean::parseBoolean)); // isDeleted

        return prescription;
    }

    @Override
    protected String toDataRow(Prescription entity)
    {
        return constructDataRow(
                getValueAsString(entity.getPrescriptionId()),
                getValueAsString(entity.getIssueDate()),
                getValueAsString(entity.getRecordId()),
                getValueAsString(entity.getPatientId()),
                getValueAsString(entity.getDoctorId()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(Prescription entity)
    {
    }
}
