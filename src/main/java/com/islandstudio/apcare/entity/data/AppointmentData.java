package com.islandstudio.apcare.entity.data;

import com.islandstudio.apcare.constant.AppointmentStatus;
import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;
import com.islandstudio.apcare.utils.DataUtil;

import java.time.LocalDateTime;
import java.util.Optional;

public final class AppointmentData {
    private String appointmentId;
    private LocalDateTime date;
    private AppointmentStatus status;

    /* Foreign Key */
    private String patientId;
    private String doctorId;

    /* Foreign Object */
    private PatientData patientData;
    private DoctorData doctorData;

    public AppointmentData(String appointmentId, LocalDateTime date, AppointmentStatus status, String patientId, String doctorId) {
        this.appointmentId = appointmentId;
        this.date = date;
        this.status = status;
        this.patientId = patientId;
        this.doctorId = doctorId;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public PatientData getPatientData() {
        return patientData;
    }

    public void setPatientData(PatientData patientData) {
        this.patientData = patientData;
    }

    public DoctorData getDoctorData() {
        return doctorData;
    }

    public void setDoctorData(DoctorData doctorData) {
        this.doctorData = doctorData;
    }

    public static final class DataEntityConfig extends BaseDataEntityConfiguration<AppointmentData> {

        @Override
        public Optional<AppointmentData> toDataEntity(String[] dataRow) {
            if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return Optional.empty();

            AppointmentData appointmentData = new AppointmentData(
                    getValueFromString(dataRow[0]),
                    getValueFromString(dataRow[1], LocalDateTime.now(), LocalDateTime::parse),
                    getValueFromString(dataRow[2], null, AppointmentStatus::valueOf),
                    getValueFromString(dataRow[3]),
                    getValueFromString(dataRow[4])
            );

            return Optional.of(appointmentData);
        }

        @Override
        public String toDataRow(AppointmentData dataEntity) {
            return constructDataRow(
                    getValueAsString(dataEntity.appointmentId),
                    getValueAsString(dataEntity.date), // TODO: Need date format
                    getValueAsString(dataEntity.status),
                    getValueAsString(dataEntity.patientId),
                    getValueAsString(dataEntity.doctorId)
            );
        }

        @Override
        public int getDataColumnLength() {
            return 5;
        }
    }
}
