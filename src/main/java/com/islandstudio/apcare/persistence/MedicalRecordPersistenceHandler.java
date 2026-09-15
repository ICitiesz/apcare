/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.entity.domain.MedicalRecord;
import com.islandstudio.apcare.utils.DataUtil;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;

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
        return 10;
    }

    @Override
    protected MedicalRecord fromDataRow(String[] dataRow)
    {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength()))
        {
            return null;
        }

        MedicalRecord medicalRecord = new MedicalRecord(
                getValueFromString(dataRow[0]), // recordId
                getValueFromString(dataRow[1], null, LocalDate::parse), // recordDate
                getValueFromString(dataRow[2], null, LocalTime::parse), // recordTime
                getValueFromString(dataRow[3]), // vitalSigns
                getValueFromString(dataRow[4]), // diagnosis
                getValueFromString(dataRow[5]), // consultationNotes
                getValueFromString(dataRow[6]), // appointmentId
                getValueFromString(dataRow[7]), // patientId
                getValueFromString(dataRow[8]) // doctorId
        );
        medicalRecord.setDeleted(getValueFromString(dataRow[9], false, Boolean::parseBoolean)); // isDeleted

        return medicalRecord;
    }

    @Override
    protected String toDataRow(MedicalRecord entity)
    {
        return constructDataRow(
                getValueAsString(entity.getRecordId()),
                getValueAsString(entity.getRecordDate()),
                getValueAsString(entity.getRecordTime()),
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
