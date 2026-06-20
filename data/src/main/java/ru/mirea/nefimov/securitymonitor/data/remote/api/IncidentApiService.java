package ru.mirea.nefimov.securitymonitor.data.remote.api;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import ru.mirea.nefimov.securitymonitor.data.remote.dto.IncidentDto;

public interface IncidentApiService {
    @GET("incidents")
    Call<List<IncidentDto>> getIncidents();
}
