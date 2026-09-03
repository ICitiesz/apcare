package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.entity.BaseDomainEntityConfiguration;
import com.islandstudio.apcare.entity.data.PatientData;
import com.islandstudio.apcare.entity.data.UserData;

public class Patient extends User {
    private final String patientId;
    private String emergencyContact;

    public Patient(String patientId, String emergencyContact, UserData userData) {
        super(userData);

        this.patientId = patientId;
        this.emergencyContact = emergencyContact;
    }

    public Patient() {
        super();
        this.patientId = null;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public static final class DomainEntityConfig extends BaseDomainEntityConfiguration<Patient, PatientData> {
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
        public Patient toDomainEntity(PatientData dataEntity) {
            return new Patient(
                    dataEntity.getPatientId(),
                    dataEntity.getEmergencyContact(),
                    dataEntity.getUserData()
            );
        }
    }
}
