package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.entity.domain.Medicine;
import com.islandstudio.apcare.utils.DataUtil;
import java.io.File;

public final class MedicinePersistenceHandler extends BasePersistenceHandler<Medicine>
{
    public MedicinePersistenceHandler(File persistenceFile)
    {
        super(persistenceFile);
    }

    @Override
    protected String getId(Medicine entity)
    {
        return entity.getMedicineId();
    }

    @Override
    protected int getDataColumnLength()
    {
        return 9;
    }

    @Override
    protected Medicine fromDataRow(String[] dataRow)
    {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength()))
        {
            return null;
        }

        Medicine medicine = new Medicine(
                getValueFromString(dataRow[0]), // medicineId
                getValueFromString(dataRow[1]), // name
                getValueFromString(dataRow[2]), // function
                getValueFromString(dataRow[3]), // dosage
                getValueFromString(dataRow[4]), // frequency
                getValueFromString(dataRow[5]), // duration
                getValueFromString(dataRow[6], 0.0, Double::parseDouble), // cost
                getValueFromString(dataRow[7], 0.0, Double::parseDouble) // unitPrice
        );
        medicine.setDeleted(getValueFromString(dataRow[8], false, Boolean::parseBoolean));
        return medicine;
    }

    @Override
    protected String toDataRow(Medicine entity)
    {
        return constructDataRow(
                getValueAsString(entity.getMedicineId()),
                getValueAsString(entity.getName()),
                getValueAsString(entity.getFunction()),
                getValueAsString(entity.getDosage()),
                getValueAsString(entity.getFrequency()),
                getValueAsString(entity.getDuration()),
                getValueAsString(entity.getCost()),
                getValueAsString(entity.getUnitPrice()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(Medicine entity)
    {
    }
}
