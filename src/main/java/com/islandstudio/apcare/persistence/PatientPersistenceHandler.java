package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.constant.BloodType;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Patient;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.File;

public final class PatientPersistenceHandler extends BasePersistenceHandler<Patient> {
    public PatientPersistenceHandler(File persistenceFile) {
        super(persistenceFile);
    }

    public synchronized Patient createPatient(String userId, String emergencyContactNum) {
        boolean isPatientExistByUserId = getAll().stream()
                .anyMatch(patient -> patient.getUserId().equals(userId));

        if (isPatientExistByUserId) {
            throw new IllegalArgumentException("Patient already exist with the given user id!");
        }

        String patientId = AppContext.getContext().getIdCounterManager().getNextSequencePatientId();

        Patient patient = new Patient(
                patientId,
                emergencyContactNum,
                null,
                null,
                userId,
                false
        );

        save(patient, false);

        return patient;
    }

    public synchronized Patient getPatientByUserId(String userId) {
        return getAll().stream()
                .filter(patient -> patient.getUserId().equals(userId))
                .findFirst()
                .orElse(null);
    }

    @Override
    protected String getId(Patient entity) {
        return entity.getPatientId();
    }

    @Override
    protected int getDataColumnLength() {
        return 6;
    }

    @Override
    protected Patient fromDataRow(String[] dataRow) {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return null;

        return new Patient(
                getValueFromString(dataRow[0]),
                getValueFromString(dataRow[1]),
                getValueFromString(dataRow[2], null, BloodType::valueOf),
                getValueFromString(dataRow[3]),
                getValueFromString(dataRow[4]),
                getValueFromString(dataRow[5], false, Boolean::parseBoolean)
        );
    }

    @Override
    protected String toDataRow(Patient entity) {
        return constructDataRow(
                getValueAsString(entity.getPatientId()),
                getValueAsString(entity.getEmergencyContact()),
                getValueAsString(entity.getBloodType()),
                getValueAsString(entity.getInsuranceCompany()),
                getValueAsString(entity.getUserId()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(Patient entity) {

    }
}
