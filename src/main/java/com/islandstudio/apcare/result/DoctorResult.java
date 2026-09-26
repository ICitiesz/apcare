package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.Doctor;

public interface DoctorResult {
    sealed interface CreateDoctorResult permits
            CreateDoctorResult.Success,
            CreateDoctorResult.DoctorAlreadyExist,
            CreateDoctorResult.Error
    {
        record Success(Doctor doctor) implements CreateDoctorResult {}
        record DoctorAlreadyExist(String doctorId) implements CreateDoctorResult {}
        record Error(String errorMessage) implements CreateDoctorResult {}
    }

    sealed interface UpdateDoctorResult permits
            UpdateDoctorResult.Success,
            UpdateDoctorResult.DoctorNotFound,
            UpdateDoctorResult.Error
    {
        record Success(Doctor doctor) implements UpdateDoctorResult {}
        record DoctorNotFound(String doctorId) implements UpdateDoctorResult {}
        record Error(String errorMessage) implements UpdateDoctorResult {}
    }
}
