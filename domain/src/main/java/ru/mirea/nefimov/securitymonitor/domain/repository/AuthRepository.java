package ru.mirea.nefimov.securitymonitor.domain.repository;

import androidx.lifecycle.LiveData;

import ru.mirea.nefimov.securitymonitor.domain.model.AuthResult;
import ru.mirea.nefimov.securitymonitor.domain.model.UserSession;

public interface AuthRepository {
    AuthResult login(String username, String password);

    void logout();

    LiveData<UserSession> observeSession();

    UserSession getCurrentSession();
}
