package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;

// SoftDeletable had been interited (Parent class impelmented SoftDeletable)
/**
 *
 * @author USER
 */
public class MedicalManager extends User {
    private final String medicalManagerId;

    //Used for multiple inheritence in roster
    public MedicalManager(){
        this.medicalManagerId = null;
    }

    //Profile
    public MedicalManager(String userId, String fullName, String nationalId, Gender gender, String contactNum, String email, String password, Role role, boolean isActive, boolean isDeleted, String medicalManagerId) {
        super(userId, fullName, nationalId, gender, contactNum, email, password, role, isActive, isDeleted);
        this.medicalManagerId = medicalManagerId;
    }

    // Used for creating objects for non-user class
    public MedicalManager(String medicalManagerId, boolean isDeleted){
        super(isDeleted);
        this.medicalManagerId = medicalManagerId;

    }

    public MedicalManager(String userId, String medicalManagerId){
        super(userId);
        this.medicalManagerId = medicalManagerId;
    }
    
    // Text file structure
    public MedicalManager(String userId, String medicalManagerId, Boolean isDeleted){
        super(userId,isDeleted);
        this.medicalManagerId = medicalManagerId;
        this.isDeleted = isDeleted;
    }

    public MedicalManager(MedicalManager medicalManager, User user) {
        super(user);
        this.medicalManagerId = medicalManager.getMedicalManagerId();
        this.isDeleted = medicalManager.isDeleted();
    }

    @Override
    public boolean isDeleted() {
        return isDeleted;
    }

    @Override
    public void setDeleted(boolean deleted) {
        this.isDeleted = deleted;
    }
    
    // Construct relation between two objects in persistenceHandler
    public MedicalManager(MedicalManager medicalManager){
        super(medicalManager.getUserId());
        this.medicalManagerId = medicalManager.getMedicalManagerId();
    }

    // medical manager id is final cannot be setted
    public String getMedicalManagerId() {
        return medicalManagerId;
    }
}
