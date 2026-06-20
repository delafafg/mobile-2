package ru.mirea.nefimov.securitymonitor.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import ru.mirea.nefimov.securitymonitor.data.prefs.SessionStorage;
import ru.mirea.nefimov.securitymonitor.domain.model.AuthResult;
import ru.mirea.nefimov.securitymonitor.domain.model.UserRole;
import ru.mirea.nefimov.securitymonitor.domain.model.UserSession;
import ru.mirea.nefimov.securitymonitor.domain.repository.AuthRepository;

public class AuthRepositoryImpl implements AuthRepository {
    private static final String MOCK_PASSWORD = "123456";

    private final SessionStorage sessionStorage;
    private final MutableLiveData<UserSession> sessionLiveData;

    public AuthRepositoryImpl(SessionStorage sessionStorage) {
        this.sessionStorage = sessionStorage;
        this.sessionLiveData = new MutableLiveData<>(sessionStorage.get());
    }

    @Override
    public AuthResult login(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            return AuthResult.error("Username is required");
        }
        if (password == null || password.isEmpty()) {
            return AuthResult.error("Password is required");
        }
        if (!MOCK_PASSWORD.equals(password)) {
            return AuthResult.error("Invalid credentials. Use password 123456");
        }

        UserSession session = new UserSession(username.trim(), UserRole.ANALYST);
        sessionStorage.save(session);
        sessionLiveData.postValue(session);
        return AuthResult.success(session);
    }

    @Override
    public void logout() {
        sessionStorage.clear();
        sessionLiveData.postValue(UserSession.guest());
    }

    @Override
    public LiveData<UserSession> observeSession() {
        return sessionLiveData;
    }

    @Override
    public UserSession getCurrentSession() {
        UserSession value = sessionLiveData.getValue();
        return value != null ? value : UserSession.guest();
    }
}
