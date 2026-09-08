package com.islandstudio.apcare.service;

import com.islandstudio.apcare.entity.DataEntityJoiner;
import com.islandstudio.apcare.entity.data.DoctorData;
import com.islandstudio.apcare.entity.data.UserData;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.repository.DoctorRepository;
import com.islandstudio.apcare.repository.UserRepository;
import com.islandstudio.apcare.result.DoctorResult;

import java.util.Optional;

public final class DoctorService {
    /* Repository */
    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;

    /* Service */
    private final IdCounterService idCounterService;

    public DoctorService(DoctorRepository doctorRepository, UserRepository userRepository, IdCounterService idCounterService) {
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
        this.idCounterService = idCounterService;
    }

    public DoctorResult.CreateDoctorResult createDoctor(String userId, String specialization, double baseConsultationRate, String qualification) {
        boolean isDoctorExistByUserId = doctorRepository.isExistBy(doctorData -> doctorData.getUserId().toLowerCase().equals(userId));

        if (isDoctorExistByUserId) {
            return new DoctorResult.CreateDoctorResult.DoctorAlreadyExist(userId);
        }

        DoctorData doctorData = new DoctorData(
                idCounterService.getNextSequenceDoctorId(),
                specialization,
                baseConsultationRate,
                qualification,
                userId,
                null
        );

        Optional<DoctorData> result = doctorRepository.insertAndReturn(doctorData);

        if (result.isPresent()) {
            return new DoctorResult.CreateDoctorResult.Success(Doctor.DomainEntityConfig.getInstance().toDomainEntity(doctorData));
        }

        return new DoctorResult.CreateDoctorResult.Error("Could not create new doctor");
    }

    public Optional<Doctor> getDoctorByDoctorId(String doctorId) {
        Optional<DoctorData> doctorData = doctorRepository.findOneByDoctorId(doctorId);

        if (doctorData.isEmpty()) return Optional.empty();

        DataEntityJoiner<DoctorData> doctorDataJoiner = new DataEntityJoiner<>(doctorData.get());

        return doctorDataJoiner
                .join(DoctorData::getUserId, UserData::getUserId, userRepository.findAll(), DoctorData::setUserData)
                .toResultStream()
                .map(Doctor.DomainEntityConfig.getInstance()::toDomainEntity)
                .findFirst();
    }
}
