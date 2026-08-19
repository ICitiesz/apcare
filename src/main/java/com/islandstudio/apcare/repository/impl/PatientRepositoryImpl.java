package com.islandstudio.apcare.repository.impl;

import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;
import com.islandstudio.apcare.entity.data.PatientData;
import com.islandstudio.apcare.repository.PatientRepository;

import java.io.File;
import java.util.Optional;

public final class PatientRepositoryImpl extends BaseRepositoryImpl<PatientData> implements PatientRepository {
    public PatientRepositoryImpl(File persistenceFile, BaseDataEntityConfiguration<PatientData> dataEntityConfiguration) {
        super(persistenceFile, dataEntityConfiguration);
    }

    public Optional<PatientData> createPatient() {
        return Optional.empty();
    }

    public Optional<PatientData> findOneByPatientId(String patientId) {
        return this.findBy(patientData -> patientData.getPatientId().equals(patientId));
    }
}
