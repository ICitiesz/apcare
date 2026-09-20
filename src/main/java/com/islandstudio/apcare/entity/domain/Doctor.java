package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;

public class Doctor extends User implements SoftDeletable
{
    private String doctorId;
    private String specialization;
    private double baseConsultationRate;
    private String qualification;
    private String departmentId;
    private String managerId;

    private boolean isDeleted;

    public Doctor(String doctorId, String specialization, double baseConsultationRate,
                  String qualification, String userId, boolean isDeleted)
    {
        this(doctorId, specialization, baseConsultationRate, qualification,
                userId, (String) null, (String) null, isDeleted);
    }

    public Doctor(String doctorId, String specialization, double baseConsultationRate,
                  String qualification, String userId, String departmentId,
                  String managerId, boolean isDeleted)
    {
        super(userId);

        this.doctorId = doctorId;
        this.specialization = specialization;
        this.baseConsultationRate = baseConsultationRate;
        this.qualification = qualification;
        this.departmentId = departmentId;
        this.managerId = managerId;
        this.isDeleted = isDeleted;
    }

    public Doctor(String doctorId, String specialization, double baseConsultationRate,
                  String qualification, String departmentId, String managerId,
                  User user, boolean isDeleted)
    {
        super(user);

        this.doctorId = doctorId;
        this.specialization = specialization;
        this.baseConsultationRate = baseConsultationRate;
        this.qualification = qualification;
        this.departmentId = departmentId;
        this.managerId = managerId;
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
        this.managerId = doctor.managerId;
        this.isDeleted = doctor.isDeleted;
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

    public String getManagerId()
    {
        return managerId;
    }

    public void setManagerId(String managerId)
    {
        this.managerId = managerId;
    }
}
