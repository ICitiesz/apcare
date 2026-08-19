package com.islandstudio.apcare.repository;

import com.islandstudio.apcare.entity.data.UserData;

import java.util.Optional;

public interface UserRepository extends BaseRepository<UserData> {
    Optional<UserData> createUser(UserData userData);
    int deleteByUserId(String userId);
    boolean isUserExistById(String uuid);
}
