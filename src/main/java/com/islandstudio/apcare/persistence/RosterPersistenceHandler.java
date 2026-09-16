/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.constant.Job;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.MedicalManager;
import com.islandstudio.apcare.entity.domain.Roster;

import java.io.*;

/**
 *
 * @author USER
 */
public class RosterPersistenceHandler extends BasePersistenceHandler<Roster>{
    public RosterPersistenceHandler(File persistenceFile){
        super(persistenceFile);
    }
    
    public synchronized Roster createRoster(String date, String day, String time, Job job){      
        boolean isExistByMedicalManagerId = getAll().stream()
                .anyMatch(roster -> roster.getMedicalManagerId().equals(medicalManagerId));
        if(isExistByUserId){
            throw new IllegalArgumentException("User already exist with the given user id! ");
        }
        
        String medicalManagerId = AppContext.getContext().getIdCounterManager().getNextSequenceMedicalManagerId();
        
        MedicalManager medicalmanager = new MedicalManager(userId, medicalManagerId, false);
        
        save(medicalmanager, false);
        
        return medicalmanager;
    }
}
