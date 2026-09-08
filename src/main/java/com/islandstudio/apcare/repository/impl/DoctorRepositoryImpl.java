package com.islandstudio.apcare.repository.impl;

import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;
import com.islandstudio.apcare.entity.data.DoctorData;
import com.islandstudio.apcare.repository.DoctorRepository;

import java.io.File;
import java.util.Optional;

public final class DoctorRepositoryImpl extends BaseRepositoryImpl<DoctorData> implements DoctorRepository {
    public DoctorRepositoryImpl(File persistenceFile, BaseDataEntityConfiguration<DoctorData> dataEntityConfiguration) {
        super(persistenceFile, dataEntityConfiguration);
    }

    @Override
    public Optional<DoctorData> findOneByDoctorId(String doctorId) {
        return Optional.empty();
    }

    @Override
    public Optional<DoctorData> findOneByUserId(String userId) {
        return Optional.empty();
    }
}
