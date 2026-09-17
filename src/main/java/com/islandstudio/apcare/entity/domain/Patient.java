package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.BloodType;
import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.persistence.SoftDeletable;

public class Patient extends User implements SoftDeletable {
    private final String patientId;
    private String emergencyContact;
    private BloodType bloodType;
    private String insuranceCompany;

    private boolean isDeleted;

    public Patient(String userId, String fullName, String nationalId, Gender gender, String contactNum, String email, String password, Role role, boolean isActive, String patientId, String emergencyContact, BloodType bloodType, String insuranceCompany) {
        super(userId, fullName, nationalId, gender, contactNum, email, password, role, isActive, false);

        this.patientId = patientId;
        this.emergencyContact = emergencyContact;
        this.bloodType = bloodType;
        this.insuranceCompany = insuranceCompany;
        this.isDeleted = false;
    }

    public Patient(String patientId, String emergencyContact, BloodType bloodType, String insuranceCompany, String userId, boolean isDeleted) {
        super(userId);

        this.patientId = patientId;
        this.emergencyContact = emergencyContact;
        this.bloodType = bloodType;
        this.insuranceCompany = insuranceCompany;
        this.isDeleted = isDeleted;
    }

    public Patient(String patientId, String emergencyContact, BloodType bloodType, String insuranceCompany, User user) {
        super(user.userId, user.fullName, user.nationalId, user.gender, user.contactNum, user.email, user.password, user.role, user.isActive, user.isDeleted());

        this.patientId = patientId;
        this.emergencyContact = emergencyContact;
        this.bloodType = bloodType;
        this.insuranceCompany = insuranceCompany;
        this.isDeleted = false;
    }

    public Patient(Patient patient, User user) {
        super(user);
        this.patientId = patient.patientId;
        this.emergencyContact = patient.emergencyContact;
        this.bloodType = patient.bloodType;
        this.insuranceCompany = patient.insuranceCompany;
        this.isDeleted = patient.isDeleted;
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
    
    @Override
    public String getUserId(){
      return userId;  
    }

    //get
    public BloodType getBloodType(){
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

    public void setBloodType(BloodType bloodType){
        this.bloodType = bloodType;
    }

    public void setInsuranceCompany(String insuranceCompany){
        this.insuranceCompany = insuranceCompany;
    }
}
