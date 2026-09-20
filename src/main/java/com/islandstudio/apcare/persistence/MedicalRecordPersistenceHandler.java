/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.entity.domain.MedicalRecord;
import java.io.File;
import java.time.LocalDate;

/**
 * Handles MedicalRecord records in a text file.
 */
public final class MedicalRecordPersistenceHandler extends BasePersistenceHandler<MedicalRecord>
{
    public MedicalRecordPersistenceHandler(File persistenceFile)
    {
        super(persistenceFile);
    }

    @Override
    protected String getId(MedicalRecord entity)
    {
        return entity.getRecordId();
    }

    @Override
    protected int getDataColumnLength()
    {
        return 9;
    }

    @Override
    protected MedicalRecord fromDataRow(String[] dataRow)
    {
        if (dataRow.length != getDataColumnLength())
        {
            return null;
        }

        MedicalRecord medicalRecord = new MedicalRecord(
                getValueFromString(dataRow[0]), // recordId
                getValueFromString(dataRow[1], null, LocalDate::parse), // recordDate
                getValueFromString(dataRow[2]), // vitalSigns
                getValueFromString(dataRow[3]), // diagnosis
                getValueFromString(dataRow[4]), // consultationNotes
                getValueFromString(dataRow[5]), // appointmentId
                getValueFromString(dataRow[6]), // patientId
                getValueFromString(dataRow[7]) // doctorId
        );
        medicalRecord.setDeleted(getValueFromString(dataRow[8], false, Boolean::parseBoolean)); // isDeleted

        return medicalRecord;
    }

    @Override
    protected String toDataRow(MedicalRecord entity)
    {
        return constructDataRow(
                getValueAsString(entity.getRecordId()),
                getValueAsString(entity.getRecordDate()),
                getValueAsString(entity.getVitalSigns()),
                getValueAsString(entity.getDiagnosis()),
                getValueAsString(entity.getConsultationNotes()),
                getValueAsString(entity.getAppointmentId()),
                getValueAsString(entity.getPatientId()),
                getValueAsString(entity.getDoctorId()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(MedicalRecord entity)
    {
    }
}
