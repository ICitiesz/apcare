package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;

public class PrescriptionDetail implements SoftDeletable
{
    private final String prescriptionDetailId;
    private String name;
    private String dosage;
    private String frequency;
    private String duration;
    private final String medicineId;
    private final String prescriptionId;
    private boolean isDeleted;

    public PrescriptionDetail(String prescriptionDetailId, String name, String dosage,
                              String frequency, String duration, String medicineId,
                              String prescriptionId)
    {
        this.prescriptionDetailId = prescriptionDetailId;
        this.name = name;
        this.dosage = dosage;
        this.frequency = frequency;
        this.duration = duration;
        this.medicineId = medicineId;
        this.prescriptionId = prescriptionId;
        this.isDeleted = false;
    }

    public String getPrescriptionDetailId()
    {
        return prescriptionDetailId;
    }

    public String getName()
    {
        return name;
    }

    public String getDosage()
    {
        return dosage;
    }

    public String getFrequency()
    {
        return frequency;
    }

    public String getDuration()
    {
        return duration;
    }

    public String getMedicineId()
    {
        return medicineId;
    }

    public String getPrescriptionId()
    {
        return prescriptionId;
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
