package ru.mirea.nefimov.securitymonitor.domain.usecase.auth;

import ru.mirea.nefimov.securitymonitor.domain.model.AuthResult;
import ru.mirea.nefimov.securitymonitor.domain.repository.AuthRepository;

public class LoginUserUseCase {
    private final AuthRepository authRepository;

    public LoginUserUseCase(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public AuthResult execute(String username, String password) {
        return authRepository.login(username, password);
    }
}
