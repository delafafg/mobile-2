package ru.mirea.nefimov.securitymonitor.domain.model;

import java.util.Objects;

public class SecurityIncident {
    private final String id;
    private final String title;
    private final String description;
    private final RiskLevel riskLevel;
    private final String source;
    private final String eventTime;
    private final String imageUrl;
    private final boolean resolved;

    public SecurityIncident(
            String id,
            String title,
            String description,
            RiskLevel riskLevel,
            String source,
            String eventTime,
            String imageUrl,
            boolean resolved
    ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.riskLevel = riskLevel;
        this.source = source;
        this.eventTime = eventTime;
        this.imageUrl = imageUrl;
        this.resolved = resolved;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public String getSource() {
        return source;
    }

    public String getEventTime() {
        return eventTime;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public boolean isResolved() {
        return resolved;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SecurityIncident)) {
            return false;
        }
        SecurityIncident that = (SecurityIncident) o;
        return resolved == that.resolved
                && Objects.equals(id, that.id)
                && Objects.equals(title, that.title)
                && Objects.equals(description, that.description)
                && riskLevel == that.riskLevel
                && Objects.equals(source, that.source)
                && Objects.equals(eventTime, that.eventTime)
                && Objects.equals(imageUrl, that.imageUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, description, riskLevel, source, eventTime, imageUrl, resolved);
    }
}
