package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.constant.Specialization;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.result.DoctorResult;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.File;
import java.util.List;
import java.util.Objects;

public final class DoctorPersistenceHandler extends BasePersistenceHandler<Doctor> {
    public DoctorPersistenceHandler(File persistenceFile) {
        super(persistenceFile);
    }

    public synchronized Doctor createDoctor(String userId, Specialization specialization, double baseConsultationRate, String qualification) {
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
                null,
                null,
                userId,
                false
        );

        save(doctor, false);

        return doctor;
    }

    public synchronized DoctorResult.DeleteDoctorResult deleteDoctorByUserId(String userId) {
        Doctor doctor = getDoctorByUserId(userId);

        if (doctor == null) {
            return new DoctorResult.DeleteDoctorResult.DoctorNotFound("Doctor not found with the given user id!");
        }

        doctor.setDeleted(true);

        try {
            save(doctor, false);
        }
        catch (Exception e) {
            return new DoctorResult.DeleteDoctorResult.Error("Error occurred while deleting the doctor: " + e.getMessage());
        }

        return new DoctorResult.DeleteDoctorResult.Success(doctor.getDoctorId());
    }

    public synchronized Doctor updateDoctorForDepartment(Doctor doctor,
            String departmentId) {
        Doctor d = new Doctor(
                doctor,
                departmentId
        );

        save(d, true);

        return d;
    }

    public synchronized DoctorResult.UpdateDoctorResult updateDoctor(Doctor doctor) {
        if (getById(doctor.getDoctorId()) == null) {
            return new DoctorResult.UpdateDoctorResult.DoctorNotFound(doctor.getDoctorId());
        }

        try {
            save(doctor, true);
        } catch (Exception e) {
            return new DoctorResult.UpdateDoctorResult.Error("Error occurred while updating the doctor: " + e.getMessage());
        }

        return new DoctorResult.UpdateDoctorResult.Success(doctor);
    }

    public synchronized String getIdByName(String name) {
        return getAllWithUserDetail().stream()
                .filter(doctor -> doctor.getFullName().equals(name))
                .findAny()
                .toString();
    }

    public synchronized Doctor getDoctorByUserId(String userId) {
        return getAllWithUserDetail().stream()
                .filter(doctor -> doctor.getUserId().equals(userId))
                .findFirst()
                .orElse(null);
    }

    @Override
    public synchronized Doctor getById(String id) {
        return getAllWithUserDetail().stream()
                .filter(entity -> getId(entity).equals(id) && !entity.isDeleted())
                .findFirst()
                .orElse(null);
    }

    public synchronized List<Doctor> getAllWithUserDetail() {
        List<Doctor> allDoctors = getAll();
        List<User> allUsers = AppContext.getContext().getUserPersistenceHandler().getAll();

        return allDoctors.stream()
                .map(doctor -> {
                    User user = allUsers.stream()
                            .filter(u -> u.getUserId().equals(doctor.getUserId()))
                            .findFirst()
                            .orElse(null);

                    if (user == null) return null;

                    return new Doctor(doctor, user);
                })
                .filter(Objects::nonNull)
                .toList();
    }

    public List<Doctor> getDoctorByMedicalManagerId(String medicalManagerId) {
        return getAllWithUserDetail().stream()
                .filter(doctor -> doctor.getMedicalManagerId() != null && doctor.getMedicalManagerId().equals(medicalManagerId) && doctor.isDeleted() == false)
                .toList();
    }

    public List<Doctor> getDoctorWithoutDepartment(String medicalManagerId){
        return getAllWithUserDetail().stream()
                .filter(doctor -> doctor.getMedicalManagerId() != null && doctor.getMedicalManagerId().equals(medicalManagerId))
                .filter(doctor -> doctor.getDepartmentId() == null && doctor.isDeleted() == false)
                .toList();
    }

    public synchronized List<Doctor> getDoctorsByDepartmentId(String departmentId){
        return getAllWithUserDetail().stream()
                .filter(doctor -> doctor.getDepartmentId() != null && doctor.getDepartmentId().equals(departmentId) && doctor.isDeleted() == false)
                .toList();
    }

    @Override
    protected String getId(Doctor entity) {
        return entity.getDoctorId();
    }

    @Override
    protected int getDataColumnLength() {
        return 8;
    }

    @Override
    protected Doctor fromDataRow(String[] dataRow) {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return null;

        return new Doctor(
                getValueFromString(dataRow[0]), // doctorId
                getValueFromString(dataRow[1], null, Specialization::fromString), // specialization
                getValueFromString(dataRow[2], 0.0, Double::parseDouble), // baseConsultantRate
                getValueFromString(dataRow[3]), // qualification
                getValueFromString(dataRow[4]), // departmentId
                getValueFromString(dataRow[5]), // medicalManagerId
                getValueFromString(dataRow[6]), // userId
                getValueFromString(dataRow[7], false, Boolean::parseBoolean)
        );
    }

    @Override
    protected String toDataRow(Doctor entity) {
        return constructDataRow(
                getValueAsString(entity.getDoctorId()),
                getValueAsString(entity.getSpecialization()),
                getValueAsString(entity.getBaseConsultationRate()),
                getValueAsString(entity.getQualification()),
                getValueAsString(entity.getDepartmentId()),
                getValueAsString(entity.getMedicalManagerId()),
                getValueAsString(entity.getUserId()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(Doctor entity) {

    }
}
