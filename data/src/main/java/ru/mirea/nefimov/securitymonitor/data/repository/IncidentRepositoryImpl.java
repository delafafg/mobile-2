package ru.mirea.nefimov.securitymonitor.data.repository;

import androidx.lifecycle.LiveData;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Response;
import ru.mirea.nefimov.securitymonitor.data.db.dao.IncidentDao;
import ru.mirea.nefimov.securitymonitor.data.db.entity.IncidentEntity;
import ru.mirea.nefimov.securitymonitor.data.mapper.IncidentMapper;
import ru.mirea.nefimov.securitymonitor.data.remote.api.IncidentApiService;
import ru.mirea.nefimov.securitymonitor.data.remote.dto.IncidentDto;
import ru.mirea.nefimov.securitymonitor.data.source.MockIncidentSource;
import ru.mirea.nefimov.securitymonitor.data.util.LiveDataTransformers;
import ru.mirea.nefimov.securitymonitor.domain.model.OperationResult;
import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;
import ru.mirea.nefimov.securitymonitor.domain.repository.IncidentRepository;

public class IncidentRepositoryImpl implements IncidentRepository {
    private final IncidentDao incidentDao;
    private final IncidentApiService incidentApiService;
    private final IncidentMapper mapper;
    private final MockIncidentSource mockIncidentSource;

    public IncidentRepositoryImpl(
            IncidentDao incidentDao,
            IncidentApiService incidentApiService,
            IncidentMapper mapper,
            MockIncidentSource mockIncidentSource
    ) {
        this.incidentDao = incidentDao;
        this.incidentApiService = incidentApiService;
        this.mapper = mapper;
        this.mockIncidentSource = mockIncidentSource;
    }

    @Override
    public LiveData<List<SecurityIncident>> observeLocalIncidents() {
        return LiveDataTransformers.mapIncidentEntities(incidentDao.observeAll(), mapper);
    }

    @Override
    public OperationResult<List<SecurityIncident>> refreshFromRemote() {
        try {
            Call<List<IncidentDto>> call = incidentApiService.getIncidents();
            Response<List<IncidentDto>> response = call.execute();
            if (response.isSuccessful() && response.body() != null) {
                List<SecurityIncident> remoteIncidents = mapper.fromDtos(response.body());
                replaceLocalData(remoteIncidents);
                return OperationResult.success(remoteIncidents);
            }
            return fallbackWithMessage("Remote API error: HTTP " + response.code());
        } catch (IOException exception) {
            return fallbackWithMessage("Network error: " + exception.getMessage());
        }
    }

    @Override
    public SecurityIncident getIncidentById(String incidentId) {
        IncidentEntity entity = incidentDao.getById(incidentId);
        if (entity != null) {
            return mapper.fromEntity(entity);
        }
        for (SecurityIncident fallback : mockIncidentSource.getFallbackIncidents()) {
            if (fallback.getId().equals(incidentId)) {
                return fallback;
            }
        }
        return null;
    }

    private OperationResult<List<SecurityIncident>> fallbackWithMessage(String message) {
        List<SecurityIncident> fallback = mockIncidentSource.getFallbackIncidents();
        replaceLocalData(fallback);
        return OperationResult.failure(message + ". Loaded fallback data.");
    }

    private void replaceLocalData(List<SecurityIncident> incidents) {
        incidentDao.clearAll();
        incidentDao.insertAll(mapper.toEntities(incidents));
    }
}
