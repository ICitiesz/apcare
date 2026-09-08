package com.islandstudio.apcare.entity.data;

import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;
import com.islandstudio.apcare.utils.DataUtil;

import java.util.Optional;

public final class DoctorData {
    private String doctorId;
    private String specialization;
    private double baseConsultationRate;
    private String qualification;

    /* Foreign Key */
    private String userId;
    private String departmentId;

    /* Foreign Object */
    private UserData userData;
    private DepartmentData departmentData;

    public DoctorData(String doctorId, String specialization, double baseConsultationRate, String qualification, String userId, String departmentId) {
        this.doctorId = doctorId;
        this.specialization = specialization;
        this.baseConsultationRate = baseConsultationRate;
        this.qualification = qualification;
        this.userId = userId;
        this.departmentId = departmentId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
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

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public UserData getUserData() {
        return userData;
    }

    public void setUserData(UserData userData) {
        this.userData = userData;
    }

    public DepartmentData getDepartmentData() {
        return departmentData;
    }

    public void setDepartmentData(DepartmentData departmentData) {
        this.departmentData = departmentData;
    }

    public static final class DataEntityConfig extends BaseDataEntityConfiguration<DoctorData> {
        private static DataEntityConfig INSTANCE;

        private DataEntityConfig() {
        }

        public static DataEntityConfig getInstance() {
            if (INSTANCE == null) {
                INSTANCE = new DataEntityConfig();
            }

            return INSTANCE;
        }

        @Override
        public Optional<DoctorData> toDataEntity(String[] dataRow) {
            if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return Optional.empty();

            DoctorData doctorData = new DoctorData(
                    getValueFromString(dataRow[0]),
                    getValueFromString(dataRow[1]),
                    getValueFromString(dataRow[2], 0.0, Double::parseDouble),
                    getValueFromString(dataRow[3]),
                    getValueFromString(dataRow[4]),
                    getValueFromString(dataRow[5])
            );

            return Optional.of(doctorData);
        }

        @Override
        public String toDataRow(DoctorData dataEntity) {
            return constructDataRow(
                    getValueAsString(dataEntity.doctorId),
                    getValueAsString(dataEntity.specialization),
                    getValueAsString(dataEntity.baseConsultationRate),
                    getValueAsString(dataEntity.qualification),
                    getValueAsString(dataEntity.userId),
                    getValueAsString(dataEntity.departmentId)
            );
        }

        @Override
        public int getDataColumnLength() {
            return 6;
        }
    }
}
