package com.islandstudio.apcare.entity.data;

import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;
import com.islandstudio.apcare.utils.DataUtil;

import java.util.Optional;

public final class PatientData {
    private String patientId;
    private String emergencyContact;
    private String userId;
    private String bloodType;
    private String insuranceCompany;

    /* Foreign object */
    private UserData userData;

    public PatientData(String patientId, String emergencyContact, String userId, String insuranceCompany, String bloodType) {
        this.patientId = patientId;
        this.emergencyContact = emergencyContact;
        this.userId = userId;
        this.insuranceCompany = insuranceCompany;
        this.bloodType = bloodType;
    }

    //get
    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }
    public String getUserId() {
        return userId;
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public String getInsuranceCompany() {
        return insuranceCompany;
    }

    public void setInsuranceCompany(String insuranceCompany) {
        this.insuranceCompany = insuranceCompany;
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

    public static final class DataEntityConfig extends BaseDataEntityConfiguration<PatientData> {
        private static DataEntityConfig INSTANCE;

        private DataEntityConfig() {
        }

        public static DataEntityConfig getInstance() {
            if (INSTANCE == null) {
                INSTANCE = new DataEntityConfig();
            }

            return INSTANCE;
        }

        @Override
        public Optional<PatientData> toDataEntity(String[] dataRow) {
            if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return Optional.empty();

            PatientData patientData = new PatientData(
                    getValueFromString(dataRow[0]),
                    getValueFromString(dataRow[1]),
                    getValueFromString(dataRow[2]),
                    getValueFromString(dataRow[3]),
                    getValueFromString(dataRow[4])
            );

            return Optional.of(patientData);
        }

        @Override
        public String toDataRow(PatientData dataEntity) {
            return constructDataRow(
                    getValueAsString(dataEntity.patientId),
                    getValueAsString(dataEntity.emergencyContact),
                    getValueAsString(dataEntity.bloodType),
                    getValueAsString(dataEntity.insuranceCompany),
                    getValueAsString(dataEntity.userId)
            );
        }

        @Override
        public int getDataColumnLength() {
            return 5;
        }
    }
}
