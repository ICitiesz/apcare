package com.islandstudio.apcare.result;

public interface MedicalManagerResult {
    sealed interface DeleteMedicalManagerResult extends MedicalManagerResult {
        record Success(String medicalManagerId) implements DeleteMedicalManagerResult {}
        record MedicalManagerNotFound(String message) implements DeleteMedicalManagerResult {}
        record Error(String message) implements DeleteMedicalManagerResult {}
    }
}
