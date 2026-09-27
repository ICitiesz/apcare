package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.Doctor;

public interface DoctorResult {
    sealed interface CreateDoctorResult {
        record Success(Doctor doctor) implements CreateDoctorResult {}
        record DoctorAlreadyExist(String doctorId) implements CreateDoctorResult {}
        record Error(String errorMessage) implements CreateDoctorResult {}
    }

    sealed interface UpdateDoctorResult {
        record Success(Doctor doctor) implements UpdateDoctorResult {}
        record DoctorNotFound(String doctorId) implements UpdateDoctorResult {}
        record Error(String errorMessage) implements UpdateDoctorResult {}
    }

    sealed interface DeleteDoctorResult {
        record Success(String doctorId) implements DeleteDoctorResult {}
        record DoctorNotFound(String doctorId) implements DeleteDoctorResult {}
        record Error(String errorMessage) implements DeleteDoctorResult {}
    }
}
