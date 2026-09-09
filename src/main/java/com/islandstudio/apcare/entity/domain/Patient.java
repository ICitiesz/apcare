package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.entity.BaseDomainEntityConfiguration;
import com.islandstudio.apcare.entity.data.PatientData;
import com.islandstudio.apcare.entity.data.UserData;
import com.islandstudio.apcare.persistence.SoftDeletable;

public class Patient extends User implements SoftDeletable {
    private final String patientId;
    private String emergencyContact;
    private String bloodType;
    private String insuranceCompany;

    private boolean isDeleted;

    public Patient(String userId, String fullName, String nationalId, Gender gender, String contactNum, String email, String password, Role role, boolean isActive, String patientId, String emergencyContact, String bloodType, String insuranceCompany) {
        super(userId, fullName, nationalId, gender, contactNum, email, password, role, isActive, false);

        this.patientId = patientId;
        this.emergencyContact = emergencyContact;
        this.bloodType = bloodType;
        this.insuranceCompany = insuranceCompany;
        this.isDeleted = false;
    }

    public Patient(String patientId, String emergencyContact, String bloodType, String insuranceCompany, String userId, boolean isDeleted) {
        super(userId);

        this.patientId = patientId;
        this.emergencyContact = emergencyContact;
        this.bloodType = bloodType;
        this.insuranceCompany = insuranceCompany;
        this.isDeleted = isDeleted;
    }

    public Patient(String patientId, String emergencyContact, String bloodType, String insuranceCompany, User user) {
        super(user.userId, user.fullName, user.nationalId, user.gender, user.contactNum, user.email, user.password, user.role, user.isActive, user.isDeleted());

        this.patientId = patientId;
        this.emergencyContact = emergencyContact;
        this.bloodType = bloodType;
        this.insuranceCompany = insuranceCompany;
        this.isDeleted = false;
    }

//
//    public Patient(String patientId, String emergencyContact, String bloodType, String insuranceCompany, ) {
//        super(userData);
//
//        this.patientId = patientId;
//        this.emergencyContact = emergencyContact;
//        this.bloodType = bloodType;
//        this.insuranceCompany = insuranceCompany;
//    }

    @Override
    public void setDeleted(boolean deleted) {
        this.isDeleted = deleted;
    }

    @Override
    public boolean isDeleted() {
        return isDeleted;
    }

    //get
    public String getBloodType(){
        return bloodType;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public String getInsuranceCompany(){
        return insuranceCompany;
    }

    //set
    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public void setBloodType(String bloodType){
        this.bloodType = bloodType;
    }

    public void setInsuranceCompany(String insuranceCompany){
        this.insuranceCompany = insuranceCompany;
    }

    public static final class DomainEntityConfig extends BaseDomainEntityConfiguration<Patient, PatientData> {
        private static DomainEntityConfig INSTANCE;

        private DomainEntityConfig() {
        }

        public static DomainEntityConfig getInstance() {
            if (INSTANCE == null) {
                INSTANCE = new DomainEntityConfig();
            }

            return INSTANCE;
        }

        @Override
        public Patient toDomainEntity(PatientData dataEntity) {
            return new Patient(
                    dataEntity.getPatientId(),
                    dataEntity.getEmergencyContact(),
                    dataEntity.getBloodType(),
                    dataEntity.getInsuranceCompany(),
                    dataEntity.getUserData()
            );
        }
    }
}
