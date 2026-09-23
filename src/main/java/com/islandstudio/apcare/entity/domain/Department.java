/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;


public class Department implements SoftDeletable{
    private final String departmentId;
    private String departmentName;
    private String departmentDescription;
    private String medicalManagerId;
    private boolean isDeleted;
    
    // Text file structure
    public Department(
            String departmentId, 
            String name, 
            String description, 
            String medicalManager,
            boolean isDeleted){
        
        this.departmentId = departmentId;
        this.departmentName = name;
        this.departmentDescription = description;
        this.medicalManagerId = medicalManager;
        this.isDeleted = isDeleted;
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
    
    public String getMedicalManagerId(){
        return medicalManagerId;
    }
    
    public void setMedicalManagerId(String medicalManager){
        this.medicalManagerId = medicalManager;
    }
    
    public boolean isDeleted(){
        return isDeleted;
    }
    
    public void setDeleted(boolean isDeleted){
        this.isDeleted = isDeleted;
    }
}
