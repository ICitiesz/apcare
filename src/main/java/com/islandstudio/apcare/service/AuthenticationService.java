package com.islandstudio.apcare.service;

import com.islandstudio.apcare.common.UserContext;
import com.islandstudio.apcare.constant.AuthIdentifier;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.entity.data.UserData;
import com.islandstudio.apcare.entity.domain.Admin;
import com.islandstudio.apcare.entity.domain.Patient;
import com.islandstudio.apcare.repository.UserRepository;
import com.islandstudio.apcare.result.AuthenticationResult;

import java.util.Optional;

public final class AuthenticationService {
    /* Repositories */
    private final UserRepository userRepository;

    /* Services */
    private final PatientService patientService;

    public AuthenticationService(UserRepository userRepository, PatientService patientService) {
        this.userRepository = userRepository;
        this.patientService = patientService;
    }

    public AuthenticationResult authenticate(AuthIdentifier authIdentifier, String authKey, String password) {
        Optional<UserData> userDataOptional = switch (authIdentifier) {
            case STAFF -> userRepository.findOneByEmail(authKey);

            case PATIENT -> userRepository.findOneByNationalId(authKey);
        };

        if (userDataOptional.isEmpty()) return new AuthenticationResult.InvalidCredentials();

        UserData userData = userDataOptional.get();

        return switch (authIdentifier) {
            case STAFF -> {
                switch (userData.getRole()) {
                    case ADMIN -> {
                        if (!userData.getPassword().equals(password)) yield new AuthenticationResult.InvalidCredentials();

                        Admin admin = Admin.DomainEntityConfig.getInstance().toDomainEntity(userData);

                        UserContext.getInstance().createContext(admin);

                        yield new AuthenticationResult.Success(Role.ADMIN);
                    }

                    case DOCTOR -> {
                        if (!userData.getPassword().equals(password)) yield new AuthenticationResult.InvalidCredentials();

                        // TODO: Pending implementation

                        yield new AuthenticationResult.Success(Role.DOCTOR);
                    }
                }

                yield new AuthenticationResult.InvalidCredentials();
            }

            case PATIENT -> {
                if (userData.getRole() != Role.PATIENT) yield new AuthenticationResult.InvalidCredentials();

                Optional<Patient> patientOptional = patientService.getPatientByUserId(userData.getUserId());

                if (password.isEmpty()) yield new AuthenticationResult.InvalidCredentials();

                if (patientOptional.isEmpty()) yield new AuthenticationResult.InvalidCredentials();

                UserContext.getInstance().createContext(patientOptional.get());

                yield new AuthenticationResult.Success(Role.PATIENT);
            }

            default -> new AuthenticationResult.Error("Invalid authentication! Please contact admin for inquiries!");
        };
    }
}
