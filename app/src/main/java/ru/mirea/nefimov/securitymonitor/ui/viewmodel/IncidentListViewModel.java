package ru.mirea.nefimov.securitymonitor.ui.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

import ru.mirea.nefimov.securitymonitor.SecurityMonitorApp;
import ru.mirea.nefimov.securitymonitor.di.AppContainer;
import ru.mirea.nefimov.securitymonitor.domain.model.OperationResult;
import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;
import ru.mirea.nefimov.securitymonitor.domain.model.UserSession;
import ru.mirea.nefimov.securitymonitor.domain.usecase.auth.ObserveSessionUseCase;
import ru.mirea.nefimov.securitymonitor.domain.usecase.incident.ObserveIncidentsUseCase;
import ru.mirea.nefimov.securitymonitor.domain.usecase.incident.RefreshIncidentsUseCase;
import ru.mirea.nefimov.securitymonitor.ui.model.IncidentListState;

public class IncidentListViewModel extends AndroidViewModel {
    private final ObserveIncidentsUseCase observeIncidentsUseCase;
    private final RefreshIncidentsUseCase refreshIncidentsUseCase;
    private final ObserveSessionUseCase observeSessionUseCase;
    private final ExecutorService ioExecutor;

    private final MutableLiveData<String> syncMessage = new MutableLiveData<>(null);
    private final MutableLiveData<Boolean> loadingState = new MutableLiveData<>(false);
    private final MediatorLiveData<IncidentListState> state = new MediatorLiveData<>();

    private List<SecurityIncident> latestIncidents = new ArrayList<>();
    private boolean authorized = false;

    public IncidentListViewModel(@NonNull Application application) {
        super(application);
        AppContainer container = ((SecurityMonitorApp) application).getAppContainer();
        this.observeIncidentsUseCase = container.observeIncidentsUseCase();
        this.refreshIncidentsUseCase = container.refreshIncidentsUseCase();
        this.observeSessionUseCase = container.observeSessionUseCase();
        this.ioExecutor = container.ioExecutor();

        state.setValue(IncidentListState.initial());

        state.addSource(observeIncidentsUseCase.execute(), incidents -> {
            latestIncidents = incidents != null ? incidents : new ArrayList<>();
            publishState();
        });
        state.addSource(observeSessionUseCase.execute(), this::onSessionChanged);
        state.addSource(syncMessage, ignored -> publishState());
        state.addSource(loadingState, ignored -> publishState());
    }

    public LiveData<IncidentListState> observeState() {
        return state;
    }

    public void refresh() {
        loadingState.setValue(true);
        ioExecutor.execute(() -> {
            OperationResult<List<SecurityIncident>> result = refreshIncidentsUseCase.execute();
            if (result.isSuccess()) {
                syncMessage.postValue("Data synchronized with mockapi");
            } else {
                syncMessage.postValue(result.getErrorMessage());
            }
            loadingState.postValue(false);
        });
    }

    public boolean canOpenDetails() {
        return authorized;
    }

    private void onSessionChanged(UserSession userSession) {
        authorized = userSession != null && userSession.isAuthorized();
        publishState();
    }

    private void publishState() {
        String message = syncMessage.getValue();
        Boolean isLoading = loadingState.getValue();
        state.setValue(new IncidentListState(
                latestIncidents,
                isLoading != null && isLoading,
                message,
                authorized
        ));
    }
}
