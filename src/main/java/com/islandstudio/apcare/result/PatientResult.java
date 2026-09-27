package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.Patient;

public interface PatientResult {
    sealed interface CreatePatientResult {
        record Success(Patient patient) implements CreatePatientResult {}
        record PatientAlreadyExist(String userId) implements CreatePatientResult {}
        record Error(String errorMessage) implements CreatePatientResult {}
    }

    sealed interface UpdatePatientResult {
        record Success(Patient patient) implements UpdatePatientResult {}
        record PatientNotFound(String patientId) implements UpdatePatientResult {}
        record Error(String errorMessage) implements UpdatePatientResult {}
    }

    sealed interface DeletePatientResult {
        record Success(String patientId) implements DeletePatientResult {}
        record PatientNotFound(String patientId) implements DeletePatientResult {}
        record Error(String errorMessage) implements DeletePatientResult {}
    }
}
