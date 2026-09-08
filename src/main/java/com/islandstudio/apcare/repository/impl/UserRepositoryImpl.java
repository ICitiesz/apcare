package com.islandstudio.apcare.repository.impl;

import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;
import com.islandstudio.apcare.entity.data.UserData;
import com.islandstudio.apcare.repository.UserRepository;

import java.io.File;
import java.util.Optional;

public final class UserRepositoryImpl extends BaseRepositoryImpl<UserData> implements UserRepository {
    public UserRepositoryImpl(File persistenceFile, BaseDataEntityConfiguration<UserData> dataEntityConfiguration) {
        super(persistenceFile, dataEntityConfiguration);
    }

    @Override
    public Optional<UserData> createUser(UserData userData) {
        return this.insertAndReturn(userData);
    }

    @Override
    public Optional<UserData> findOneByNationalId(String nationalId) {
        return this.findBy(userData -> userData.getNationalId() != null && userData.getNationalId().equals(nationalId));
    }

    @Override
    public Optional<UserData> findOneByEmail(String email) {
        return this.findBy(userData -> userData.getEmail() != null && userData.getEmail().equals(email));
    }

    @Override
    public int deleteByUserId(String userId) {
        return this.deleteBy(userData -> userData.getUserId().equals(userId));
    }

    @Override
    public boolean isUserExistById(String uuid) {
        return this.isExistBy(userData -> userData.getUserId().toLowerCase().equals(uuid));
    }
}
