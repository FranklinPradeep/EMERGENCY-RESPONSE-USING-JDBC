package emergency;

import java.sql.*;

/**
 * TeamDAO - Data Access Object for response_team and dispatch tables.
 */
public class TeamDAO {

    // ----------------------------------------------------------------
    // ADD TEAM
    // ----------------------------------------------------------------
    /**
     * Inserts a new response team into the database.
     * @param team the ResponseTeam object to insert
     */
    public void addTeam(ResponseTeam team) {
        String sql = "INSERT INTO response_team VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, team.getTeamId());
            ps.setString(2, team.getTeamName());
            ps.setString(3, team.getContactNumber());

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                    ? "✔ Response team added successfully."
                    : "✘ Failed to add team.");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("✘ Team ID already exists. Choose a different ID.");
        } catch (SQLException e) {
            System.err.println("✘ DB Error: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // ASSIGN TEAM TO INCIDENT
    // ----------------------------------------------------------------
    /**
     * Creates a dispatch record linking a team to an incident.
     * @param incidentId the incident to assign
     * @param teamId     the team to assign
     */
    public void assignTeam(int incidentId, int teamId) {
        String sql = "INSERT INTO dispatch (incident_id, team_id) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, incidentId);
            ps.setInt(2, teamId);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                    ? "✔ Team assigned to incident successfully."
                    : "✘ Assignment failed.");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("✘ Invalid Incident ID or Team ID. Please verify both exist.");
        } catch (SQLException e) {
            System.err.println("✘ DB Error: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // VIEW ASSIGNED TEAMS
    // ----------------------------------------------------------------
    /**
     * Displays all dispatch records with incident and team details via JOIN.
     */
    public void displayAssignedTeams() {
        String sql =
            "SELECT d.dispatch_id, i.incident_id, i.location, i.emergency_type, " +
            "       t.team_name, t.contact_number " +
            "FROM dispatch d " +
            "JOIN incidents     i ON d.incident_id = i.incident_id " +
            "JOIN response_team t ON d.team_id     = t.team_id " +
            "ORDER BY d.dispatch_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            printHeader();
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("| %-4d | %-5d | %-20s | %-10s | %-22s | %-13s |%n",
                        rs.getInt("dispatch_id"),
                        rs.getInt("incident_id"),
                        rs.getString("location"),
                        rs.getString("emergency_type"),
                        rs.getString("team_name"),
                        rs.getString("contact_number"));
            }
            if (!found) System.out.println("  No dispatch records found.");
            printFooter();

        } catch (SQLException e) {
            System.err.println("✘ DB Error: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // Helpers
    // ----------------------------------------------------------------
    private void printHeader() {
        System.out.println("+------+-------+----------------------+------------+------------------------+---------------+");
        System.out.println("| Disp | Inc   | Location             | Type       | Team Name              | Contact       |");
        System.out.println("+------+-------+----------------------+------------+------------------------+---------------+");
    }

    private void printFooter() {
        System.out.println("+------+-------+----------------------+------------+------------------------+---------------+");
    }
}
