/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.AppointmentStatus;
import com.islandstudio.apcare.persistence.SoftDeletable;
import java.time.LocalDate;
import java.time.LocalDateTime;


public class Appointment implements SoftDeletable{
    private final String appointmentId;
    private final String patientId;
    private final String doctorId;
    private LocalDateTime date;
    private AppointmentStatus status;
    private boolean isDeleted;

    public Appointment(String appointmentId, LocalDateTime date, AppointmentStatus status, String patientId,
                       String doctorId,boolean isDeleted) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.status = status;
        this.isDeleted = isDeleted;
    }

    // Getters
    public String getAppointmentId() { return appointmentId; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public LocalDateTime getDate() { return date; }
    public AppointmentStatus getStatus() { return status; }

    // Setters
    public void setDate(LocalDateTime date) { this.date = date; }
    public void setStatus(AppointmentStatus status) { this.status = status; }

    @Override
    public boolean isDeleted(){
        return this.isDeleted;
    }
    
    @Override
    public void setDeleted(boolean deleted) {
        this.isDeleted = deleted;
    }
}
