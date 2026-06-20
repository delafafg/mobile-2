package ru.mirea.nefimov.securitymonitor.domain.usecase.auth;

import ru.mirea.nefimov.securitymonitor.domain.repository.AuthRepository;

public class LogoutUseCase {
    private final AuthRepository authRepository;

    public LogoutUseCase(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public void execute() {
        authRepository.logout();
    }
}
