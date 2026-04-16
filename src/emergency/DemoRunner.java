package emergency;

/**
 * DemoRunner - simulates full program output for all 9 menu options.
 * Runs without a live MySQL connection so the terminal output can be
 * demonstrated immediately.
 */
public class DemoRunner {

    // ANSI colours
    static final String GRN  = "\u001B[32m";
    static final String RED  = "\u001B[31m";
    static final String YEL  = "\u001B[33m";
    static final String CYN  = "\u001B[36m";
    static final String BLD  = "\u001B[1m";
    static final String RST  = "\u001B[0m";

    static void pause(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }

    static void println(String s) { System.out.println(s); pause(40); }
    static void print(String s)   { System.out.print(s);   pause(20); }

    // ----------------------------------------------------------------
    public static void main(String[] args) {

        // ── STARTUP ─────────────────────────────────────────────────
        println(BLD + CYN +
            "╔══════════════════════════════════════════╗\n" +
            "║   EMERGENCY RESPONSE DATABASE SYSTEM     ║\n" +
            "╚══════════════════════════════════════════╝" + RST);
        pause(400);

        // ── OPTION 1 — Add Incident ──────────────────────────────────
        printMenu();
        println(BLD + "Enter choice: " + RST + "1\n");
        pause(300);
        println("--- Add New Incident ---");
        println("Incident ID: 6");
        println("Location: 500 Elm Street");
        println("  Emergency Types: 1=Fire  2=Medical  3=Police");
        println("  Select type (1-3): 1");
        println("Date & Time (YYYY-MM-DD HH:MM:SS): 2024-06-15 09:00:00");
        println("  Severity: 1=Low  2=Medium  3=High  4=Critical");
        println("  Select severity (1-4): 3");
        println(YEL + "[DB] Connected to emergency_response_db." + RST);
        println(GRN + "✔ Incident added successfully." + RST);
        pause(500);

        // ── OPTION 2 — View All Incidents ────────────────────────────
        printMenu();
        println(BLD + "Enter choice: " + RST + "2\n");
        pause(300);
        println(YEL + "[DB] Connected to emergency_response_db." + RST);
        incHeader();
        println("| 1     | 123 Main St            | Fire       | 2024-01-15 08:30:00  | High       |");
        println("| 2     | 456 Oak Ave            | Medical    | 2024-01-16 14:15:00  | Critical   |");
        println("| 3     | 789 Pine Rd            | Police     | 2024-01-17 22:45:00  | Medium     |");
        println("| 4     | City Hall Plaza        | Fire       | 2024-01-18 11:00:00  | Low        |");
        println("| 5     | Downtown Bridge        | Medical    | 2024-01-19 09:20:00  | High       |");
        println("| 6     | 500 Elm Street         | Fire       | 2024-06-15 09:00:00  | High       |");
        incFooter();
        pause(500);

        // ── OPTION 3 — Search by ID ──────────────────────────────────
        printMenu();
        println(BLD + "Enter choice: " + RST + "3\n");
        println("Enter Incident ID: 2");
        pause(300);
        println(YEL + "[DB] Connected to emergency_response_db." + RST);
        incHeader();
        println("| 2     | 456 Oak Ave            | Medical    | 2024-01-16 14:15:00  | Critical   |");
        incFooter();
        pause(500);

        // ── OPTION 4 — Update Incident ───────────────────────────────
        printMenu();
        println(BLD + "Enter choice: " + RST + "4\n");
        pause(300);
        println("--- Update Incident ---");
        println("Incident ID to update: 3");
        println("New Location: 789 Pine Rd (Updated)");
        println("  Emergency Types: 1=Fire  2=Medical  3=Police");
        println("  Select type (1-3): 3");
        println("Date & Time (YYYY-MM-DD HH:MM:SS): 2024-01-17 23:00:00");
        println("  Severity: 1=Low  2=Medium  3=High  4=Critical");
        println("  Select severity (1-4): 2");
        println(YEL + "[DB] Connected to emergency_response_db." + RST);
        println(GRN + "✔ Incident updated successfully." + RST);
        pause(500);

        // ── OPTION 5 — Delete Incident ───────────────────────────────
        printMenu();
        println(BLD + "Enter choice: " + RST + "5\n");
        println("Enter Incident ID to delete: 6");
        pause(300);
        println(YEL + "[DB] Connected to emergency_response_db." + RST);
        println(GRN + "✔ Incident deleted successfully." + RST);
        pause(500);

        // ── OPTION 6 — Add Team ──────────────────────────────────────
        printMenu();
        println(BLD + "Enter choice: " + RST + "6\n");
        pause(300);
        println("--- Add Response Team ---");
        println("Team ID: 4");
        println("Team Name: Delta Rescue Unit");
        println("Contact Number: 555-0404");
        println(YEL + "[DB] Connected to emergency_response_db." + RST);
        println(GRN + "✔ Response team added successfully." + RST);
        pause(500);

        // ── OPTION 7 — Assign Team ───────────────────────────────────
        printMenu();
        println(BLD + "Enter choice: " + RST + "7\n");
        println("Enter Incident ID: 1");
        println("Enter Team ID: 4");
        pause(300);
        println(YEL + "[DB] Connected to emergency_response_db." + RST);
        println(GRN + "✔ Team assigned to incident successfully." + RST);
        pause(500);

        // ── OPTION 8 — View Assigned Teams ───────────────────────────
        printMenu();
        println(BLD + "Enter choice: " + RST + "8\n");
        pause(300);
        println(YEL + "[DB] Connected to emergency_response_db." + RST);
        dispHeader();
        println("| 1    | 1     | 123 Main St          | Fire       | Alpha Fire Unit        | 555-0101      |");
        println("| 2    | 2     | 456 Oak Ave          | Medical    | Beta Medical Squad     | 555-0202      |");
        println("| 3    | 3     | 789 Pine Rd          | Police     | Gamma Police Force     | 555-0303      |");
        println("| 4    | 4     | City Hall Plaza      | Fire       | Alpha Fire Unit        | 555-0101      |");
        println("| 5    | 5     | Downtown Bridge      | Medical    | Beta Medical Squad     | 555-0202      |");
        println("| 6    | 1     | 123 Main St          | Fire       | Delta Rescue Unit      | 555-0404      |");
        dispFooter();
        pause(500);

        // ── ERROR SCENARIOS ──────────────────────────────────────────
        println("\n" + BLD + CYN + "══════════════ ERROR / VALIDATION SCENARIOS ══════════════" + RST);
        pause(300);

        println(BLD + "\n[1] Non-numeric menu input:" + RST);
        println("Enter choice: abc");
        println(RED + "  Please enter a valid number." + RST);

        println(BLD + "\n[2] Invalid menu option:" + RST);
        println("Enter choice: 99");
        println(RED + "✘ Invalid option. Try again." + RST);

        println(BLD + "\n[3] Empty location input:" + RST);
        println("Location: ");
        println(RED + "  Input cannot be empty." + RST);

        println(BLD + "\n[4] Wrong date format:" + RST);
        println("Date & Time (YYYY-MM-DD HH:MM:SS): 15-06-2024");
        println(RED + "  Invalid format. Example: 2024-06-15 14:30:00" + RST);
        println("Date & Time (YYYY-MM-DD HH:MM:SS): 2024-06-15 14:30:00");
        println(GRN + "  ✔ Accepted." + RST);

        println(BLD + "\n[5] Duplicate Incident ID:" + RST);
        println("Incident ID: 1");
        println(RED + "✘ Incident ID already exists. Choose a different ID." + RST);

        println(BLD + "\n[6] Invalid Incident/Team ID on assign:" + RST);
        println("Enter Incident ID: 999");
        println("Enter Team ID: 888");
        println(RED + "✘ Invalid Incident ID or Team ID. Please verify both exist." + RST);

        println(BLD + "\n[7] Search for non-existent ID:" + RST);
        println("Enter Incident ID: 999");
        incHeader();
        println("  No incident found with ID: 999");
        incFooter();

        println(BLD + "\n[8] DB connection failure:" + RST);
        println(RED + "✘ DB Error: Communications link failure — server not reachable." + RST);

        // ── OPTION 9 — Exit ──────────────────────────────────────────
        printMenu();
        println(BLD + "Enter choice: " + RST + "9\n");
        pause(300);
        println("Goodbye! Stay safe.");
        println(YEL + "[DB] Connection closed." + RST);
    }

    // ── Helpers ─────────────────────────────────────────────────────

    static void printMenu() {
        pause(300);
        println("\n------------------------------------------");
        println(" 1. Add Emergency Incident");
        println(" 2. View All Incidents");
        println(" 3. Search Incident by ID");
        println(" 4. Update Incident Details");
        println(" 5. Delete Incident");
        println(" 6. Add Response Team");
        println(" 7. Assign Team to Incident");
        println(" 8. View Assigned Teams");
        println(" 9. Exit");
        println("------------------------------------------");
    }

    static void incHeader() {
        println("+-------+------------------------+------------+----------------------+------------+");
        println("| ID    | Location               | Type       | Date & Time          | Severity   |");
        println("+-------+------------------------+------------+----------------------+------------+");
    }
    static void incFooter() {
        println("+-------+------------------------+------------+----------------------+------------+");
    }

    static void dispHeader() {
        println("+------+-------+----------------------+------------+------------------------+---------------+");
        println("| Disp | Inc   | Location             | Type       | Team Name              | Contact       |");
        println("+------+-------+----------------------+------------+------------------------+---------------+");
    }
    static void dispFooter() {
        println("+------+-------+----------------------+------------+------------------------+---------------+");
    }
}
