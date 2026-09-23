/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Department;
import com.islandstudio.apcare.utils.DataUtil;
import java.io.File;
import java.util.List;

/**
 *
 * @author USER
 */
public class DepartmentPersistenceHandler extends BasePersistenceHandler<Department>{
    
    public DepartmentPersistenceHandler(File persistenceFile){
        super(persistenceFile);
    }
   
    
    public synchronized Department createDepartment(String name, String description, String medicalManagerId){      
        boolean isExistByName = getAll().stream()
                .anyMatch(department -> department.getDepartmentName().equals(name) && department.isDeleted() == false);
        if(isExistByName){
            throw new IllegalArgumentException("Department already exist with the given medical manager id! ");
            }
        
        String departmentId = AppContext.getContext().getIdCounterManager().getNextSequenceDepartmentId();
        
        Department department = new Department(departmentId, name, description, medicalManagerId, false);
        
        save(department, false);
        
        return department;
    }
    
    public synchronized Department updateDepartment(String departmentId, String name, String description, String medicalManagerId){      

        Department department = new Department(departmentId, name, description, medicalManagerId, false);
        
        save(department, true);
        
        return department;
    }
    
    public List<Department> getAllDepartmentsByMedicalManagerId(String medicalManagerId) {
        return getAll().stream()
                .filter(department -> department.getMedicalManagerId().equals(medicalManagerId) && department.isDeleted() == false)
                .toList();
    }
   
    @Override
    protected String getId(Department entity){
        return entity.getDepartmentId();
    }
    
    @Override
    protected int getDataColumnLength(){
        return 5;
    }
    
    @Override
    protected Department fromDataRow(String[] dataRow){
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength()))
            return null;
        
        return new Department(
                getValueFromString(dataRow[0]),
                getValueFromString(dataRow[1]),
                getValueFromString(dataRow[2]),
                getValueFromString(dataRow[3]),
                getValueFromString(dataRow[4], false, Boolean::parseBoolean)
                );        
    }
    
    @Override
    protected String toDataRow(Department entity){
        return constructDataRow(
                getValueAsString(entity.getDepartmentId()),
                getValueAsString(entity.getDepartmentName()),
                getValueAsString(entity.getDepartmentDescription()),
                getValueAsString(entity.getMedicalManagerId()),
                getValueAsString(entity.isDeleted())
                
        );
    }
    
    @Override
    protected void validate(Department entity){
        
    }
}

