package ru.mirea.nefimov.securitymonitor.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class IncidentDto {
    @SerializedName("id")
    public String id;

    @SerializedName("title")
    public String title;

    @SerializedName("description")
    public String description;

    @SerializedName("riskLevel")
    public String riskLevel;

    @SerializedName("source")
    public String source;

    @SerializedName("eventTime")
    public String eventTime;

    @SerializedName("imageUrl")
    public String imageUrl;

    @SerializedName("resolved")
    public Boolean resolved;
}
