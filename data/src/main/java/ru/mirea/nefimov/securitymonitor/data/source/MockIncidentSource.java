package ru.mirea.nefimov.securitymonitor.data.source;

import java.util.ArrayList;
import java.util.List;

import ru.mirea.nefimov.securitymonitor.domain.model.RiskLevel;
import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;

public class MockIncidentSource {
    public List<SecurityIncident> getFallbackIncidents() {
        List<SecurityIncident> incidents = new ArrayList<>();
        incidents.add(new SecurityIncident(
                "1",
                "Multiple failed logins",
                "Detected 24 failed SSH attempts in 3 minutes.",
                RiskLevel.MEDIUM,
                "SIEM",
                "2026-05-27 13:14",
                "https://images.unsplash.com/photo-1518773553398-650c184e0bb3?auto=format&fit=crop&w=600&q=80",
                false
        ));
        incidents.add(new SecurityIncident(
                "2",
                "Malware signature match",
                "Antivirus quarantined suspicious executable from user workstation.",
                RiskLevel.HIGH,
                "EDR",
                "2026-05-27 11:48",
                "https://images.unsplash.com/photo-1510915228340-29c85a43dcfe?auto=format&fit=crop&w=600&q=80",
                false
        ));
        incidents.add(new SecurityIncident(
                "3",
                "Privilege escalation blocked",
                "Unauthorized sudo command blocked by policy engine.",
                RiskLevel.CRITICAL,
                "Policy Engine",
                "2026-05-27 09:05",
                "https://images.unsplash.com/photo-1555949963-aa79dcee981c?auto=format&fit=crop&w=600&q=80",
                true
        ));
        return incidents;
    }
}
