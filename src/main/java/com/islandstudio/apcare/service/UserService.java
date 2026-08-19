package com.islandstudio.apcare.service;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.entity.data.UserData;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.repository.UserRepository;
import com.islandstudio.apcare.result.UserResult;

import java.util.Optional;
import java.util.UUID;

public final class UserService {
    /* Repositories */
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResult.CreateUserResult createUser(
            String fullName,
            String nationalId,
            Gender gender,
            String contactNum,
            String email,
            String password,
            Role role
    ) {
        String newUserId = UUID.randomUUID().toString().toLowerCase();

        while (userRepository.isUserExistById(newUserId)) {
            newUserId = UUID.randomUUID().toString().toLowerCase();
        }

        UserData newUserData = new UserData(
                newUserId,
                fullName,
                nationalId,
                gender,
                contactNum,
                email,
                password,
                role,
                true
        );

        Optional<UserData> result = userRepository.createUser(newUserData);

        if (result.isPresent()) {
            return new UserResult.CreateUserResult.Success(new User.DomainEntityConfig().toDomainEntity(result.get()));
        }


        return new UserResult.CreateUserResult.Error("Could not create user!");
    }
}
