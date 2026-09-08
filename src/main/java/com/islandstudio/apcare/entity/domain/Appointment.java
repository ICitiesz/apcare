/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.AppointmentStatus;
import com.islandstudio.apcare.entity.BaseDomainEntityConfiguration;
import com.islandstudio.apcare.entity.data.AppointmentData;
import java.time.LocalDateTime;

/**
 *
 * @author ganho
 */
public class Appointment {
    private final String appointmentId;
    private final String patientId;
    private final String doctorId;
    private LocalDateTime date;
    private AppointmentStatus status;

    public Appointment(String appointmentId, String patientId, String doctorId, LocalDateTime date, AppointmentStatus status) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.status = status;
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

    public static final class DomainEntityConfig extends BaseDomainEntityConfiguration<Appointment, AppointmentData> {

        @Override
        public Appointment toDomainEntity(AppointmentData dataEntity) {
            if (dataEntity == null) {
                return null;
            }

            return new Appointment(
                    dataEntity.getAppointmentId(),
                    dataEntity.getPatientId(),
                    dataEntity.getDoctorId(),
                    dataEntity.getDate(),
                    dataEntity.getStatus()
            );
        }
    }
}
