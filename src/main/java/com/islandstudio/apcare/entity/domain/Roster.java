package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.Job;
import com.islandstudio.apcare.persistence.SoftDeletable;
import java.time.LocalDate;



public class Roster implements SoftDeletable{
    private final String rosterId;
    private LocalDate date;
    private Job job;
    private String doctorId;
    private final String medicalManagerId;
    private boolean isDeleted;
    

    public Roster(String rosterId, 
            LocalDate date,  
            Job job, 
            Doctor doctor, 
            MedicalManager medicalManager,
            boolean isDeleted){
        this.rosterId = rosterId;
        this.date = date;
        this.job = job;
        this.doctorId = doctor.getDoctorId();
        this.medicalManagerId = medicalManager.getMedicalManagerId();
        this.isDeleted = isDeleted;
    }
    
    public Roster(String rosterId, 
            LocalDate date,  
            Job job, 
            String doctorId, 
            String medicalManagerId,
            boolean isDeleted){
        this.rosterId = rosterId;
        this.date = date;
        this.job = job;
        this.doctorId = doctorId;
        this.medicalManagerId = medicalManagerId;
        this.isDeleted = isDeleted;
    }
    
    public String getRosterId(){
        return rosterId;
    }
    
    public LocalDate getDate(){
        return date;
    }
    
    public void setDate(LocalDate date){
        this.date = date;
    }
    
    public Job getJob(){
        return job;
    }
    
    public void setJob(Job job){
        this.job = job;
    }
    
    public String getDoctorId(){
        return doctorId;
    }
    
    public void setDoctorId(String doctorId){
        this.doctorId = doctorId;
    }
    
    public String getMedicalManagerId(){
        return medicalManagerId;
    }
        
    @Override
    public boolean isDeleted() {
        return isDeleted;
    }

    @Override
    public void setDeleted(boolean deleted) {
        this.isDeleted = deleted;
    }

}
