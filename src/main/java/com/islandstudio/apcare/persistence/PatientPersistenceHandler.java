package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.constant.BloodType;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Patient;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.result.PatientResult;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.File;
import java.util.List;
import java.util.Objects;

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
                BloodType.UNKNOWN,
                null,
                userId,
                false
        );

        save(patient, false);

        return patient;
    }

    public synchronized PatientResult.UpdatePatientResult updatePatient(Patient patient) {
        if (getById(patient.getPatientId()) == null) {
            return new PatientResult.UpdatePatientResult.PatientNotFound(patient.getPatientId());
        }

        try {
            save(patient, true);
        } catch (Exception e) {
            return new PatientResult.UpdatePatientResult.Error("Error occurred while updating the patient: " + e.getMessage());
        }

        return new PatientResult.UpdatePatientResult.Success(patient);
    }

    public synchronized PatientResult.DeletePatientResult deletePatientByUserId(String userId) {
        Patient patient = getPatientByUserId(userId);

        if (patient == null) {
            return new PatientResult.DeletePatientResult.PatientNotFound(userId);
        }

        patient.setDeleted(true);

        try {
            save(patient, true);
        } catch (Exception e) {
            return new PatientResult.DeletePatientResult.Error("Error occurred while deleting the patient: " + e.getMessage());
        }

        return new PatientResult.DeletePatientResult.Success(patient.getPatientId());
    }

    public synchronized Patient getPatientByUserId(String userId) {
        return getAll().stream()
                .filter(patient -> patient.getUserId().equals(userId) && !patient.isDeleted())
                .findFirst()
                .map(patient -> {
                    User user = AppContext.getContext().getUserPersistenceHandler().getById(patient.getUserId());

                    if (user == null) return null;

                    return new Patient(patient, user);
                })
                .orElse(null);
    }

    @Override
    public synchronized Patient getById(String id) {
        Patient patient = super.getById(id);

        if (patient == null || patient.isDeleted()) return null;

        User user = AppContext.getContext().getUserPersistenceHandler().getById(patient.getUserId());

        if (user == null) return null;

        return new Patient(patient, user);
    }

    public synchronized List<Patient> getAllWithUserDetail() {
        List<Patient> allPatients = getAll();
        List<User> allUsers = AppContext.getContext().getUserPersistenceHandler().getAll();

        return allPatients.stream()
                .map(patient -> {
                    User user = allUsers.stream()
                            .filter(u -> u.getUserId().equals(patient.getUserId()))
                            .findFirst()
                            .orElse(null);

                    if (user == null) return null;

                    return new Patient(patient, user);
                })
                .filter(Objects::nonNull)
                .toList();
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
                getValueFromString(dataRow[2], null, BloodType::fromString),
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
