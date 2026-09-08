package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.entity.BaseDomainEntityConfiguration;
import com.islandstudio.apcare.entity.data.DoctorData;
import com.islandstudio.apcare.entity.data.UserData;

public class Doctor extends User {
    private String doctorId;
    private String specialization;
    private double baseConsultationRate;
    private String qualification;

    public Doctor(String doctorId, String specialization, double baseConsultationRate, String qualification, UserData userData) {
        super(userData);

        this.doctorId = doctorId;
        this.specialization = specialization;
        this.baseConsultationRate = baseConsultationRate;
        this.qualification = qualification;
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

    public static final class DomainEntityConfig extends BaseDomainEntityConfiguration<Doctor, DoctorData> {
        private static DomainEntityConfig INSTANCE;

        private DomainEntityConfig() {
        }

        public static DomainEntityConfig getInstance() {
            if (INSTANCE == null) {
                INSTANCE = new DomainEntityConfig();
            }

            return INSTANCE;
        }

        @Override
        public Doctor toDomainEntity(DoctorData dataEntity) {
            return new Doctor(
                    dataEntity.getDoctorId(),
                    dataEntity.getSpecialization(),
                    dataEntity.getBaseConsultationRate(),
                    dataEntity.getQualification(),
                    dataEntity.getUserData()
            );
        }
    }
}
