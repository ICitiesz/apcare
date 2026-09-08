package com.islandstudio.apcare.entity.data;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;

import java.util.Optional;

public final class UserData {
    private String userId; // UUID
    private String fullName;
    private String nationalId; // TODO: May need to decide the formating
    private Gender gender; // TODO: Need to do validation with the enum
    private String contactNum;
    private String email; // Nullable for patient
    private String password;
    private Role role; // TODO: Need to do validation with the enum
    private boolean isActive; // May need to know how is this work???

    public UserData(String userId, String fullName, String nationalId, Gender gender, String contactNum, String email, String password, Role role, boolean isActive) {
        this.userId = userId;
        this.fullName = fullName;
        this.nationalId = nationalId;
        this.gender = gender;
        this.contactNum = contactNum;
        this.email = email;
        this.password = password;
        this.role = role;
        this.isActive = isActive;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getContactNum() {
        return contactNum;
    }

    public void setContactNum(String contactNum) {
        this.contactNum = contactNum;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    public static class DataEntityConfig extends BaseDataEntityConfiguration<UserData> {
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
        public Optional<UserData> toDataEntity(String[] dataRow) {
            Optional<UserData> result = Optional.empty();

            if (dataRow.length != getDataColumnLength()) return result;

            UserData userData = new UserData(
                    getValueFromString(dataRow[0]), // userId
                    getValueFromString(dataRow[1]), // fullName
                    getValueFromString(dataRow[2]), // nationalId
                    getValueFromString(dataRow[3], null, Gender::valueOf), // gender
                    getValueFromString(dataRow[4]), // contactNum
                    getValueFromString(dataRow[5]), // email
                    getValueFromString(dataRow[6]), // password
                    getValueFromString(dataRow[7], null, Role::valueOf), // role
                    getValueFromString(dataRow[8], false, Boolean::parseBoolean) // isActive
            );

            result = Optional.of(userData);

            return result;
        }

        @Override
        public String toDataRow(UserData dataEntity) {
            return constructDataRow(
                    getValueAsString(dataEntity.userId),
                    getValueAsString(dataEntity.fullName),
                    getValueAsString(dataEntity.nationalId),
                    getValueAsString(dataEntity.gender),
                    getValueAsString(dataEntity.contactNum),
                    getValueAsString(dataEntity.email),
                    getValueAsString(dataEntity.password),
                    getValueAsString(dataEntity.role),
                    getValueAsString(dataEntity.isActive)
            );
        }

        @Override
        public int getDataColumnLength() {
            return 9;
        }
    }


}
