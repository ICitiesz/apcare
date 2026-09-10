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
    private final String managerId;

    private boolean isDeleted;

    public MedicalManager(String userId, String fullName, String nationalId, Gender gender, String contactNum, String email, String password, Role role, boolean isActive, boolean isDeleted, String managerId, boolean isDeleted1) {
        super(userId, fullName, nationalId, gender, contactNum, email, password, role, isActive, isDeleted);
        this.managerId = managerId;
        this.isDeleted = isDeleted1;
    }

    @Override
    public boolean isDeleted() {
        return isDeleted;
    }

    @Override
    public void setDeleted(boolean deleted) {
        this.isDeleted = deleted;
    }

    public String getManagerId() {
        return managerId;
    }
}
