package com.islandstudio.apcare.core;

import com.islandstudio.apcare.constant.AuthIdentifier;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.entity.domain.*;
import com.islandstudio.apcare.persistence.PatientPersistenceHandler;
import com.islandstudio.apcare.persistence.UserPersistenceHandler;
import com.islandstudio.apcare.result.AuthenticationResult;

public final class AuthenticationHandler {
    private final UserPersistenceHandler userPersistenceHandler;
    private final PatientPersistenceHandler patientPersistenceHandler;

    public AuthenticationHandler(UserPersistenceHandler userPersistenceHandler, PatientPersistenceHandler patientPersistenceHandler) {
        this.userPersistenceHandler = userPersistenceHandler;
        this.patientPersistenceHandler = patientPersistenceHandler;
    }

    public AuthenticationResult authenticate(AuthIdentifier authIdentifier, String authKey, String password) {
        User user = switch (authIdentifier) {
            case STAFF -> userPersistenceHandler.getUserByEmail(authKey);

            case PATIENT -> userPersistenceHandler.getUserByNationalId(authKey);
        };

        if (user == null) return new AuthenticationResult.InvalidCredentials();

        return switch (authIdentifier) {
            case STAFF -> {
                switch (user.getRole()) {
                    case ADMIN -> {
                        if (!user.getPassword().equals(password)) yield new AuthenticationResult.InvalidCredentials();

                        Admin admin = new Admin(user);

                        UserContext.getInstance().createContext(admin);

                        yield new AuthenticationResult.Success(Role.ADMIN, user.isActive(), user.isDeleted());
                    }

                    case DOCTOR -> {
                        if (!user.getPassword().equals(password)) yield new AuthenticationResult.InvalidCredentials();

                        Doctor doctor = AppContext.getContext().getDoctorPersistenceHandler().getDoctorByUserId(user.getUserId());

                        if (doctor == null) {
                            yield new AuthenticationResult.InvalidCredentials();
                        }

                        UserContext.getInstance().createContext(doctor);

                        yield new AuthenticationResult.Success(Role.DOCTOR, user.isActive(), user.isDeleted());
                    }

                    case MEDICAL_MANAGER -> {
                        if (!user.getPassword().equals(password)) yield new AuthenticationResult.InvalidCredentials();

                        MedicalManager medicalManager = AppContext.getContext().getMedicalManagerPersistenceHandler().getMedicalManagerByUserId(user.getUserId());

                        UserContext.getInstance().createContext(medicalManager);

                        yield new AuthenticationResult.Success(Role.MEDICAL_MANAGER, user.isActive(), user.isDeleted());
                    }
                }

                yield new AuthenticationResult.InvalidCredentials();
            }

            case PATIENT -> {
                if (user.getRole() != Role.PATIENT) yield new AuthenticationResult.InvalidCredentials();

                Patient patient = patientPersistenceHandler.getPatientByUserId(user.getUserId());

                if (password.isEmpty()) yield new AuthenticationResult.InvalidCredentials();

                if (patient == null) yield new AuthenticationResult.InvalidCredentials();

                UserContext.getInstance().createContext(patient);
                yield new AuthenticationResult.Success(Role.PATIENT, user.isActive(), user.isDeleted());
            }

            default -> new AuthenticationResult.Error("Invalid authentication! Please contact admin for inquiries!");
        };
    }
}
