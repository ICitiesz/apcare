/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.MedicalManager;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.result.MedicalManagerResult;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.File;
import java.util.List;
import java.util.Objects;

public class MedicalManagerPersistenceHandler extends BasePersistenceHandler<MedicalManager>{
    public MedicalManagerPersistenceHandler(File persistenceFile){
        super(persistenceFile);
    }
    
    public synchronized MedicalManager createMedicalManager(String userId){      
        boolean isExistByUserId = getAll().stream()
                .anyMatch(medicalManager -> medicalManager.getUserId().equals(userId) && medicalManager.isDeleted() == false);
        if(isExistByUserId){
            throw new IllegalArgumentException("User already exist with the given user id! ");
        }
        
        String medicalManagerId = AppContext.getContext().getIdCounterManager().getNextSequenceMedicalManagerId();
        
        MedicalManager medicalmanager = new MedicalManager(userId, medicalManagerId, false);
        
        save(medicalmanager, false);
        
        return medicalmanager;
    }

    public synchronized List<MedicalManager> getAllWithUserDetail() {
        List<MedicalManager> medicalManagers = getAll();

        return medicalManagers.stream()
                .map(medicalManager -> {
                    User user = AppContext.getContext().getUserPersistenceHandler().getById(medicalManager.getUserId());

                    if (user == null) return null;

                    return new MedicalManager(medicalManager, user);
                })
                .filter(Objects::nonNull)
                .toList();
    }

    public synchronized MedicalManager getMedicalManagerByUserId(String userId) {
        return getAllWithUserDetail().stream()
                .filter(medicalManager -> medicalManager.getUserId().equals(userId) && !medicalManager.isDeleted())
                .findFirst()
                .orElse(null);
    }

    public synchronized MedicalManagerResult.DeleteMedicalManagerResult deleteMedicalManagerByUserId(String userId) {
        MedicalManager medicalManager = getMedicalManagerByUserId(userId);

        if (medicalManager == null) {
            return new MedicalManagerResult.DeleteMedicalManagerResult.MedicalManagerNotFound("Medical Manager not found with the given user id!");
        }

        medicalManager.setDeleted(true);

        try {
            save(medicalManager, false);
        } catch (Exception e) {
            return new MedicalManagerResult.DeleteMedicalManagerResult.Error("Error occurred while deleting the medical manager!");
        }

        return new MedicalManagerResult.DeleteMedicalManagerResult.Success(medicalManager.getMedicalManagerId());
    }

    @Override
    public synchronized MedicalManager getById(String id) {
        return getAllWithUserDetail().stream()
                .filter(medicalManager -> medicalManager.getMedicalManagerId().equals(id) && !medicalManager.isDeleted())
                .findFirst()
                .orElse(null);
    }

    @Override
    protected String getId(MedicalManager entity){
        return entity.getMedicalManagerId();
    }
    
    @Override
    protected int getDataColumnLength(){
        return 3;
    }
    
    @Override
    protected MedicalManager fromDataRow(String[] dataRow){
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength()))
            return null;
        
        return new MedicalManager(
                getValueFromString(dataRow[0]),
                getValueFromString(dataRow[1]),
                getValueFromString(dataRow[2], false, Boolean::parseBoolean)
                );
    } 
    
    @Override
    protected String toDataRow(MedicalManager entity){
        return constructDataRow(
                getValueAsString(entity.getMedicalManagerId()),
                getValueAsString(entity.getUserId()),
                getValueAsString(entity.isDeleted())
        );
    }
    
    @Override
    protected void validate(MedicalManager entity){
        
    }
}
