/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.constant.AppointmentStatus;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Appointment;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public final class AppointmentPersistenceHandler extends BasePersistenceHandler<Appointment> {

    public AppointmentPersistenceHandler(File persistenceFile) {
        super(persistenceFile);
    }

    public synchronized Appointment createAppointment(LocalDateTime date, AppointmentStatus status,
                                                       String patientId, String doctorId) {

        String appointmentId = AppContext.getContext().getIdCounterManager().getNextSequenceAppointmentId();

        Appointment appointment = new Appointment(
                appointmentId,
                date,
                status,
                patientId,
                doctorId,
                false
        );

        save(appointment, false);
        return appointment;
    }
    
    public synchronized boolean hasPatientBookedDoctorOnDate(String patientId, String doctorId, LocalDate date) {
    return getAll().stream()
            .filter(app -> !app.isDeleted()) 
            .filter(app -> app.getStatus() != AppointmentStatus.CANCELLED) 
            .filter(app -> app.getPatientId().equals(patientId)) 
            .filter(app -> app.getDoctorId().equals(doctorId))   
            .filter(app -> app.getDate() != null && app.getDate().toLocalDate().equals(date)) 
            .findAny()
            .isPresent();
}


    public synchronized List<Appointment> getAppointmentsByPatientId(String patientId) {
        return getAll().stream()
                .filter(appointment -> !appointment.isDeleted() && appointment.getPatientId().equals(patientId))
                .collect(Collectors.toList());
    }


    public synchronized List<Appointment> getAppointmentsByDoctorId(String doctorId) {
        return getAll().stream()
                .filter(appointment -> !appointment.isDeleted() && appointment.getDoctorId().equals(doctorId))
                .collect(Collectors.toList());
    }

    public synchronized Appointment updateAppointmentStatus(String appointmentId, AppointmentStatus newStatus) {
        Appointment appointment = getById(appointmentId);

        if (appointment == null) return null;

        appointment.setStatus(newStatus);
        save(appointment, true);

        return appointment;
    }

    @Override
    protected String getId(Appointment entity) {
        return entity.getAppointmentId();
    }

    @Override
    protected int getDataColumnLength() {
        return 6;
    }

    @Override
    protected Appointment fromDataRow(String[] dataRow) {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return null;

        return new Appointment(
                getValueFromString(dataRow[0]),                           // appointmentId (String)
                getValueFromString(dataRow[1], null, LocalDateTime::parse),// date (LocalDateTime)
                getValueFromString(dataRow[2], null, AppointmentStatus::fromString), // status (AppointmentStatus)
                getValueFromString(dataRow[3]),                           // patientId (String)
                getValueFromString(dataRow[4]),                           // doctorId (String)
                getValueFromString(dataRow[5], false, Boolean::parseBoolean) // isDeleted (boolean)
        );
    }

    @Override
    protected String toDataRow(Appointment entity) {
        return constructDataRow(
                getValueAsString(entity.getAppointmentId()),
                getValueAsString(entity.getDate()),
                getValueAsString(entity.getStatus()),
                getValueAsString(entity.getPatientId()),
                getValueAsString(entity.getDoctorId()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(Appointment entity) {
        

    }
}