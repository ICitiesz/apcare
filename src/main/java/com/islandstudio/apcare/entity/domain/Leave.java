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
public class Leave implements SoftDeletable
{
    private final String leaveId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String leaveType;
    private String leaveReason;
    private String leaveStatus;

    /* Foreign keys */
    private final String medicalManagerId;
    private final String doctorId;
    private boolean isDeleted;

    public Leave(String leaveId, LocalDate startDate, LocalDate endDate, String leaveType,
                 String leaveReason, String leaveStatus, String medicalManagerId, String doctorId) 
    {
        this.leaveId = leaveId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.leaveType = leaveType;
        this.leaveReason = leaveReason;
        this.leaveStatus = leaveStatus;
        this.medicalManagerId = medicalManagerId;
        this.doctorId = doctorId;
        this.isDeleted = false;
    }

    public String getLeaveId()
    {
        return leaveId;
    }

    public LocalDate getStartDate()
    {
        return startDate;
    }

    public LocalDate getEndDate()
    {
        return endDate;
    }

    public String getLeaveType()
    {
        return leaveType;
    }

    public String getLeaveReason()
    {
        return leaveReason;
    }

    public String getLeaveStatus()
    {
        return leaveStatus;
    }

    public String getMedicalManagerId()
    {
        return medicalManagerId;
    }

    public String getDoctorId()
    {
        return doctorId;
    }

    public void setStartDate(LocalDate startDate)
    {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate)
    {
        this.endDate = endDate;
    }

    public void setLeaveType(String leaveType)
    {
        this.leaveType = leaveType;
    }

    public void setLeaveReason(String leaveReason)
    {
        this.leaveReason = leaveReason;
    }

    public void setLeaveStatus(String leaveStatus)
    {
        this.leaveStatus = leaveStatus;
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
