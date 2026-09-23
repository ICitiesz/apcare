package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.entity.EntityCloneable;
import com.islandstudio.apcare.persistence.SoftDeletable;

public class User implements SoftDeletable, EntityCloneable<User> {
    protected final String userId;
    protected String fullName;
    protected String nationalId;
    protected Gender gender;
    protected String contactNum;
    protected String email; // Nullable for patient
    protected String password;
    protected Role role;
    protected boolean isActive;

    protected boolean isDeleted;

    // Used for creating objects for non-user class
    public User(){
        this.userId = null;
    }
    
    public User(String userId) {
        this.userId = userId;
        this.isDeleted = false;
    }
    
    // Prepare data row to write
    public User(boolean isDeleted){
        this.userId = null;
        this.isDeleted = isDeleted;
    }
    
    // Used for writing subclasses into text files
    public User(String userId, boolean isDeleted){
        this.userId = userId;
        this.isDeleted = isDeleted;
    }

    public User(String userId, String fullName, String nationalId, Gender gender, String contactNum, String email, String password, Role role, boolean isActive, boolean isDeleted) {
        this.userId = userId;
        this.fullName = fullName;
        this.nationalId = nationalId;
        this.gender = gender;
        this.contactNum = contactNum;
        this.email = email;
        this.password = password;
        this.role = role;
        this.isActive = isActive;
        this.isDeleted = isDeleted;
    }

    public User(User user) {
        this.userId = user.userId;
        this.fullName = user.fullName;
        this.nationalId = user.nationalId;
        this.gender = user.gender;
        this.contactNum = user.contactNum;
        this.email = user.email;
        this.password = user.password;
        this.role = user.role;
        this.isActive = user.isActive;
        this.isDeleted = user.isDeleted;
    }

    @Override
    public boolean isDeleted() {
        return isDeleted;
    }

    @Override
    public void setDeleted(boolean deleted) {
        this.isDeleted = deleted;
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

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setContactNum(String contactNum) {
        this.contactNum = contactNum;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public boolean isActive() {
        return isActive;
    }

    @Override
    public User cloneEntity() {
        return new User(this);
    }
}
