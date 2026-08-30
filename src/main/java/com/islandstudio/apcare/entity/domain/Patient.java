package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.entity.BaseDomainEntityConfiguration;
import com.islandstudio.apcare.entity.data.PatientData;
import com.islandstudio.apcare.entity.data.UserData;

public class Patient extends User {
    private final String patientId;
    private String emergencyContact;
    private String bloodType, insuranceCompany;

    public Patient(String patientId, String emergencyContact, String bloodType, UserData userData, String insuranceCompany) {
        super(userData);
        
        this.bloodType = bloodType;
        this.patientId = patientId;
        this.emergencyContact = emergencyContact;
        this.insuranceCompany = insuranceCompany;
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
        @Override
        public Patient toDomainEntity(PatientData dataEntity) {
            return new Patient(
                    dataEntity.getPatientId(),
                    dataEntity.getEmergencyContact(),
                    dataEntity.getUserData(),
                    dataEntity.getBloodType(),
                    dataEntity.getInsuranceCompany()
            );
        }
    }
}
