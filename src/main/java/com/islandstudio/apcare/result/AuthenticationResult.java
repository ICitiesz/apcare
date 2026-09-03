package com.islandstudio.apcare.result;

import com.islandstudio.apcare.constant.Role;

public sealed interface AuthenticationResult permits
        AuthenticationResult.Success,
        AuthenticationResult.InvalidCredentials,
        AuthenticationResult.Error

{
    record Success(Role role) implements AuthenticationResult {}
    record InvalidCredentials() implements AuthenticationResult {}
    record Error(String errorMessage) implements AuthenticationResult {}
}
