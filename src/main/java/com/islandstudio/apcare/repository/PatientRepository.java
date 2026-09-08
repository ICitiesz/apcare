package com.islandstudio.apcare.repository;

import com.islandstudio.apcare.entity.data.PatientData;

import java.util.Optional;

public interface PatientRepository extends BaseRepository<PatientData> {
    Optional<PatientData> findOneByPatientId(String patientId);
    Optional<PatientData> findOneByUserId(String userId);
    Optional<PatientData> createPatient();
}
