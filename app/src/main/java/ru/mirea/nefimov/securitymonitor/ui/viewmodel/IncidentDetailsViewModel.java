package ru.mirea.nefimov.securitymonitor.ui.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import ru.mirea.nefimov.securitymonitor.SecurityMonitorApp;
import ru.mirea.nefimov.securitymonitor.di.AppContainer;
import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;
import ru.mirea.nefimov.securitymonitor.domain.usecase.incident.GetIncidentDetailsUseCase;

public class IncidentDetailsViewModel extends AndroidViewModel {
    private final GetIncidentDetailsUseCase getIncidentDetailsUseCase;
    private final MutableLiveData<SecurityIncident> incident = new MutableLiveData<>();

    public IncidentDetailsViewModel(@NonNull Application application) {
        super(application);
        AppContainer container = ((SecurityMonitorApp) application).getAppContainer();
        this.getIncidentDetailsUseCase = container.getIncidentDetailsUseCase();
    }

    public LiveData<SecurityIncident> observeIncident() {
        return incident;
    }

    public void loadIncident(String incidentId) {
        new Thread(() -> incident.postValue(getIncidentDetailsUseCase.execute(incidentId))).start();
    }
}
