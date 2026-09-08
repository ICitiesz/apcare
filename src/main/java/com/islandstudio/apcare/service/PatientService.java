package com.islandstudio.apcare.service;

import com.islandstudio.apcare.entity.DataEntityJoiner;
import com.islandstudio.apcare.entity.data.PatientData;
import com.islandstudio.apcare.entity.data.UserData;
import com.islandstudio.apcare.entity.domain.Patient;
import com.islandstudio.apcare.repository.PatientRepository;
import com.islandstudio.apcare.repository.UserRepository;
import com.islandstudio.apcare.result.PatientResult;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public final class PatientService {
    /* Repository */
    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    /* Services */
    private final IdCounterService idCounterService;

    public PatientService(PatientRepository patientRepository, UserRepository userRepository, IdCounterService idCounterService) {
        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
        this.idCounterService = idCounterService;
    }

    public PatientResult.CreatePatientResult createPatient(String userId, String emergencyContactNum) {
        boolean isPatientExistByUserId = patientRepository.isExistBy(patientData -> patientData.getUserId().toLowerCase().equals(userId));

        if (isPatientExistByUserId) {
            return new PatientResult.CreatePatientResult.PatientAlreadyExist(userId);
        }

        PatientData newPatientData = new PatientData(
                idCounterService.getNextSequencePatientId(),
                emergencyContactNum,
                userId,
                null,
                null
        );

        Optional<PatientData> result = patientRepository.insertAndReturn(newPatientData);

        if (result.isPresent()) {
            return new PatientResult.CreatePatientResult.Success(Patient.DomainEntityConfig.getInstance().toDomainEntity(result.get()));
        }

        return new PatientResult.CreatePatientResult.Error("Could not create new patient!");
    }

    public Optional<Patient> getPatientByPatientId(String patientId) {
        Optional<PatientData> patientData = patientRepository.findOneByPatientId(patientId);

        if (patientData.isEmpty()) return Optional.empty();

        DataEntityJoiner<PatientData> patientDataJoiner = new DataEntityJoiner<>(patientData.get());

        return patientDataJoiner
                .join(PatientData::getUserId, UserData::getUserId, userRepository.findAll(), PatientData::setUserData)
                .toResultStream()
                .map(Patient.DomainEntityConfig.getInstance()::toDomainEntity)
                .findFirst();
    }

    public Optional<Patient> getPatientByUserId(String userId) {
        Optional<PatientData> patientData = patientRepository.findOneByUserId(userId);

        if (patientData.isEmpty()) return Optional.empty();

        DataEntityJoiner<PatientData> patientDataJoiner = new DataEntityJoiner<>(patientData.get());

        return patientDataJoiner
                .join(PatientData::getUserId, UserData::getUserId, userRepository.findAll(), PatientData::setUserData)
                .toResultStream()
                .map(Patient.DomainEntityConfig.getInstance()::toDomainEntity)
                .findFirst();
    }

    public List<Patient> getAllPatient() {
        List<PatientData> patientDataList = patientRepository.findAll();

        if (patientDataList.isEmpty()) return Collections.emptyList();

        DataEntityJoiner<PatientData> patientDataJoiner = new DataEntityJoiner<>(patientDataList);

        return patientDataJoiner
                .join(PatientData::getUserId, UserData::getUserId, userRepository.findAll(), PatientData::setUserData)
                .toResultStream()
                .map(Patient.DomainEntityConfig.getInstance()::toDomainEntity)
                .toList();
    }
}
