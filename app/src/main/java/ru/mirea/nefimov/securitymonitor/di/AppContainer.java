package ru.mirea.nefimov.securitymonitor.di;

import android.content.Context;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ru.mirea.nefimov.securitymonitor.data.DataModuleFactory;
import ru.mirea.nefimov.securitymonitor.domain.repository.AuthRepository;
import ru.mirea.nefimov.securitymonitor.domain.repository.IncidentRepository;
import ru.mirea.nefimov.securitymonitor.domain.usecase.auth.LoginUserUseCase;
import ru.mirea.nefimov.securitymonitor.domain.usecase.auth.LogoutUseCase;
import ru.mirea.nefimov.securitymonitor.domain.usecase.auth.ObserveSessionUseCase;
import ru.mirea.nefimov.securitymonitor.domain.usecase.incident.GetIncidentDetailsUseCase;
import ru.mirea.nefimov.securitymonitor.domain.usecase.incident.ObserveIncidentsUseCase;
import ru.mirea.nefimov.securitymonitor.domain.usecase.incident.RefreshIncidentsUseCase;

public class AppContainer {
    // Replace with your real mockapi endpoint, for example:
    // https://<project-id>.mockapi.io/api/v1/
    public static final String MOCK_API_BASE_URL = "https://example.mockapi.io/api/v1/";

    private final AuthRepository authRepository;
    private final IncidentRepository incidentRepository;
    private final ExecutorService ioExecutor;

    public AppContainer(Context context) {
        this.authRepository = DataModuleFactory.createAuthRepository(context);
        this.incidentRepository = DataModuleFactory.createIncidentRepository(context, MOCK_API_BASE_URL);
        this.ioExecutor = Executors.newSingleThreadExecutor();
    }

    public LoginUserUseCase loginUserUseCase() {
        return new LoginUserUseCase(authRepository);
    }

    public ObserveSessionUseCase observeSessionUseCase() {
        return new ObserveSessionUseCase(authRepository);
    }

    public LogoutUseCase logoutUseCase() {
        return new LogoutUseCase(authRepository);
    }

    public ObserveIncidentsUseCase observeIncidentsUseCase() {
        return new ObserveIncidentsUseCase(incidentRepository);
    }

    public RefreshIncidentsUseCase refreshIncidentsUseCase() {
        return new RefreshIncidentsUseCase(incidentRepository);
    }

    public GetIncidentDetailsUseCase getIncidentDetailsUseCase() {
        return new GetIncidentDetailsUseCase(incidentRepository);
    }

    public ExecutorService ioExecutor() {
        return ioExecutor;
    }
}
