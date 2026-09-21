/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.entity.domain.TestType;
import com.islandstudio.apcare.utils.DataUtil;
import java.io.File;

/**
 * Handles TestType records in a text file.
 */
public final class TestTypePersistenceHandler extends BasePersistenceHandler<TestType>
{
    public TestTypePersistenceHandler(File persistenceFile)
    {
        super(persistenceFile);
    }

    @Override
    protected String getId(TestType entity)
    {
        return entity.getTestTypeId();
    }

    @Override
    protected int getDataColumnLength()
    {
        return 7;
    }

    @Override
    protected TestType fromDataRow(String[] dataRow)
    {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength()))
        {
            return null;
        }

        TestType testType = new TestType(
                getValueFromString(dataRow[0]), // testTypeId
                getValueFromString(dataRow[1]), // name
                getValueFromString(dataRow[2]), // category
                getValueFromString(dataRow[3]), // description
                getValueFromString(dataRow[4], 0, Integer::parseInt), // durationMinutes
                getValueFromString(dataRow[5], 0.0, Double::parseDouble) // fee
        );
        testType.setDeleted(getValueFromString(dataRow[6], false, Boolean::parseBoolean)); // isDeleted

        return testType;
    }

    @Override
    protected String toDataRow(TestType entity)
    {
        return constructDataRow(
                getValueAsString(entity.getTestTypeId()),
                getValueAsString(entity.getName()),
                getValueAsString(entity.getCategory()),
                getValueAsString(entity.getDescription()),
                getValueAsString(entity.getDurationMinutes()),
                getValueAsString(entity.getFee()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(TestType entity)
    {
    }
}
