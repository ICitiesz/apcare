package com.islandstudio.apcare.entity.data;

import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;
import com.islandstudio.apcare.utils.DataUtil;

import java.util.Optional;

public final class MedicalManagerData {
    private String managerId;

    /* Foreign Key */
    private String userId;

    /* Foreign Object */
    private UserData userData;

    public MedicalManagerData(String managerId, String userId) {
        this.managerId = managerId;
        this.userId = userId;
    }

    public String getManagerId() {
        return managerId;
    }

    public void setManagerId(String managerId) {
        this.managerId = managerId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public UserData getUserData() {
        return userData;
    }

    public void setUserData(UserData userData) {
        this.userData = userData;
    }

    public static final class DataEntityConfig extends BaseDataEntityConfiguration<MedicalManagerData> {

        @Override
        public Optional<MedicalManagerData> toDataEntity(String[] dataRow) {
            if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return Optional.empty();

            MedicalManagerData medicalManagerData = new MedicalManagerData(
                    getValueFromString(dataRow[0]),
                    getValueFromString(dataRow[1])
            );

            return Optional.of(medicalManagerData);
        }

        @Override
        public String toDataRow(MedicalManagerData dataEntity) {
            return constructDataRow(
                    getValueAsString(dataEntity.managerId),
                    getValueAsString(dataEntity.userId)
            );
        }

        @Override
        public int getDataColumnLength() {
            return 2;
        }
    }
}
