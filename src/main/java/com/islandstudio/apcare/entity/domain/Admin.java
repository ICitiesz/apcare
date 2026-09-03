package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.entity.BaseDomainEntityConfiguration;
import com.islandstudio.apcare.entity.data.UserData;

public class Admin extends User {
    public Admin(UserData userData) {
        super(userData);
    }

    public static final class DomainEntityConfig extends BaseDomainEntityConfiguration<Admin, UserData> {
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
        public Admin toDomainEntity(UserData dataEntity) {
            return new Admin(dataEntity);
        }
    }
}
