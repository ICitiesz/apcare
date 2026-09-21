package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.entity.domain.PrescriptionDetail;
import com.islandstudio.apcare.utils.DataUtil;
import java.io.File;

public final class PrescriptionDetailPersistenceHandler extends BasePersistenceHandler<PrescriptionDetail>
{
    public PrescriptionDetailPersistenceHandler(File persistenceFile)
    {
        super(persistenceFile);
    }

    @Override
    protected String getId(PrescriptionDetail entity)
    {
        return entity.getPrescriptionDetailId();
    }

    @Override
    protected int getDataColumnLength()
    {
        return 8;
    }

    @Override
    protected PrescriptionDetail fromDataRow(String[] dataRow)
    {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength()))
        {
            return null;
        }

        PrescriptionDetail detail = new PrescriptionDetail(
                getValueFromString(dataRow[0]), // prescriptionDetailId
                getValueFromString(dataRow[1]), // name
                getValueFromString(dataRow[2]), // dosage
                getValueFromString(dataRow[3]), // frequency
                getValueFromString(dataRow[4]), // duration
                getValueFromString(dataRow[5]), // medicineId
                getValueFromString(dataRow[6]) // prescriptionId
        );
        detail.setDeleted(getValueFromString(dataRow[7], false, Boolean::parseBoolean));
        return detail;
    }

    @Override
    protected String toDataRow(PrescriptionDetail entity)
    {
        return constructDataRow(
                getValueAsString(entity.getPrescriptionDetailId()),
                getValueAsString(entity.getName()),
                getValueAsString(entity.getDosage()),
                getValueAsString(entity.getFrequency()),
                getValueAsString(entity.getDuration()),
                getValueAsString(entity.getMedicineId()),
                getValueAsString(entity.getPrescriptionId()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(PrescriptionDetail entity)
    {
    }
}
