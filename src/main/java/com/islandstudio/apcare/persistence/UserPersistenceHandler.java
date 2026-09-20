package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.result.UserResult;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.File;
import java.util.List;

public final class UserPersistenceHandler extends BasePersistenceHandler<User> {
    public UserPersistenceHandler(File persistenceFile) {
        super(persistenceFile);
    }

    public synchronized UserResult.CreateUserResult createUser(
            String fullName,
            String nationalId,
            Gender gender,
            String contactNum,
            String email,
            String password,
            Role role,
            boolean activate
    ) {
        List<User> allUsers = getAll();

        boolean isExistByEmail = allUsers.stream()
                .anyMatch(user -> user.getEmail() != null && user.getEmail().equalsIgnoreCase(email));

        boolean isExistByNationalId = allUsers.stream()
                .anyMatch(user -> user.getNationalId().equals(nationalId));

        if (isExistByEmail) {
            return new UserResult.CreateUserResult.UserAlreadyExistByEmail("User already exist with the given email!");
        }

        if (isExistByNationalId) {
            return new UserResult.CreateUserResult.UserAlreadyExistByNationalId("User already exist with the given national Id!");
        }

        try {
            String userId = AppContext.getContext().getIdCounterManager().getNextSequenceUserId();

            User user = new User(
                    userId,
                    fullName,
                    nationalId,
                    gender,
                    contactNum,
                    email,
                    password,
                    role,
                    activate,
                    false
            );

            save(user, false);

            return new UserResult.CreateUserResult.Success(user);
        } catch (Exception e) {
            return new UserResult.CreateUserResult.Error("Error occurred while creating the user!");
        }
    }

    public synchronized UserResult.UpdateUserResult updateUser(User user) {
        User userByEmail = AppContext.getContext().getUserPersistenceHandler().getUserByEmail(user.getEmail());
        User userByNationalId = AppContext.getContext().getUserPersistenceHandler().getUserByNationalId(user.getNationalId());

        if (userByEmail != null && !userByEmail.getUserId().equals(user.getUserId())) {
            return new UserResult.UpdateUserResult.Error("Another user already exists with the given email!");
        }

        if (userByNationalId != null && !userByNationalId.getUserId().equals(user.getUserId())) {
            return new UserResult.UpdateUserResult.Error("Another user already exists with the given national Id!");
        }

        User existingUser = getById(user.getUserId());

        if (existingUser == null) {
            return new UserResult.UpdateUserResult.UserNotFound("User not found with the given user id!");
        }

        save(user, true);

        return new UserResult.UpdateUserResult.Success(user);
    }

    public synchronized User getUserByEmail(String email) {
        return getAll().stream()
                .filter(user -> user.getEmail() != null && user.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    public synchronized User getUserByNationalId(String nationalId) {
        return getAll().stream()
                .filter(user -> user.getNationalId() != null && user.getNationalId().equalsIgnoreCase(nationalId))
                .findFirst()
                .orElse(null);
    }

    @Override
    protected String getId(User entity) {
        return entity.getUserId();
    }

    @Override
    protected int getDataColumnLength() {
        return 10;
    }

    @Override
    protected User fromDataRow(String[] dataRow) {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return null;

        return new User(
                getValueFromString(dataRow[0]), // userId
                getValueFromString(dataRow[1]), // fullName
                getValueFromString(dataRow[2]), // nationalId
                getValueFromString(dataRow[3], null, value -> Gender.valueOf(value.replace(' ', '_').toUpperCase())), // gender
                getValueFromString(dataRow[4]), // contactNum
                getValueFromString(dataRow[5]), // email
                getValueFromString(dataRow[6]), // password
                getValueFromString(dataRow[7], null, value -> Role.valueOf(value.replace(' ', '_').toUpperCase())), // role
                getValueFromString(dataRow[8], false, Boolean::parseBoolean), // isActive
                getValueFromString(dataRow[9], false, Boolean::parseBoolean)
        );
    }

    @Override
    protected String toDataRow(User entity) {
        return constructDataRow(
                getValueAsString(entity.getUserId()),
                getValueAsString(entity.getFullName()),
                getValueAsString(entity.getNationalId()),
                getValueAsString(entity.getGender()),
                getValueAsString(entity.getContactNum()),
                getValueAsString(entity.getEmail()),
                getValueAsString(entity.getPassword()),
                getValueAsString(entity.getRole()),
                getValueAsString(entity.isActive()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(User entity) {
    }

}
