package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.User;

public interface UserResult {
    sealed interface CreateUserResult {
        record Success(User user) implements CreateUserResult {}
        record UserAlreadyExistByEmail(String message) implements CreateUserResult {}
        record UserAlreadyExistByNationalId(String message) implements CreateUserResult {}
        record Error(String errorMessage) implements CreateUserResult {}
    }
}
