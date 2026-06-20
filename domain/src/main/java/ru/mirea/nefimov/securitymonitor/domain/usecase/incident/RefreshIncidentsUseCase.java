package ru.mirea.nefimov.securitymonitor.domain.usecase.incident;

import java.util.List;

import ru.mirea.nefimov.securitymonitor.domain.model.OperationResult;
import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;
import ru.mirea.nefimov.securitymonitor.domain.repository.IncidentRepository;

public class RefreshIncidentsUseCase {
    private final IncidentRepository incidentRepository;

    public RefreshIncidentsUseCase(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    public OperationResult<List<SecurityIncident>> execute() {
        return incidentRepository.refreshFromRemote();
    }
}
