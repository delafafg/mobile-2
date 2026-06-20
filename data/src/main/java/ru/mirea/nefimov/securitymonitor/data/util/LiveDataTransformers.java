package ru.mirea.nefimov.securitymonitor.data.util;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;

import java.util.List;

import ru.mirea.nefimov.securitymonitor.data.db.entity.IncidentEntity;
import ru.mirea.nefimov.securitymonitor.data.mapper.IncidentMapper;
import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;

public class LiveDataTransformers {
    private LiveDataTransformers() {
    }

    public static LiveData<List<SecurityIncident>> mapIncidentEntities(
            LiveData<List<IncidentEntity>> source,
            IncidentMapper mapper
    ) {
        MediatorLiveData<List<SecurityIncident>> result = new MediatorLiveData<>();
        result.addSource(source, entities -> result.setValue(mapper.fromEntities(entities)));
        return result;
    }
}
