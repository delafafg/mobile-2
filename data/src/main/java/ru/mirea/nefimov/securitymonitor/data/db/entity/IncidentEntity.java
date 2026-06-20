package ru.mirea.nefimov.securitymonitor.data.db.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "incidents")
public class IncidentEntity {
    @PrimaryKey
    @NonNull
    public String id;
    public String title;
    public String description;
    public String riskLevel;
    public String source;
    public String eventTime;
    public String imageUrl;
    public boolean resolved;

    public IncidentEntity(
            @NonNull String id,
            String title,
            String description,
            String riskLevel,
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
}
