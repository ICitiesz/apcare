package com.islandstudio.apcare.common;

import com.islandstudio.apcare.entity.domain.User;

public class UserContext<T extends User> {
    private static UserContext<User> INSTANCE;
    private T currentActiveUser;

    private UserContext() {
    }

    @SuppressWarnings("unchecked")
    public static synchronized <T extends User> UserContext<T> getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new UserContext<>();
        }

        return (UserContext<T>) INSTANCE;
    }

    public void createContext(T user) {
        this.currentActiveUser = user;
    }

    public void discardContext() {
        this.currentActiveUser = null;
        INSTANCE = null;
    }

    public T getCurrentActiveUser() {
        return currentActiveUser;
    }
}
