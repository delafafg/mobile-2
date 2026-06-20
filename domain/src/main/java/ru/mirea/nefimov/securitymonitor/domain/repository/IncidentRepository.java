package ru.mirea.nefimov.securitymonitor.domain.repository;

import androidx.lifecycle.LiveData;

import java.util.List;

import ru.mirea.nefimov.securitymonitor.domain.model.OperationResult;
import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;

public interface IncidentRepository {
    LiveData<List<SecurityIncident>> observeLocalIncidents();

    OperationResult<List<SecurityIncident>> refreshFromRemote();

    SecurityIncident getIncidentById(String incidentId);
}
