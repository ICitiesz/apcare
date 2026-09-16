/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;

/**
 *
 * @author USER
 */
public class Department extends MedicalManager implements SoftDeletable{
    private final String departmentId;
    private String departmentName;
    private String departmentDescription;
    
    // Text file structure
    public Department(
            String departmentId, 
            String name, 
            String description, 
            String medicalManagerId,
            boolean isDeleted){
        super(medicalManagerId,isDeleted);
        this.departmentId = departmentId;
        this.departmentName = name;
        this.departmentDescription = description;
    }
    
    public String getDepartmentId(){
        return departmentId;
    }
    
    public String getDepartmentName(){
        return departmentName;
    }

    public String getDepartmentDescription(){
        return departmentDescription;
    }    
    
    public void setDepartmentName(String name){
        this.departmentName = name;
    }
    
    public void setDepartmentDescription(String description){
        this.departmentDescription = description;
    }
}
