package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;

public class Medicine implements SoftDeletable
{
    private final String medicineId;
    private String name;
    private String function;
    private String dosage;
    private String frequency;
    private String duration;
    private double cost;
    private double unitPrice;
    private boolean isDeleted;

    public Medicine(String medicineId, String name, String function, String dosage,
                    String frequency, String duration, double cost, double unitPrice)
    {
        this.medicineId = medicineId;
        this.name = name;
        this.function = function;
        this.dosage = dosage;
        this.frequency = frequency;
        this.duration = duration;
        this.cost = cost;
        this.unitPrice = unitPrice;
        this.isDeleted = false;
    }

    public String getMedicineId()
    {
        return medicineId;
    }

    public String getName()
    {
        return name;
    }

    public String getFunction()
    {
        return function;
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

    public double getCost()
    {
        return cost;
    }

    public double getUnitPrice()
    {
        return unitPrice;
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
