/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.constant.Job;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.entity.domain.MedicalManager;
import com.islandstudio.apcare.entity.domain.Roster;
import com.islandstudio.apcare.utils.DataUtil;
import java.time.*;

import java.io.*;

/**
 *
 * @author USER
 */
public class RosterPersistenceHandler extends BasePersistenceHandler<Roster>{
    public RosterPersistenceHandler(File persistenceFile){
        super(persistenceFile);
    }
    
    public synchronized Roster createRoster(LocalDate date, Job job, Doctor doctorId, MedicalManager medicalManagerId){       
        // later decide if to add condition to check repitition of data
//        boolean isDoctorExistByUserId = getAll().stream()
//                .anyMatch(doctor -> doctor.getUserId().equals(userId));
//
//        if (isDoctorExistByUserId) {
//            throw new IllegalArgumentException("Doctor already exist with the given user id!");
//        }

        String rosterId = AppContext.getContext().getIdCounterManager().getNextSequenceRosterId();
        
        Roster roster = new Roster(rosterId, date, job, doctorId, medicalManagerId, false);
        
        save(roster, false);
        
        return roster;
    }

   @Override
    protected String getId(Roster entity){
        return entity.getRosterId();
    }
    
    @Override
    protected int getDataColumnLength(){
        return 6;
    }
    
    @Override
    protected Roster fromDataRow(String[] dataRow){
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength()))
            return null;
        
        return new Roster(
                getValueFromString(dataRow[0]),
                getValueFromString(dataRow[1], null, LocalDate::parse),
                getValueFromString(dataRow[2], null, Job::valueOf),
                getValueFromString(dataRow[3]),
                getValueFromString(dataRow[4]),
                getValueFromString(dataRow[5], false, Boolean::parseBoolean)
                );
    } 
    
    @Override
    protected String toDataRow(Roster entity){
        return constructDataRow(
                getValueAsString(entity.getRosterId()),
                getValueAsString(entity.getDate()),
                getValueAsString(entity.getJob()),
                getValueAsString(entity.getDoctorId()),
                getValueAsString(entity.getMedicalManagerId()),
                getValueAsString(entity.isDeleted())
        );
    }
    
    @Override
    protected void validate(Roster entity){
        
    }
}
