package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;

public class InsuranceCompany implements SoftDeletable {
    private final String insuranceCompanyId;
    private String name;
    private String email;
    private String contactNum;
    private boolean isDeleted;

    public InsuranceCompany(String insuranceCompanyId, String name, String email, String contactNum, boolean isDeleted) {
        this.insuranceCompanyId = insuranceCompanyId;
        this.name = name;
        this.contactNum = contactNum;
        this.email = email;
        this.isDeleted = isDeleted;
    }

    public String getInsuranceCompanyId() {
        return insuranceCompanyId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    @Override
    public boolean isDeleted() {
        return isDeleted;
    }

    @Override
    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }
}
