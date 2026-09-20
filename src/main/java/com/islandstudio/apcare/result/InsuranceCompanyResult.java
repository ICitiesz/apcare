package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.InsuranceCompany;

public interface InsuranceCompanyResult {
    sealed interface CreateInsuranceCompanyResult {
        record Success(InsuranceCompany insuranceCompany) implements CreateInsuranceCompanyResult {}
        record InsuranceCompanyAlreadyExist(String message) implements CreateInsuranceCompanyResult {}
        record Error(String errorMessage) implements CreateInsuranceCompanyResult {}
    }

    sealed interface UpdateInsuranceCompanyResult {
        record Success(String message) implements UpdateInsuranceCompanyResult {}
        record InsuranceCompanyNotFound(String message) implements UpdateInsuranceCompanyResult {}
        record Error(String errorMessage) implements UpdateInsuranceCompanyResult {}
    }
}
