package ru.mirea.nefimov.securitymonitor.domain.usecase.incident;

import androidx.lifecycle.LiveData;

import java.util.List;

import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;
import ru.mirea.nefimov.securitymonitor.domain.repository.IncidentRepository;

public class ObserveIncidentsUseCase {
    private final IncidentRepository incidentRepository;

    public ObserveIncidentsUseCase(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    public LiveData<List<SecurityIncident>> execute() {
        return incidentRepository.observeLocalIncidents();
    }
}
