package ru.mirea.nefimov.securitymonitor.ui.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import ru.mirea.nefimov.securitymonitor.SecurityMonitorApp;
import ru.mirea.nefimov.securitymonitor.di.AppContainer;
import ru.mirea.nefimov.securitymonitor.domain.model.AuthResult;
import ru.mirea.nefimov.securitymonitor.domain.model.UserSession;
import ru.mirea.nefimov.securitymonitor.domain.usecase.auth.LoginUserUseCase;
import ru.mirea.nefimov.securitymonitor.domain.usecase.auth.LogoutUseCase;
import ru.mirea.nefimov.securitymonitor.domain.usecase.auth.ObserveSessionUseCase;

public class AuthViewModel extends AndroidViewModel {
    private final LoginUserUseCase loginUserUseCase;
    private final ObserveSessionUseCase observeSessionUseCase;
    private final LogoutUseCase logoutUseCase;
    private final MutableLiveData<String> authMessage = new MutableLiveData<>();

    public AuthViewModel(@NonNull Application application) {
        super(application);
        AppContainer container = ((SecurityMonitorApp) application).getAppContainer();
        this.loginUserUseCase = container.loginUserUseCase();
        this.observeSessionUseCase = container.observeSessionUseCase();
        this.logoutUseCase = container.logoutUseCase();
    }

    public LiveData<UserSession> observeSession() {
        return observeSessionUseCase.execute();
    }

    public LiveData<String> observeAuthMessage() {
        return authMessage;
    }

    public void login(String username, String password) {
        AuthResult result = loginUserUseCase.execute(username, password);
        authMessage.setValue(result.getMessage());
    }

    public void logout() {
        logoutUseCase.execute();
        authMessage.setValue("Logged out");
    }
}
