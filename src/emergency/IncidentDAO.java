package emergency;

import java.sql.*;

/**
 * IncidentDAO - Data Access Object for the incidents table.
 * All queries use PreparedStatement to prevent SQL injection.
 */
public class IncidentDAO {

    // ----------------------------------------------------------------
    // ADD
    // ----------------------------------------------------------------
    /**
     * Inserts a new incident record into the database.
     * @param inc the Incident object to insert
     */
    public void addIncident(Incident inc) {
        String sql = "INSERT INTO incidents VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, inc.getIncidentId());
            ps.setString(2, inc.getLocation());
            ps.setString(3, inc.getEmergencyType());
            ps.setString(4, inc.getDateTime());
            ps.setString(5, inc.getSeverity());

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                    ? "✔ Incident added successfully."
                    : "✘ Failed to add incident.");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("✘ Incident ID already exists. Choose a different ID.");
        } catch (SQLException e) {
            System.err.println("✘ DB Error: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // DISPLAY ALL
    // ----------------------------------------------------------------
    /**
     * Retrieves and prints all incidents from the database.
     */
    public void displayAllIncidents() {
        String sql = "SELECT * FROM incidents ORDER BY incident_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            printHeader();
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(new Incident(
                        rs.getInt("incident_id"),
                        rs.getString("location"),
                        rs.getString("emergency_type"),
                        rs.getString("date_time"),
                        rs.getString("severity")
                ));
            }
            if (!found) System.out.println("  No incidents found.");
            printFooter();

        } catch (SQLException e) {
            System.err.println("✘ DB Error: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // SEARCH BY ID
    // ----------------------------------------------------------------
    /**
     * Searches for a single incident by its primary key.
     * @param id the incident_id to look up
     */
    public void searchIncident(int id) {
        String sql = "SELECT * FROM incidents WHERE incident_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                printHeader();
                if (rs.next()) {
                    System.out.println(new Incident(
                            rs.getInt("incident_id"),
                            rs.getString("location"),
                            rs.getString("emergency_type"),
                            rs.getString("date_time"),
                            rs.getString("severity")
                    ));
                } else {
                    System.out.println("  No incident found with ID: " + id);
                }
                printFooter();
            }

        } catch (SQLException e) {
            System.err.println("✘ DB Error: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // UPDATE
    // ----------------------------------------------------------------
    /**
     * Updates location, emergency type, date/time, and severity for an incident.
     * @param inc Incident object carrying the updated values (incidentId used as key)
     */
    public void updateIncident(Incident inc) {
        String sql = "UPDATE incidents SET location=?, emergency_type=?, date_time=?, severity=? "
                   + "WHERE incident_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, inc.getLocation());
            ps.setString(2, inc.getEmergencyType());
            ps.setString(3, inc.getDateTime());
            ps.setString(4, inc.getSeverity());
            ps.setInt(5, inc.getIncidentId());

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                    ? "✔ Incident updated successfully."
                    : "✘ No incident found with that ID.");

        } catch (SQLException e) {
            System.err.println("✘ DB Error: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // DELETE
    // ----------------------------------------------------------------
    /**
     * Deletes an incident (and its dispatch records via CASCADE) by ID.
     * @param id the incident_id to delete
     */
    public void deleteIncident(int id) {
        String sql = "DELETE FROM incidents WHERE incident_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                    ? "✔ Incident deleted successfully."
                    : "✘ No incident found with ID: " + id);

        } catch (SQLException e) {
            System.err.println("✘ DB Error: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // Helpers
    // ----------------------------------------------------------------
    private void printHeader() {
        System.out.println("+-------+------------------------+------------+----------------------+------------+");
        System.out.println("| ID    | Location               | Type       | Date & Time          | Severity   |");
        System.out.println("+-------+------------------------+------------+----------------------+------------+");
    }

    private void printFooter() {
        System.out.println("+-------+------------------------+------------+----------------------+------------+");
    }
}
