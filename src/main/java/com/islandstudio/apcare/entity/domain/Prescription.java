/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;
import java.time.LocalDate;

/**
 * JJ
 */
public class Prescription implements SoftDeletable
{
    private final String prescriptionId;
    private LocalDate issueDate;

    /* Foreign keys */
    private final String recordId;
    private final String patientId;
    private final String doctorId;
    private boolean isDeleted;

    public Prescription(String prescriptionId, LocalDate issueDate, String recordId,
                        String patientId, String doctorId) 
    {
        this.prescriptionId = prescriptionId;
        this.issueDate = issueDate;
        this.recordId = recordId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.isDeleted = false;
    }

    public String getPrescriptionId()
    {
        return prescriptionId;
    }

    public LocalDate getIssueDate()
    {
        return issueDate;
    }

    public String getRecordId()
    {
        return recordId;
    }

    public String getPatientId()
    {
        return patientId;
    }

    public String getDoctorId()
    {
        return doctorId;
    }

    public void setIssueDate(LocalDate issueDate)
    {
        this.issueDate = issueDate;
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
