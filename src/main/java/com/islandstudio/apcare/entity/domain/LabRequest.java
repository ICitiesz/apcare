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
public class LabRequest implements SoftDeletable
{
    private final String requestId;
    private LocalDate requestDate;
    private String priority;
    private String reason;
    private String requestStatus;
    private LocalTime startTime;
    private LocalTime endTime;

    /* Foreign keys */
    private final String patientId;
    private final String doctorId;
    private final String testTypeId;
    private final String recordId;
    private String roomId;
    private boolean isDeleted;

    public LabRequest(String requestId, LocalDate requestDate, String priority, String reason,
                      String requestStatus, LocalTime startTime, LocalTime endTime,
                      String patientId, String doctorId, String testTypeId, String recordId,
                      String roomId) 
    {
        this.requestId = requestId;
        this.requestDate = requestDate;
        this.priority = priority;
        this.reason = reason;
        this.requestStatus = requestStatus;
        this.startTime = startTime;
        this.endTime = endTime;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.testTypeId = testTypeId;
        this.recordId = recordId;
        this.roomId = roomId;
        this.isDeleted = false;
    }

    public String getRequestId()
    {
        return requestId;
    }

    public LocalDate getRequestDate()
    {
        return requestDate;
    }

    public String getPriority()
    {
        return priority;
    }

    public String getReason()
    {
        return reason;
    }

    public String getRequestStatus()
    {
        return requestStatus;
    }

    public LocalTime getStartTime()
    {
        return startTime;
    }

    public LocalTime getEndTime()
    {
        return endTime;
    }

    public String getPatientId()
    {
        return patientId;
    }

    public String getDoctorId()
    {
        return doctorId;
    }

    public String getTestTypeId()
    {
        return testTypeId;
    }

    public String getRecordId()
    {
        return recordId;
    }

    public String getRoomId()
    {
        return roomId;
    }

    public void setRequestDate(LocalDate requestDate)
    {
        this.requestDate = requestDate;
    }

    public void setPriority(String priority)
    {
        this.priority = priority;
    }

    public void setReason(String reason)
    {
        this.reason = reason;
    }

    public void setRequestStatus(String requestStatus)
    {
        this.requestStatus = requestStatus;
    }

    public void setStartTime(LocalTime startTime)
    {
        this.startTime = startTime;
    }

    public void setEndTime(LocalTime endTime)
    {
        this.endTime = endTime;
    }

    public void setRoomId(String roomId)
    {
        this.roomId = roomId;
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
