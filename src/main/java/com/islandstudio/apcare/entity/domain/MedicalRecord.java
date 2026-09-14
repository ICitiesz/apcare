/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * JJ
 */
public class MedicalRecord implements SoftDeletable
{
    private final String recordId;
    private LocalDate recordDate;
    private LocalTime recordTime;
    private String vitalSigns;
    private String diagnosis;
    private String consultationNotes;

    /* Foreign keys */
    private final String appointmentId;
    private final String patientId;
    private final String doctorId;
    private boolean isDeleted;

    public MedicalRecord(String recordId, LocalDate recordDate, LocalTime recordTime,
                         String vitalSigns, String diagnosis, String consultationNotes,
                         String appointmentId, String patientId, String doctorId) 
    {
        this.recordId = recordId;
        this.recordDate = recordDate;
        this.recordTime = recordTime;
        this.vitalSigns = vitalSigns;
        this.diagnosis = diagnosis;
        this.consultationNotes = consultationNotes;
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.isDeleted = false;
    }

    public String getRecordId()
    {
        return recordId;
    }

    public LocalDate getRecordDate()
    {
        return recordDate;
    }

    public LocalTime getRecordTime()
    {
        return recordTime;
    }

    public String getVitalSigns()
    {
        return vitalSigns;
    }

    public String getDiagnosis()
    {
        return diagnosis;
    }

    public String getConsultationNotes()
    {
        return consultationNotes;
    }

    public String getAppointmentId()
    {
        return appointmentId;
    }

    public String getPatientId()
    {
        return patientId;
    }

    public String getDoctorId()
    {
        return doctorId;
    }

    public void setRecordDate(LocalDate recordDate)
    {
        this.recordDate = recordDate;
    }

    public void setRecordTime(LocalTime recordTime)
    {
        this.recordTime = recordTime;
    }

    public void setVitalSigns(String vitalSigns)
    {
        this.vitalSigns = vitalSigns;
    }

    public void setDiagnosis(String diagnosis)
    {
        this.diagnosis = diagnosis;
    }

    public void setConsultationNotes(String consultationNotes)
    {
        this.consultationNotes = consultationNotes;
    }

    @Override
    public boolean isDeleted()
    {
        return isDeleted;
    }

    @Override
    public void setDeleted(boolean deleted)
    {
        this.isDeleted = deleted;
    }
}
