package ru.mirea.nefimov.securitymonitor.domain.usecase.auth;

import androidx.lifecycle.LiveData;

import ru.mirea.nefimov.securitymonitor.domain.model.UserSession;
import ru.mirea.nefimov.securitymonitor.domain.repository.AuthRepository;

public class ObserveSessionUseCase {
    private final AuthRepository authRepository;

    public ObserveSessionUseCase(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public LiveData<UserSession> execute() {
        return authRepository.observeSession();
    }
}
