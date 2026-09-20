package com.islandstudio.apcare.entity.data;

import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;
import com.islandstudio.apcare.utils.DataUtil;

import java.util.Optional;

public final class DepartmentData {
    private String departmentId;
    private String name;
    private String description;

    /* Foreign Key */
    private String medicalManagerId; // Nullable

    /* Foreign Object */
    private MedicalManagerData medicalManagerData;

    public DepartmentData(String departmentId, String name, String description, String medicalManagerId) {
        this.departmentId = departmentId;
        this.name = name;
        this.description = description;
        this.medicalManagerId = medicalManagerId;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMedicalManagerId() {
        return medicalManagerId;
    }

    public void setMedicalManagerId(String medicalManagerId) {
        this.medicalManagerId = medicalManagerId;
    }

    public MedicalManagerData getManagerData() {
        return medicalManagerData;
    }

    public void setManagerData(MedicalManagerData medicalManagerData) {
        this.medicalManagerData = medicalManagerData;
    }

    public static final class DataEntityConfig extends BaseDataEntityConfiguration<DepartmentData> {

        @Override
        public Optional<DepartmentData> toDataEntity(String[] dataRow) {
            if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return Optional.empty();

            DepartmentData departmentData = new DepartmentData(
                    getValueFromString(dataRow[0]),
                    getValueFromString(dataRow[1]),
                    getValueFromString(dataRow[2]),
                    getValueFromString(dataRow[3])
            );

            return Optional.of(departmentData);
        }

        @Override
        public String toDataRow(DepartmentData dataEntity) {
            return constructDataRow(
                    getValueAsString(dataEntity.departmentId),
                    getValueAsString(dataEntity.name),
                    getValueAsString(dataEntity.description),
                    getValueAsString(dataEntity.medicalManagerId)
            );
        }

        @Override
        public int getDataColumnLength() {
            return 4;
        }
    }
}
