package emergency;

import java.util.Scanner;

/**
 * Main - entry point for the Emergency Response Database system.
 * Presents a console menu and delegates to DAO classes.
 */
public class Main {

    private static final Scanner sc          = new Scanner(System.in);
    private static final IncidentDAO incDAO  = new IncidentDAO();
    private static final TeamDAO     teamDAO = new TeamDAO();

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   EMERGENCY RESPONSE DATABASE SYSTEM     ║");
        System.out.println("╚══════════════════════════════════════════╝");

        int choice;
        do {
            printMenu();
            choice = readInt("Enter choice: ");
            System.out.println();
            switch (choice) {
                case 1 -> addIncident();
                case 2 -> incDAO.displayAllIncidents();
                case 3 -> incDAO.searchIncident(readInt("Enter Incident ID: "));
                case 4 -> updateIncident();
                case 5 -> incDAO.deleteIncident(readInt("Enter Incident ID to delete: "));
                case 6 -> addTeam();
                case 7 -> teamDAO.assignTeam(
                              readInt("Enter Incident ID: "),
                              readInt("Enter Team ID: "));
                case 8 -> teamDAO.displayAssignedTeams();
                case 9 -> System.out.println("Goodbye! Stay safe.");
                default -> System.out.println("✘ Invalid option. Try again.");
            }
            System.out.println();
        } while (choice != 9);

        DBConnection.closeConnection();
        sc.close();
    }

    // ----------------------------------------------------------------
    // Menu
    // ----------------------------------------------------------------
    private static void printMenu() {
        System.out.println("------------------------------------------");
        System.out.println(" 1. Add Emergency Incident");
        System.out.println(" 2. View All Incidents");
        System.out.println(" 3. Search Incident by ID");
        System.out.println(" 4. Update Incident Details");
        System.out.println(" 5. Delete Incident");
        System.out.println(" 6. Add Response Team");
        System.out.println(" 7. Assign Team to Incident");
        System.out.println(" 8. View Assigned Teams");
        System.out.println(" 9. Exit");
        System.out.println("------------------------------------------");
    }

    // ----------------------------------------------------------------
    // Add Incident
    // ----------------------------------------------------------------
    private static void addIncident() {
        System.out.println("--- Add New Incident ---");
        int    id       = readInt("Incident ID: ");
        String location = readString("Location: ");
        String type     = readEmergencyType();
        String dt       = readDateTime();
        String severity = readSeverity();
        incDAO.addIncident(new Incident(id, location, type, dt, severity));
    }

    // ----------------------------------------------------------------
    // Update Incident
    // ----------------------------------------------------------------
    private static void updateIncident() {
        System.out.println("--- Update Incident ---");
        int    id       = readInt("Incident ID to update: ");
        String location = readString("New Location: ");
        String type     = readEmergencyType();
        String dt       = readDateTime();
        String severity = readSeverity();
        incDAO.updateIncident(new Incident(id, location, type, dt, severity));
    }

    // ----------------------------------------------------------------
    // Add Team
    // ----------------------------------------------------------------
    private static void addTeam() {
        System.out.println("--- Add Response Team ---");
        int    id      = readInt("Team ID: ");
        String name    = readString("Team Name: ");
        String contact = readString("Contact Number: ");
        teamDAO.addTeam(new ResponseTeam(id, name, contact));
    }

    // ----------------------------------------------------------------
    // Input helpers
    // ----------------------------------------------------------------

    /** Reads a non-empty string from the user. */
    private static String readString(String prompt) {
        String val;
        do {
            System.out.print(prompt);
            val = sc.nextLine().trim();
            if (val.isEmpty()) System.out.println("  Input cannot be empty.");
        } while (val.isEmpty());
        return val;
    }

    /** Reads and validates an integer, re-prompting on bad input. */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number.");
            }
        }
    }

    /**
     * Prompts the user to choose an emergency type from a fixed list.
     * Prevents free-text typos that would violate business rules.
     */
    private static String readEmergencyType() {
        System.out.println("  Emergency Types: 1=Fire  2=Medical  3=Police");
        while (true) {
            int n = readInt("  Select type (1-3): ");
            switch (n) {
                case 1: return "Fire";
                case 2: return "Medical";
                case 3: return "Police";
                default: System.out.println("  Enter 1, 2, or 3.");
            }
        }
    }

    /**
     * Prompts for a date/time string and validates the format YYYY-MM-DD HH:MM:SS.
     */
    private static String readDateTime() {
        while (true) {
            System.out.print("Date & Time (YYYY-MM-DD HH:MM:SS): ");
            String dt = sc.nextLine().trim();
            if (dt.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}")) return dt;
            System.out.println("  Invalid format. Example: 2024-06-15 14:30:00");
        }
    }

    /**
     * Prompts the user to choose a severity level from a fixed list.
     */
    private static String readSeverity() {
        System.out.println("  Severity: 1=Low  2=Medium  3=High  4=Critical");
        while (true) {
            int n = readInt("  Select severity (1-4): ");
            switch (n) {
                case 1: return "Low";
                case 2: return "Medium";
                case 3: return "High";
                case 4: return "Critical";
                default: System.out.println("  Enter 1, 2, 3, or 4.");
            }
        }
    }
}
