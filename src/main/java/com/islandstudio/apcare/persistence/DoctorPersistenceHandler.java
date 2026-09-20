package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.File;

public final class DoctorPersistenceHandler extends BasePersistenceHandler<Doctor> {
    public DoctorPersistenceHandler(File persistenceFile) {
        super(persistenceFile);
    }

    public synchronized Doctor createDoctor(String userId,  String specialization, double baseConsultationRate, String qualification) {
        boolean isDoctorExistByUserId = getAll().stream()
                .anyMatch(doctor -> doctor.getUserId().equals(userId));

        if (isDoctorExistByUserId) {
            throw new IllegalArgumentException("Doctor already exist with the given user id!");
        }

        String doctorId = AppContext.getContext().getIdCounterManager().getNextSequenceDoctorId();

        Doctor doctor = new Doctor(
                doctorId,
                specialization,
                baseConsultationRate,
                qualification,
                userId,
                false
        );

        save(doctor, false);

        return doctor;
    }

    public synchronized Doctor getDoctorByUserId(String userId) {
        return getAll().stream()
                .filter(doctor -> doctor.getUserId().equals(userId))
                .findFirst()
                .orElse(null);
    }

    @Override
    protected String getId(Doctor entity) {
        return entity.getDoctorId();
    }

    @Override
    protected int getDataColumnLength() {
        return 6;
    }

    @Override
    protected Doctor fromDataRow(String[] dataRow) {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return null;

        return new Doctor(
                getValueFromString(dataRow[0]), // doctorId
                getValueFromString(dataRow[1]), // specialization
                getValueFromString(dataRow[2], 0.0, Double::parseDouble), // baseConsultantRate
                getValueFromString(dataRow[3]), // qualification
                getValueFromString(dataRow[4]), // userId
                getValueFromString(dataRow[5], false, Boolean::parseBoolean)
        );
    }

    @Override
    protected String toDataRow(Doctor entity) {
        return constructDataRow(
                getValueAsString(entity.getDoctorId()),
                getValueAsString(entity.getSpecialization()),
                getValueAsString(entity.getBaseConsultationRate()),
                getValueAsString(entity.getQualification()),
                getValueAsString(entity.getUserId()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(Doctor entity) {

    }
}
