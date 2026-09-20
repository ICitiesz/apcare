package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;

public class Doctor extends User implements SoftDeletable {
   private String doctorId;
    private String specialization;
    private double baseConsultationRate;
    private String qualification;
    private String departmentId;
    private String medicalManagerId;

    private boolean isDeleted;

    public Doctor(String doctorId, String specialization, double baseConsultationRate,
                  String qualification, String userId, boolean isDeleted)
    {
        this(doctorId, specialization, baseConsultationRate, qualification,
                userId, (String) null, (String) null, isDeleted);
    }

    public Doctor(String doctorId, String specialization, double baseConsultationRate,
                  String qualification, String userId, String departmentId,
                  String medicalManagerId, boolean isDeleted)
    {
        super(userId);

        this.doctorId = doctorId;
        this.specialization = specialization;
        this.baseConsultationRate = baseConsultationRate;
        this.qualification = qualification;
        this.departmentId = departmentId;
        this.medicalManagerId = medicalManagerId;
        this.isDeleted = isDeleted;
    }

    public Doctor(String doctorId, String specialization, double baseConsultationRate,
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
        this.isDeleted = isDeleted;
    }

    public Doctor(Doctor doctor, User user)
    {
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
    public Doctor(String doctorId, 
            String departmentId, 
            String medicalManagerId)
    {
        super();
        this.doctorId = doctorId;
        this.departmentId = departmentId;
        this.medicalManagerId = medicalManagerId;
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

    public String getDoctorId()
    {
        return doctorId;
    }

    public void setDoctorId(String doctorId)
    {
        this.doctorId = doctorId;
    }

    public String getSpecialization()
    {
        return specialization;
    }

    public void setSpecialization(String specialization)
    {
        this.specialization = specialization;
    }

    public double getBaseConsultationRate()
    {
        return baseConsultationRate;
    }

    public void setBaseConsultationRate(double baseConsultationRate)
    {
        this.baseConsultationRate = baseConsultationRate;
    }

    public String getQualification()
    {
        return qualification;
    }

    public void setQualification(String qualification)
    {
        this.qualification = qualification;
    }

    public String getDepartmentId()
    {
        return departmentId;
    }

    public void setDepartmentId(String departmentId)
    {
        this.departmentId = departmentId;
    }

    public String getMedicalManagerId()
    {
        return medicalManagerId;
    }

    public void setMedicalManagerId(String medicalManagerId)
    {
        this.medicalManagerId = medicalManagerId;
    }
}
