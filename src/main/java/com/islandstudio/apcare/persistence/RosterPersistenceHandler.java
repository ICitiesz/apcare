package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.constant.Job;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.entity.domain.MedicalManager;
import com.islandstudio.apcare.entity.domain.Roster;
import com.islandstudio.apcare.utils.DataUtil;
import java.time.*;

import java.io.*;
import java.util.List;

/**
 *
 * @author USER
 */
public class RosterPersistenceHandler extends BasePersistenceHandler<Roster>{
    public RosterPersistenceHandler(File persistenceFile){
        super(persistenceFile);
    }
    
    public synchronized Roster createRoster(LocalDate date, Job job, String doctorId, String medicalManagerId){       
        String rosterId = AppContext.getContext().getIdCounterManager().getNextSequenceRosterId();
        
        Roster roster = new Roster(rosterId, date, job, doctorId, medicalManagerId, false);
        
        save(roster, false);
        
        return roster;
    }
    
    public synchronized Roster updateRoster(String rosterId, LocalDate date, Job job, String doctorId, String medicalManagerId){       
        Roster roster = new Roster(rosterId, date, job, doctorId, medicalManagerId, false);
        
        save(roster, true);
        
        return roster;
    }
    
    
    
    public List<Roster> getRostersByMedicalManagerId(String medicalManagerId) {
        return getAll().stream()
            .filter(roster -> roster.getMedicalManagerId().equals(medicalManagerId) && roster.isDeleted() == false)
            .toList();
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
                getValueFromString(dataRow[0]), //rosterId
                getValueFromString(dataRow[1], null, LocalDate::parse), //date
                getValueFromString(dataRow[2], null, Job::valueOf), //job
                getValueFromString(dataRow[3]), //doctorId
                getValueFromString(dataRow[4]), //medicalManagerId
                getValueFromString(dataRow[5], false, Boolean::parseBoolean) //isDeleted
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
