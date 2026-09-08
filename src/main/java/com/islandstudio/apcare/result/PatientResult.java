package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.Patient;

public interface PatientResult {
    sealed interface CreatePatientResult permits
            CreatePatientResult.Success,
            CreatePatientResult.PatientAlreadyExist,
            CreatePatientResult.Error
    {
        record Success(Patient patient) implements CreatePatientResult {}
        record PatientAlreadyExist(String userId) implements CreatePatientResult {}
        record Error(String errorMessage) implements CreatePatientResult {}
    }
}
