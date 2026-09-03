package com.islandstudio.apcare.common;

import com.islandstudio.apcare.constant.io.PersistenceFile;
import com.islandstudio.apcare.entity.data.PatientData;
import com.islandstudio.apcare.entity.data.UserData;
import com.islandstudio.apcare.repository.PatientRepository;
import com.islandstudio.apcare.repository.UserRepository;
import com.islandstudio.apcare.repository.impl.PatientRepositoryImpl;
import com.islandstudio.apcare.repository.impl.UserRepositoryImpl;
import com.islandstudio.apcare.service.AuthenticationService;
import com.islandstudio.apcare.service.IdCounterService;
import com.islandstudio.apcare.service.PatientService;
import com.islandstudio.apcare.service.UserService;

/***
 * This is an App Context which contains all singleton services
 */
public final class AppContext {
    private static AppContext context;

    /* Services */
    private final IdCounterService idCounterService;
    private final UserService userService;
    private final PatientService patientService;
    private final AuthenticationService authenticationService;

    private AppContext() {
        /* Repositories */
        UserRepository userRepository = new UserRepositoryImpl(PersistenceFile.USER.getPersistenceFile(), new UserData.DataEntityConfig());
        PatientRepository patientRepository = new PatientRepositoryImpl(PersistenceFile.PATIENT.getPersistenceFile(), new PatientData.DataEntityConfig());

        /* Service initialization */
        this.idCounterService = new IdCounterService(patientRepository);
        this.userService = new UserService(userRepository);
        this.patientService = new PatientService(patientRepository, userRepository, this.idCounterService);
        this.authenticationService = new AuthenticationService(userRepository, patientRepository);
    }

    /* Force to use synchronize as to ensure thread safe singleton instantiation */
    public static synchronized AppContext getContext() {
        if (context == null) {
            context = new AppContext();
        }

        return context;
    }

    public IdCounterService getIdCounterService() {
        return idCounterService;
    }

    public UserService getUserService() {
        return userService;
    }

    public PatientService getPatientService() {
        return patientService;
    }

    public AuthenticationService getAuthenticationService() {
        return authenticationService;
    }
}
