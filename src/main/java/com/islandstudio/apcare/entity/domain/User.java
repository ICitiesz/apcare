package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.entity.BaseDomainEntityConfiguration;
import com.islandstudio.apcare.entity.data.UserData;

public class User {
    protected String userId;
    protected String fullName;
    protected String nationalId; // TODO: May need to decide the formating
    protected Gender gender; // TODO: Need to do validation with the enum
    protected String contactNum;
    protected String email; // Nullable for patient
    protected String password;
    protected Role role; // TODO: Need to do validation with the enum
    protected boolean isActive; // May need to know how is this work???

    public User(UserData userData) {
        this.userId = userData.getUserId();
        this.fullName = userData.getFullName();
        this.nationalId = userData.getNationalId();
        this.gender = userData.getGender();
        this.contactNum = userData.getContactNum();
        this.email = userData.getEmail();
        this.password = userData.getPassword();
        this.role = userData.getRole();
        this.isActive = userData.isActive();
    }

    public User() {

    }

    public Role getRole() {
        return role;
    }

    public String getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public Gender getGender() {
        return gender;
    }

    public String getContactNum() {
        return contactNum;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public boolean isActive() {
        return isActive;
    }

    public static final class DomainEntityConfig extends BaseDomainEntityConfiguration<User, UserData> {
        private static DomainEntityConfig INSTANCE;

        private DomainEntityConfig(){
        }

        public static DomainEntityConfig getInstance() {
            if (INSTANCE == null) {
                INSTANCE = new DomainEntityConfig();
            }

            return INSTANCE;
        }

        @Override
        public User toDomainEntity(UserData dataEntity) {
            return new User(dataEntity);
        }
    }
}
