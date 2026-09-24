package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.Specialization;
import com.islandstudio.apcare.persistence.SoftDeletable;

public class Doctor extends User implements SoftDeletable {
    private String doctorId;
    private Specialization specialization;
    private double baseConsultationRate;
    private String qualification;
    private String departmentId;  // Foreign key
    private String medicalManagerId;  // Foreign key

    private boolean isDeleted;

    public Doctor(
            String doctorId,
            Specialization specialization,
            double baseConsultationRate,
            String qualification,
            String departmentId,
            String medicalManagerId,
            String userId,
            boolean isDeleted
    ) {
        super(userId);

        this.doctorId = doctorId;
        this.specialization = specialization;
        this.baseConsultationRate = baseConsultationRate;
        this.qualification = qualification;
        this.departmentId = departmentId;
        this.medicalManagerId = medicalManagerId;
        this.isDeleted = isDeleted;
    }

    public Doctor(String doctorId, Specialization specialization, double baseConsultationRate,
                  String qualification, String departmentId, String medicalManagerId,
                  User user, boolean isDeleted)
    {
        super(user);

        this.doctorId = doctorId;
        this.specialization = specialization;
        this.baseConsultationRate = baseConsultationRate;
        this.qualification = qualification;
        this.departmentId = departmentId;
        this.medicalManagerId = medicalManagerId;
    }

    public Doctor(Doctor doctor, User user) {
        super(user);

        this.doctorId = doctor.doctorId;
        this.specialization = doctor.specialization;
        this.baseConsultationRate = doctor.baseConsultationRate;
        this.qualification = doctor.qualification;
        this.departmentId = doctor.departmentId;
        this.medicalManagerId = doctor.medicalManagerId;
        this.isDeleted = doctor.isDeleted;
    }

    // Used to assign department
    public Doctor(Doctor doctor,
                  String departmentId)
    {
        super(doctor.getUserId(), 
                doctor.getFullName(), 
                doctor.getNationalId(), 
                doctor.getGender(), 
                doctor.getContactNum(), 
                doctor.getEmail(), 
                doctor.getPassword(), 
                doctor.getRole(),
                doctor.isActive(), 
                doctor.isDeleted());
        this.doctorId = doctor.getDoctorId();
        this.specialization = doctor.getSpecialization();
        this.baseConsultationRate = doctor.getBaseConsultationRate();
        this.qualification = doctor.getQualification();
        this.departmentId = departmentId;
        this.medicalManagerId = doctor.getMedicalManagerId();
        this.isDeleted = doctor.isDeleted();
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

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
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

    public void setMedicalManagerId(String medicalManagerId) {
        this.medicalManagerId = medicalManagerId;
    }

    public String getMedicalManagerId() {
        return medicalManagerId;
    }

    public String getDepartmentId()
    {
        return departmentId;
    }

    public void setDepartmentId(String departmentId)
    {
        this.departmentId = departmentId;
    }
}
