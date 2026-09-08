package com.islandstudio.apcare.repository;

import com.islandstudio.apcare.entity.data.DoctorData;

import java.util.Optional;

public interface DoctorRepository extends BaseRepository<DoctorData> {
    Optional<DoctorData> findOneByDoctorId(String doctorId);
    Optional<DoctorData> findOneByUserId(String userId);
}
