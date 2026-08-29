package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.User;

public final class UserResult {
    public sealed interface CreateUserResult {
        record Success(User user) implements CreateUserResult {}
        record UserAlreadyExist(String uuid) implements CreateUserResult {}
        record Error(String errorMessage) implements CreateUserResult {}
    }
}
