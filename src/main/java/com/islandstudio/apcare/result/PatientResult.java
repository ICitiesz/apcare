package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.Patient;

public final class PatientResult {
    public sealed interface CreatePatientResult {
        record Success(Patient patient) implements CreatePatientResult {}
        record PatientAlreadyExist(String userId) implements CreatePatientResult {}
        record Error(String errorMessage) implements CreatePatientResult {}
    }
}
