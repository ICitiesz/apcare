package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.InsuranceCompany;
import com.islandstudio.apcare.result.InsuranceCompanyResult;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.File;

public final class InsuranceCompanyPersistenceHandler extends BasePersistenceHandler<InsuranceCompany> {
    public InsuranceCompanyPersistenceHandler(File persistenceFile) {
        super(persistenceFile);
    }

    public synchronized InsuranceCompanyResult.CreateInsuranceCompanyResult createInsuranceCompanyResult(
            String name,
            String email,
            String contactNum
    ) {
        try {
            boolean isExistByName = getAll().stream()
                    .anyMatch(insuranceCompany -> insuranceCompany.getName().equalsIgnoreCase(name));

            if (isExistByName) {
                return new InsuranceCompanyResult.CreateInsuranceCompanyResult.InsuranceCompanyAlreadyExist("Insurance company with the same name already exists!");
            }

            String insuranceCompanyId = AppContext.getContext().getIdCounterManager().getNextSequenceInsuranceCompanyId();

            InsuranceCompany insuranceCompany = new InsuranceCompany(
                    insuranceCompanyId,
                    name,
                    email,
                    contactNum,
                    false
            );

            save(insuranceCompany, false);

            return new InsuranceCompanyResult.CreateInsuranceCompanyResult.Success(insuranceCompany);
        } catch (Exception e) {
            return new InsuranceCompanyResult.CreateInsuranceCompanyResult.Error("Error occurred while creating insurance company!");
        }
    }

    @Override
    protected String getId(InsuranceCompany entity) {
        return entity.getInsuranceCompanyId();
    }

    @Override
    protected int getDataColumnLength() {
        return 5;
    }

    @Override
    protected InsuranceCompany fromDataRow(String[] dataRow) {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return null;

        return new InsuranceCompany(
                getValueFromString(dataRow[0]), // insuranceCompanyId
                getValueFromString(dataRow[1]), // name
                getValueFromString(dataRow[2]), // email
                getValueFromString(dataRow[3]), // contactNum
                getValueFromString(dataRow[4], false, Boolean::parseBoolean) // isDeleted
        );
    }

    @Override
    protected String toDataRow(InsuranceCompany entity) {
        return constructDataRow(
                getValueAsString(entity.getInsuranceCompanyId()),
                getValueAsString(entity.getName()),
                getValueAsString(entity.getEmail()),
                getValueAsString(entity.getContactNum()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(InsuranceCompany entity) {
    }
}
