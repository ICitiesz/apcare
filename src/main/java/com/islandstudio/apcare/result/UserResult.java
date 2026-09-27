package com.islandstudio.apcare.result;

import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.entity.domain.User;

public interface UserResult {
    sealed interface CreateUserResult {
        record Success(User user) implements CreateUserResult {}
        record UserAlreadyExistByEmail(String message) implements CreateUserResult {}
        record UserAlreadyExistByNationalId(String message) implements CreateUserResult {}
        record Error(String errorMessage) implements CreateUserResult {}
    }

    sealed interface UpdateUserResult {
        record Success(User user) implements UpdateUserResult {}
        record UserNotFound(String message) implements UpdateUserResult {}
        record Error(String errorMessage) implements UpdateUserResult {}
    }

    sealed interface DeleteUserResult {
        record Success(String userId, Role role) implements DeleteUserResult {}
        record UserNotFound(String message) implements DeleteUserResult {}
        record Error(String errorMessage) implements DeleteUserResult {}
    }
}
