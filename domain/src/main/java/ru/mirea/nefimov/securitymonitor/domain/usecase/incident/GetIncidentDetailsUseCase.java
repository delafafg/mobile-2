package ru.mirea.nefimov.securitymonitor.domain.usecase.incident;

import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;
import ru.mirea.nefimov.securitymonitor.domain.repository.IncidentRepository;

public class GetIncidentDetailsUseCase {
    private final IncidentRepository incidentRepository;

    public GetIncidentDetailsUseCase(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    public SecurityIncident execute(String incidentId) {
        return incidentRepository.getIncidentById(incidentId);
    }
}
