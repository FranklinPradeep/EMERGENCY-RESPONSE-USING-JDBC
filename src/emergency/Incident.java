package emergency;

/**
 * Incident - model class representing one emergency incident row.
 */
public class Incident {

    private int    incidentId;
    private String location;
    private String emergencyType;
    private String dateTime;      // stored/displayed as a String (YYYY-MM-DD HH:MM:SS)
    private String severity;

    public Incident() {}

    public Incident(int incidentId, String location, String emergencyType,
                    String dateTime, String severity) {
        this.incidentId    = incidentId;
        this.location      = location;
        this.emergencyType = emergencyType;
        this.dateTime      = dateTime;
        this.severity      = severity;
    }

    // ---------- Getters ----------
    public int    getIncidentId()    { return incidentId; }
    public String getLocation()      { return location; }
    public String getEmergencyType() { return emergencyType; }
    public String getDateTime()      { return dateTime; }
    public String getSeverity()      { return severity; }

    // ---------- Setters ----------
    public void setIncidentId(int incidentId)       { this.incidentId    = incidentId; }
    public void setLocation(String location)         { this.location      = location; }
    public void setEmergencyType(String emergencyType){ this.emergencyType = emergencyType; }
    public void setDateTime(String dateTime)         { this.dateTime      = dateTime; }
    public void setSeverity(String severity)         { this.severity      = severity; }

    @Override
    public String toString() {
        return String.format("| %-5d | %-22s | %-10s | %-20s | %-10s |",
                incidentId, location, emergencyType, dateTime, severity);
    }
}
