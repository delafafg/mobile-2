package ru.mirea.nefimov.securitymonitor.ui.model;

import java.util.ArrayList;
import java.util.List;

import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;

public class IncidentListState {
    private final List<SecurityIncident> incidents;
    private final boolean loading;
    private final String message;
    private final boolean authorized;

    public IncidentListState(
            List<SecurityIncident> incidents,
            boolean loading,
            String message,
            boolean authorized
    ) {
        this.incidents = incidents;
        this.loading = loading;
        this.message = message;
        this.authorized = authorized;
    }

    public static IncidentListState initial() {
        return new IncidentListState(new ArrayList<>(), false, null, false);
    }

    public List<SecurityIncident> getIncidents() {
        return incidents;
    }

    public boolean isLoading() {
        return loading;
    }

    public String getMessage() {
        return message;
    }

    public boolean isAuthorized() {
        return authorized;
    }
}
