package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.User;

public interface UserResult {
    sealed interface CreateUserResult {
        record Success(User user) implements CreateUserResult {}
        record UserAlreadyExist(String uuid) implements CreateUserResult {}
        record Error(String errorMessage) implements CreateUserResult {}
    }
}
