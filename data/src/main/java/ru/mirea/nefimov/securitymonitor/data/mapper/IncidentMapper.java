package ru.mirea.nefimov.securitymonitor.data.mapper;

import java.util.ArrayList;
import java.util.List;

import ru.mirea.nefimov.securitymonitor.data.db.entity.IncidentEntity;
import ru.mirea.nefimov.securitymonitor.data.remote.dto.IncidentDto;
import ru.mirea.nefimov.securitymonitor.domain.model.RiskLevel;
import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;

public class IncidentMapper {
    public SecurityIncident fromEntity(IncidentEntity entity) {
        return new SecurityIncident(
                entity.id,
                entity.title,
                entity.description,
                parseRiskLevel(entity.riskLevel),
                entity.source,
                entity.eventTime,
                entity.imageUrl,
                entity.resolved
        );
    }

    public IncidentEntity toEntity(SecurityIncident incident) {
        return new IncidentEntity(
                incident.getId(),
                incident.getTitle(),
                incident.getDescription(),
                incident.getRiskLevel().name(),
                incident.getSource(),
                incident.getEventTime(),
                incident.getImageUrl(),
                incident.isResolved()
        );
    }

    public SecurityIncident fromDto(IncidentDto dto) {
        String id = safe(dto.id, String.valueOf(System.nanoTime()));
        return new SecurityIncident(
                id,
                safe(dto.title, "Untitled incident"),
                safe(dto.description, "No description"),
                parseRiskLevel(dto.riskLevel),
                safe(dto.source, "Unknown"),
                safe(dto.eventTime, "Unknown time"),
                safe(dto.imageUrl, ""),
                dto.resolved != null && dto.resolved
        );
    }

    public List<SecurityIncident> fromEntities(List<IncidentEntity> entities) {
        List<SecurityIncident> result = new ArrayList<>();
        for (IncidentEntity entity : entities) {
            result.add(fromEntity(entity));
        }
        return result;
    }

    public List<IncidentEntity> toEntities(List<SecurityIncident> incidents) {
        List<IncidentEntity> result = new ArrayList<>();
        for (SecurityIncident incident : incidents) {
            result.add(toEntity(incident));
        }
        return result;
    }

    public List<SecurityIncident> fromDtos(List<IncidentDto> dtos) {
        List<SecurityIncident> result = new ArrayList<>();
        for (IncidentDto dto : dtos) {
            result.add(fromDto(dto));
        }
        return result;
    }

    private RiskLevel parseRiskLevel(String rawLevel) {
        if (rawLevel == null) {
            return RiskLevel.LOW;
        }
        try {
            return RiskLevel.valueOf(rawLevel.trim().toUpperCase());
        } catch (IllegalArgumentException ignored) {
            return RiskLevel.LOW;
        }
    }

    private String safe(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
    }
}
