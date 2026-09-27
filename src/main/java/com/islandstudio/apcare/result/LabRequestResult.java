package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.LabRequest;

public interface LabRequestResult {
    sealed interface UpdateLabRequestResult {
        record Success(LabRequest labRequest) implements UpdateLabRequestResult {}
        record LabRequestNotFound(String labRequestId) implements UpdateLabRequestResult {}
        record Error(String errorMessage) implements UpdateLabRequestResult {}
    }
}
