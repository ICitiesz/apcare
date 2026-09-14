/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;

/**
 * JJ
 */
public class TestType implements SoftDeletable
{
    private final String testTypeId;
    private String name;
    private String category;
    private String description;
    private int durationMinutes;
    private double fee;
    private boolean isDeleted;

    public TestType(String testTypeId, String name, String category, String description,
                    int durationMinutes, double fee) 
    {
        this.testTypeId = testTypeId;
        this.name = name;
        this.category = category;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.fee = fee;
        this.isDeleted = false;
    }

    public String getTestTypeId()
    {
        return testTypeId;
    }

    public String getName()
    {
        return name;
    }

    public String getCategory()
    {
        return category;
    }

    public String getDescription()
    {
        return description;
    }

    public int getDurationMinutes()
    {
        return durationMinutes;
    }

    public double getFee()
    {
        return fee;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setCategory(String category)
    {
        this.category = category;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public void setDurationMinutes(int durationMinutes)
    {
        this.durationMinutes = durationMinutes;
    }

    public void setFee(double fee)
    {
        this.fee = fee;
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
