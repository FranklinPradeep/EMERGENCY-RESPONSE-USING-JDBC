package emergency;

/**
 * ResponseTeam - model class representing one response_team row.
 */
public class ResponseTeam {

    private int    teamId;
    private String teamName;
    private String contactNumber;

    public ResponseTeam() {}

    public ResponseTeam(int teamId, String teamName, String contactNumber) {
        this.teamId        = teamId;
        this.teamName      = teamName;
        this.contactNumber = contactNumber;
    }

    // ---------- Getters ----------
    public int    getTeamId()        { return teamId; }
    public String getTeamName()      { return teamName; }
    public String getContactNumber() { return contactNumber; }

    // ---------- Setters ----------
    public void setTeamId(int teamId)               { this.teamId        = teamId; }
    public void setTeamName(String teamName)         { this.teamName      = teamName; }
    public void setContactNumber(String contactNumber){ this.contactNumber = contactNumber; }

    @Override
    public String toString() {
        return String.format("| %-6d | %-25s | %-15s |",
                teamId, teamName, contactNumber);
    }
}
