package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;

public class User {
    private int userId;
    private String fullName;
    private String nationalId; // TODO: May need to decide the formating
    private Gender gender; // TODO: Need to do validation with the enum
    private String contactNum;
    private String email; // Nullable for patient
    private String password;
    private Role role; // TODO: Need to do validation with the enum
    private boolean isDefault; // May need to know how is this work???


}
