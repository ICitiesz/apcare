/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.persistence.SoftDeletable;

/**
 *
 * @author USER
 */
public class MedicalManager extends User implements SoftDeletable {
    private final String medicalManagerId;

    private boolean isDeleted;

    //Profile
    public MedicalManager(String userId, String fullName, String nationalId, Gender gender, String contactNum, String email, String password, Role role, boolean isActive, boolean isDeleted, String medicalManagerId) {
        super(userId, fullName, nationalId, gender, contactNum, email, password, role, isActive, isDeleted);
        this.medicalManagerId = medicalManagerId;
    }
    

    public MedicalManager(String userId, String medicalManagerId){
        super(userId);
        this.medicalManagerId = medicalManagerId;
    }
    
    // Text file structure
    public MedicalManager(String userId, String medicalManagerId, Boolean isDeleted){
        super(userId);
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

    // medical manager id is final cannot be setted
    public String getMedicalManagerId() {
        return medicalManagerId;
    }
}
