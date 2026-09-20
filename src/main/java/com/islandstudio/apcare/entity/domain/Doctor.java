package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;

public class Doctor extends User implements SoftDeletable {
    private String doctorId;
    private String specialization;
    private double baseConsultationRate;
    private String qualification;
    private String departmentId;
    private String medicalManagerId; // Foreign key

    private boolean isDeleted;

    public Doctor(String doctorId, String specialization, double baseConsultationRate, String qualification, String departmentId, String userId, String medicalManagerId, boolean isDeleted) {
        super(userId);

        this.doctorId = doctorId;
        this.specialization = specialization;
        this.baseConsultationRate = baseConsultationRate;
        this.qualification = qualification;
        this.departmentId = departmentId;
        this.isDeleted = isDeleted;
        this.medicalManagerId = medicalManagerId;
    }

    public Doctor(Doctor doctor, User user) {
        super(user);

        this.doctorId = doctor.getDoctorId();
        this.specialization = doctor.getSpecialization();
        this.baseConsultationRate = doctor.getBaseConsultationRate();
        this.qualification = doctor.getQualification();
        this.departmentId = doctor.getDepartmentId();
        this.medicalManagerId = doctor.getMedicalManagerId();
    }

    @Override
    public boolean isDeleted() {
        return isDeleted;
    }

    @Override
    public void setDeleted(boolean deleted) {
        this.isDeleted = deleted;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public double getBaseConsultationRate() {
        return baseConsultationRate;
    }

    public void setBaseConsultationRate(double baseConsultationRate) {
        this.baseConsultationRate = baseConsultationRate;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    
    public String getDepartmentId(){
        return departmentId;
    }
    
    public void setDepartmentId(){
        this.departmentId = departmentId;
    }
    
    public void setMedicalManagerId(String medicalMangerId) {
        this.medicalManagerId = medicalManagerId;
    }

    public String getMedicalManagerId() {
        return medicalManagerId;
    }
}
